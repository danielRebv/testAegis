package utils.execution;
import config.ExecutionConfig;
import driver.DriverFactory;
import driver.DriverManager;
import io.cucumber.java.Scenario;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.remote.RemoteWebDriver;
import java.time.LocalDate;

public final class ExecutionSummaryBuilder {
    private ExecutionSummaryBuilder() {
    }
    public static ExecutionSummary build(
            Scenario scenario,
            String outcome
    ) {
        String environment =
                System.getProperty("env", "qa").toUpperCase();
        String execution =
                ExecutionConfig.getExecution().toUpperCase();
        String browser =
                ExecutionConfig.getBrowser().toUpperCase();
        String build =
                DriverFactory.getLambdaBuildName();
        String sessionId =
                getSessionId();
        String executionUrl =
                getLambdaBuildUrl(
                        execution,
                        build
                );

        return new ExecutionSummary(
                environment,
                execution,
                browser,
                scenario.getName(),
                build,
                sessionId,
                executionUrl,
                outcome
        );
    }
    private static String getSessionId() {
        WebDriver driver = DriverManager.getDriver();
        if (driver instanceof RemoteWebDriver remoteWebDriver) {
            return remoteWebDriver.getSessionId().toString();
        }
        return "N/A";
    }

    private static String getLambdaBuildUrl(
            String execution,
            String buildName
    ) {

        if (!execution.equalsIgnoreCase("REMOTE")) {

            return "N/A";
        }
        return LambdaTestBuildService
                .findBuildUrlByName(buildName)
                .orElse("Build de LambdaTest no encontrada");
    }
}