package utils.reporting;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import io.cucumber.plugin.ConcurrentEventListener;
import io.cucumber.plugin.event.EventPublisher;
import io.cucumber.plugin.event.TestCaseStarted;
import io.cucumber.plugin.event.TestCaseFinished;
import io.cucumber.plugin.event.TestStepFinished;
import io.cucumber.plugin.event.TestRunFinished;
import io.cucumber.plugin.event.PickleStepTestStep;
import driver.DriverManager;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import utils.azure.AzureOfficialRunLifecycle;
import config.ConfigLoader;
import config.ExecutionConfig;
import org.slf4j.MDC;

import java.util.Base64;
import java.util.Locale;

public class ExtentCucumberListener implements ConcurrentEventListener {

    private static final ExtentReports extent = ExtentManager.getInstance();
    private static final ThreadLocal<ExtentTest> featureNode = new ThreadLocal<>();
    private static final ThreadLocal<ExtentTest> scenarioNode = new ThreadLocal<>();

    @Override
    public void setEventPublisher(EventPublisher publisher) {

        publisher.registerHandlerFor(TestCaseStarted.class, this::handleTestCaseStarted);
        publisher.registerHandlerFor(TestStepFinished.class, this::handleTestStepFinished);
        publisher.registerHandlerFor(TestCaseFinished.class, this::handleTestCaseFinished);
        publisher.registerHandlerFor(TestRunFinished.class, event -> {

            try {
                AzureOfficialRunLifecycle.finish(extent::flush);
            } catch (Exception e) {
                throw new IllegalStateException(
                        "Error publicando resultados consolidados en Azure DevOps",
                        e
                );
            }
        });
    }

    private void handleTestCaseStarted(TestCaseStarted event) {

        clearScenarioContext();
        String browser = ExecutionConfig.getBrowser().toUpperCase(Locale.ROOT);
        String execution = ExecutionConfig.getExecution().toUpperCase(Locale.ROOT);
        String env = ConfigLoader.getConfig().getEnvironment();
        MDC.put("qa.scenarioId", event.getTestCase().getId().toString());
        MDC.put("qa.env", env);
        MDC.put("qa.browser", browser);
        MDC.put("qa.execution", execution);

        String uri = event.getTestCase().getUri().toString();
        String featureName =
                event.getTestCase()
                        .getUri()
                        .toString()
                        .substring(event.getTestCase()
                                .getUri()
                                .toString()
                                .lastIndexOf("/") + 1);

        String scenarioName = event.getTestCase().getName();


        ExtentTest feature = extent.createTest(featureName);
        featureNode.set(feature);

        ExtentTest scenario = feature.createNode(scenarioName);
        scenarioNode.set(scenario);

        // Metadata
        scenario.assignDevice(browser);
        scenario.assignCategory(env.toUpperCase(Locale.ROOT));
        scenario.assignCategory(execution);
//        String featureName = event.getTestCase().getUri().toString();
//        String scenarioName = event.getTestCase().getName();
//
//        ExtentTest feature = extent.createTest(featureName);
//        featureNode.set(feature);
//
//        ExtentTest scenario = feature.createNode(scenarioName);
//        scenarioNode.set(scenario);
//
//        scenario.assignCategory("UI");
//
//        String browser = System.getProperty("browser");
//        String execution = System.getProperty("execution");
//
//        if (browser != null)
//            scenario.assignDevice(browser);
//
//        if (execution != null)
//            scenario.assignCategory(execution);
    }

    private void handleTestCaseFinished(TestCaseFinished event) {
        try {
            if (scenarioNode.get() != null
                    && event.getResult().getStatus() == io.cucumber.plugin.event.Status.FAILED) {
                Throwable error = event.getResult().getError();
                if (error != null) {
                    scenarioNode.get().fail(error);
                } else {
                    scenarioNode.get().fail("Scenario failed");
                }
            }
        } finally {
            clearScenarioContext();
        }
    }

    private static void clearScenarioContext() {
        featureNode.remove();
        scenarioNode.remove();
        ExtentTestManager.clearTest();
        MDC.remove("qa.scenarioId");
        MDC.remove("qa.env");
        MDC.remove("qa.browser");
        MDC.remove("qa.execution");
    }


    private void handleTestStepFinished(TestStepFinished event) {
        long duration = event.getResult().getDuration().toMillis();

        if (event.getTestStep() instanceof PickleStepTestStep step) {

            String stepText = step.getStep().getKeyword() + step.getStep().getText();

            ExtentTest stepNode = scenarioNode.get().createNode(stepText);

            io.cucumber.plugin.event.Status cucumberStatus = event.getResult().getStatus();

            switch (cucumberStatus) {
                case PASSED -> {
                    stepNode.pass("Step passed");
                    stepNode.info("Duration: " + duration + " ms");
                    stepNode.info(
                            "Scenario: " + event.getTestCase().getName());
                    attachScreenshot(stepNode);
                }
                case FAILED -> {
                    stepNode.fail(event.getResult().getError());
                    stepNode.info("Duration: " + duration + " ms");
                    attachScreenshot(stepNode);
                }
                case SKIPPED -> stepNode.skip("Step skipped");
                default -> stepNode.info("Step executed");
            }
        }
    }


    private void attachScreenshot(ExtentTest stepNode) {
        try {
            byte[] screenshot = ((TakesScreenshot) DriverManager.getDriver())
                    .getScreenshotAs(OutputType.BYTES);

            String base64 = Base64.getEncoder().encodeToString(screenshot);

            stepNode.addScreenCaptureFromBase64String(base64, "");

        } catch (Exception e) {
            stepNode.warning("Could not attach screenshot: " + e.getMessage());
        }
    }

}
