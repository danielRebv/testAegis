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
        List<String> steps = getStepsFromFeatureFile(scenario);
        steps = steps.stream()
                .map(s -> s.replace("\"", ""))
                .toList();
        boolean isOutline = steps.stream()
                .anyMatch(s -> s.contains("<") && s.contains(">"));
//        System.out.println("IS OUTLINE: " + isOutline);
        if (isOutline) {
            steps = replaceParams(steps);
        }
        this.executedSteps = steps;
        this.currentStepIndex = 0;
        this.failedStepIndex =  null;
        List<Map<String, String>> examples = isOutline ? getExamples(scenario) : null;
        if (examples != null) {
            for (Map<String, String> row : examples) {

            }
        }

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

    private List<Map<String, String>> getExamples(Scenario scenario) {

        try {

            String uri = scenario.getUri().toString();

            if (uri.startsWith("classpath:")) {

                uri = uri.replace("classpath:", "");

            }

            InputStream inputStream =

                    getClass().getClassLoader().getResourceAsStream(uri);

            if (inputStream == null) {

                throw new RuntimeException(

                        "No se encontró el feature: " + uri

                );

            }

            List<String> lines = new BufferedReader(

                    new InputStreamReader(inputStream)

            ).lines().toList();

            List<Map<String, String>> examples = new ArrayList<>();

            List<String> headers = new ArrayList<>();

            boolean inCurrentScenario = false;

            boolean inExamples = false;

            for (String rawLine : lines) {

                String line = rawLine.trim();

                if (line.startsWith("Scenario Outline:")

                        || line.startsWith("Scenario:")) {

                    if (inCurrentScenario) {

                        break;

                    }

                    String scenarioTitle = line

                            .replace("Scenario Outline:", "")

                            .replace("Scenario:", "")

                            .trim();

                    inCurrentScenario =

                            scenarioTitle.equals(scenario.getName());

                    continue;

                }

                if (!inCurrentScenario) {

                    continue;

                }

                if (line.startsWith("Examples")) {

                    inExamples = true;

                    continue;

                }

                if (inExamples && line.startsWith("|")) {

                    List<String> values = Arrays.stream(

                                    line.split("\\|", -1)

                            )

                            .map(String::trim)

                            .skip(1)

                            .limit(line.chars().filter(c -> c == '|').count() - 1)

                            .toList();

                    if (headers.isEmpty()) {

                        headers = values;

                        continue;

                    }

                    Map<String, String> row = new LinkedHashMap<>();

                    for (int i = 0; i < headers.size(); i++) {

                        String value = i < values.size()

                                ? values.get(i)

                                : "";

                        row.put(headers.get(i), value);

                    }

                    examples.add(row);

                }

            }

            return examples;

        } catch (Exception e) {

            throw new RuntimeException(

                    "Error leyendo Examples del escenario: "

                            + scenario.getName(),

                    e

            );

        }

    }


    private List<String> getStepsFromFeatureFile(Scenario scenario) {

        try {

            String uri = scenario.getUri().toString();

            if (uri.startsWith("classpath:")) {

                uri = uri.replace("classpath:", "");

            }

            InputStream is =

                    getClass().getClassLoader().getResourceAsStream(uri);

            if (is == null) {

                throw new RuntimeException(

                        "No se encontró el feature en el classpath: " + uri

                );

            }

            List<String> lines =

                    new BufferedReader(new InputStreamReader(is))

                            .lines()

                            .toList();

            List<String> steps = new ArrayList<>();

            boolean inScenario = false;

            for (String rawLine : lines) {

                String line = rawLine.trim();

                boolean isScenarioDeclaration =

                        line.startsWith("Scenario:")

                                || line.startsWith("Scenario Outline:");

                if (isScenarioDeclaration) {

                    // Ya encontramos nuestro scenario y apareció otro:

                    // terminamos de leer.

                    if (inScenario) {

                        break;

                    }

                    String scenarioTitle = line

                            .replace("Scenario Outline:", "")

                            .replace("Scenario:", "")

                            .trim();

                    if (scenarioTitle.equals(scenario.getName())) {

                        inScenario = true;

                    }

                    continue;

                }

                if (!inScenario) {

                    continue;

                }

                if (line.startsWith("Given") ||

                        line.startsWith("When") ||

                        line.startsWith("Then") ||

                        line.startsWith("And") ||

                        line.startsWith("But")) {

                    steps.add(line);

                }

                if (line.startsWith("Examples:")) {

                    break;

                }

            }

            return steps;

        } catch (Exception e) {

            throw new RuntimeException(

                    "Error leyendo feature para scenario: "

                            + scenario.getName(),

                    e

            );

        }

    }


    private String getAutomationId(Scenario scenario) {
        return scenario.getSourceTagNames().stream()
                .filter(tag -> tag.startsWith("@tc:"))
                .map(tag -> tag.replace("@tc:", ""))
                .findFirst()
                .orElse(null);
    }


}
