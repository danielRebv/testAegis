package hooks;

import config.ExecutionContext;
import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import utils.azure.AzureTestCaseService;
import utils.execution.ExecutionSummary;
import utils.execution.ExecutionSummaryBuilder;
import utils.execution.ExecutionSummaryFormatter;
import java.io.*;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import utils.azure.AzureRunManager;
import utils.azure.AzureIteration;
import utils.azure.AzureResultCollector;

public class AzureHooks {
    private static final Logger log = LoggerFactory.getLogger(AzureHooks.class);
    private int runId;
    private int testCaseId;
    private int testPointId;
    private String testCaseTitle;
    private List<String> executedSteps;
    private int currentStepIndex;
    private Integer failedStepIndex;
    private static final Set<Integer> UPDATED_TEST_CASES = ConcurrentHashMap.newKeySet();
    private static final Object AZURE_SETUP_LOCK = new Object();


    @Before
    public void createAzureTestCase(Scenario scenario) throws IOException {
        Integer planId = getTagValue(scenario, "plan");
        Integer suiteId = getTagValue(scenario, "suite");
        if (planId == null || suiteId == null) {
            log.info("Scenario sin @plan o @suite. Se ejecutará sin integración con Azure.");
            return;
        }
        String title = scenario.getName();
        AzureScenarioParser.Parsed parsed =
                AzureScenarioParser.parse(scenario.getUri(), scenario.getLine());
        List<String> steps = parsed.steps().stream()
                .map(s -> s.replace("\"", ""))
                .toList();
        if (parsed.outline()) {
            steps = replaceParams(steps);
        }
        this.executedSteps = steps;
        this.currentStepIndex = 0;
        this.failedStepIndex = null;
        List<Map<String, String>> examples = parsed.outline() ? parsed.examples() : null;

        String automationId = getAutomationId(scenario);

        synchronized (AZURE_SETUP_LOCK) {
            this.testCaseId = AzureTestCaseService.createOrGetTestCase(title, steps, examples, automationId);

            String priority = getTag(scenario, "priority");
            String tipoTest = getTag(scenario, "tipoTest");
            String tipoSuite = getTag(scenario, "tipoSuite");
            String component = getTag(scenario, "component");
            String tags = getTag(scenario, "tags");

            AzureTestCaseService.updateTestCaseFields(testCaseId, priority, tipoTest, tipoSuite, component, tags);

            AzureTestCaseService.addTestCaseToSuite(this.testCaseId, planId, suiteId);
        }
        if (ExecutionContext.canPublishOfficialResult()) {

            this.runId = AzureRunManager.getOrCreateRun(planId);

            this.testPointId = AzureTestCaseService.getTestPointId(
                    planId,
                    suiteId,
                    this.testCaseId
            );

            log.info(
                    "Azure Test Run asignado | planId={} | runId={} | testCaseId={} | testPointId={}",
                    planId,
                    runId,
                    testCaseId,
                    testPointId
            );
        }
    }

    @AfterStep
    public void trackStepResult(Scenario scenario) {
//        if (!isAzureEnable()) {
//            return;
//        }

        if (scenario.isFailed() && failedStepIndex == null) {
            failedStepIndex = currentStepIndex;
        }

        currentStepIndex++;
    }

    @After
    public void updateAzureResult(Scenario scenario) {

        if (!ExecutionContext.canPublishOfficialResult()) {
            log.info("Ejecución local: no se publicarán resultados oficiales en Azure.");
            return;
        }

        if (runId <= 0 || testCaseId <= 0 || testPointId <= 0) {
            log.warn(
                    "Se omite la recolección Azure: escenario sin Run, Test Case o Test Point válido. Scenario={}",
                    scenario.getName()
            );
            return;
        }

        String outcome = scenario.isFailed() ? "Failed" : "Passed";

        ExecutionSummary summary =
                ExecutionSummaryBuilder.build(scenario, outcome);

        String comment =
                ExecutionSummaryFormatter.format(summary);

        AzureIteration iteration = new AzureIteration(
                scenario.getLine(),
                scenario.getName(),
                outcome,
                comment,
                executedSteps,
                failedStepIndex
        );

        AzureResultCollector.collect(
                runId,
                testCaseId,
                testPointId,
                scenario.getName(),
                iteration
        );

        log.info(
                "Iteración recolectada | runId={} | testCaseId={} | línea={} | outcome={}",
                runId,
                testCaseId,
                scenario.getLine(),
                outcome
        );
    }

    private List<String> getStepsFromScenario(Scenario scenario) {

        List<String> steps = new ArrayList<>();

        try {
            Field delegateField = scenario.getClass().getDeclaredField("delegate");
            delegateField.setAccessible(true);
            Object delegate = delegateField.get(scenario);

            Field testCaseField = delegate.getClass().getDeclaredField("testCase");
            testCaseField.setAccessible(true);
            Object testCase = testCaseField.get(delegate);

            Field testStepsField = testCase.getClass().getDeclaredField("testSteps");
            testStepsField.setAccessible(true);
            List<?> testSteps = (List<?>) testStepsField.get(testCase);

            for (Object step : testSteps) {
                if (step.getClass().getSimpleName().equals("PickleStepTestStep")) {

                    Field stepTextField = step.getClass().getDeclaredField("step");
                    stepTextField.setAccessible(true);
                    Object pickleStep = stepTextField.get(step);

                    Method getTextMethod = pickleStep.getClass().getDeclaredMethod("getText");
                    getTextMethod.setAccessible(true);
                    String text = (String) getTextMethod.invoke(pickleStep);
                    steps.add(text);
                }
            }

        } catch (Exception e) {
            throw new RuntimeException("Error obteniendo steps del scenario", e);
        }

        return steps;
    }

    private static Integer getTagValue(Scenario scenario, String tagName) {
        return scenario.getSourceTagNames().stream()
                .filter(tag -> tag.startsWith("@" + tagName + ":"))
                .map(tag -> tag.split(":")[1])
                .map(Integer::parseInt)
                .findFirst()
                .orElse(null);
    }

    private String getTag(Scenario scenario, String name) {
        return scenario.getSourceTagNames().stream()
                .filter(t -> t.startsWith("@" + name + ":"))
                .map(t -> t.split(":")[1])
                .findFirst()
                .orElse(null);
    }

    private List<String> replaceParams(List<String> steps) {
        return steps.stream()
                .map(s -> s.replaceAll("<(.*?)>", "@$1"))
                .toList();
    }

    private String getAutomationId(Scenario scenario) {
        return scenario.getSourceTagNames().stream()
                .filter(tag -> tag.startsWith("@tc:"))
                .map(tag -> tag.replace("@tc:", ""))
                .findFirst()
                .orElse(null);
    }


}
