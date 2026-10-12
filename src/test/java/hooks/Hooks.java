package hooks;


import config.ExecutionConfig;
import driver.*;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import io.cucumber.java.Scenario;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.io.IOException;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.sql.Driver;


public class Hooks {
    private static final Logger log = LoggerFactory.getLogger(Hooks.class);
    private ExecutionType executionType;

    @Before
    public void setUp(Scenario scenario) throws IOException {

        String featureName = getFeatureName(scenario);
        DriverFactory.setFeatureName(featureName);
        DriverFactory.setScenarioName(scenario.getName());

        String browserProperty = ExecutionConfig.getBrowser();
        String executionProperty = ExecutionConfig.getExecution();

        BrowserType browser =
                BrowserType.valueOf(browserProperty.toUpperCase());
        executionType = ExecutionType.valueOf(executionProperty.toUpperCase());
        DeviceProfile deviceProfile = getDeviceProfile(scenario);
        WebDriver driver = DriverFactory.createDriver(browser, executionType, deviceProfile);
        DriverManager.setDriver(driver);
        configureWindow(driver,deviceProfile);
        DriverManager.getDriver()
                .get(ExecutionConfig.getBaseUrl());
    }
    @After
    public void tearDown(Scenario scenario) {

        Throwable failure = null;

        try {
            WebDriver driver = DriverManager.getDriver();
            if (executionType == ExecutionType.REMOTE && driver != null) {
                JavascriptExecutor js = (JavascriptExecutor) driver;

                if (scenario.isFailed()) {
                    js.executeScript("lambda-status=failed");
                } else {
                    js.executeScript("lambda-status=passed");
                }
            }
        } catch (RuntimeException | Error e) {
            failure = e;
        } finally {
            try {
                DriverManager.quitDriver();
            } catch (RuntimeException | Error e) {
                if (failure == null) {
                    failure = e;
                } else if (failure != e) {
                    failure.addSuppressed(e);
                }
            } finally {
                DriverFactory.clearFeatureName();
                DriverFactory.clearScenarioName();
            }
        }

        if (failure instanceof RuntimeException e) {
            throw e;
        }
        if (failure instanceof Error e) {
            throw e;
        }
    }
    private void configureWindow(WebDriver driver, DeviceProfile deviceProfile) {
        if (deviceProfile != DeviceProfile.DESKTOP) {
            return;
        }

        if (ExecutionConfig.isHeadless()) {
            driver.manage().window().setSize(
                    new Dimension(1920, 1080)
            );
        } else {
            driver.manage().window().maximize();
        }
    }
    private DeviceProfile getDeviceProfile(Scenario scenario) {

        return scenario.getSourceTagNames()
                .stream()
                .filter(tag -> tag.startsWith("@device:"))
                .map(tag -> tag.replace("@device:", ""))
                .map(String::toUpperCase)
                .map(device -> {
                    try {
                        return DeviceProfile.valueOf(device);
                    } catch (IllegalArgumentException e) {
                        throw new IllegalArgumentException(
                                "Dispositivo no soportado en el tag @device: " + device,
                                e
                        );
                    }
                })
                .findFirst()
                .orElse(DeviceProfile.DESKTOP);
    }

    private String getFeatureName(Scenario scenario) throws IOException {

        String uri = scenario.getUri().toString();

        if (uri.startsWith("classpath:")) {

            uri = uri.substring("classpath:".length());

        }

        try (InputStream input = getClass()

                .getClassLoader()

                .getResourceAsStream(uri)) {

            if (input == null) {

                throw new IOException("Feature no encontrada: " + uri);

            }

            try (BufferedReader reader = new BufferedReader(

                    new InputStreamReader(input, StandardCharsets.UTF_8))) {

                return reader.lines()

                        .map(String::trim)

                        .filter(line -> line.startsWith("Feature:"))

                        .map(line -> line.substring("Feature:".length()).trim())

                        .findFirst()

                        .orElseThrow(() ->

                                new IOException("No se encontró Feature: en "));

            }

        }

    }




}
