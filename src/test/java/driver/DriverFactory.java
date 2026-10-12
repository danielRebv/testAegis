package driver;

import config.ExecutionConfig;
import org.openqa.selenium.MutableCapabilities;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.safari.SafariDriver;

import java.net.URL;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

public class DriverFactory {

    private DriverFactory() {
    }
    private static final String LT_BROWSER_VERSION = "latest";
    private static final String LT_PLATFORM_WINDOWS  = "Windows 11";
    private static final String LT_PLATFORM_MAC = "MacOS Sequoia";
    private static final ThreadLocal<String> FEATURE_NAME = new ThreadLocal<>();
    private static final ThreadLocal<String> SCENARIO_NAME = new ThreadLocal<>();

    public static void setFeatureName(String name) {
        FEATURE_NAME.set(name);
    }
    public static void clearFeatureName() {
        FEATURE_NAME.remove();
    }

    public static void setScenarioName(String name) {
        SCENARIO_NAME.set(name);
    }
    public static void clearScenarioName() {
        SCENARIO_NAME.remove();
    }


    public static WebDriver createDriver(BrowserType browserType, ExecutionType executionType, DeviceProfile deviceProfile) {

        return switch (executionType) {

            case LOCAL -> createLocalDriver(browserType,deviceProfile);
            case REMOTE -> createRemoteDriver(browserType);
            case SELENOID -> createSelenoidDriver(browserType);
        };
    }


    private static WebDriver createLocalDriver(BrowserType browserType,DeviceProfile deviceProfile) {
        return switch (browserType) {

            case CHROME -> {

                ChromeOptions options = new ChromeOptions();

                if (ExecutionConfig.isHeadless()) {
                    options.addArguments("--headless=new");
                }

                if (deviceProfile.isMobile()) {

                    Map<String, Object> deviceMetrics = new HashMap<>();

                    deviceMetrics.put(
                            "width",
                            deviceProfile.getWidth()
                    );

                    deviceMetrics.put(
                            "height",
                            deviceProfile.getHeight()
                    );

                    deviceMetrics.put(
                            "pixelRatio",
                            deviceProfile.getPixelRatio()
                    );

                    deviceMetrics.put("touch", true);

                    Map<String, Object> mobileEmulation =
                            new HashMap<>();

                    mobileEmulation.put(
                            "deviceMetrics",
                            deviceMetrics
                    );

                    options.setExperimentalOption(
                            "mobileEmulation",
                            mobileEmulation
                    );
                }

                options.addArguments("--ignore-certificate-errors");
                options.addArguments("--remote-allow-origins=*");

                yield new ChromeDriver(options);
            }

            case EDGE -> {
                EdgeOptions options = createEdgeOptions(ExecutionConfig.isHeadless());
                yield new EdgeDriver(options);
            }

            case SAFARI -> {
                yield new SafariDriver();
            }

            default -> throw new IllegalArgumentException("Browser not supported: " + browserType);
        };

    }

    static EdgeOptions createEdgeOptions(boolean headless) {
        EdgeOptions options = new EdgeOptions();
        if (headless) {
            options.addArguments("--headless=new");
        }
        return options;
    }

    private static WebDriver createRemoteDriver(BrowserType browserType) {

        System.setProperty("webdriver.http.factory", "jdk-http-client");
        System.setProperty("jdk.internal.httpclient.disableHostnameVerification", "true");
        try {

            MutableCapabilities capabilities = new MutableCapabilities();

            capabilities.setCapability("browserName", browserType.name());
            capabilities.setCapability("browserVersion", LT_BROWSER_VERSION);

            String platform;

            switch (browserType) {
                case SAFARI -> platform = LT_PLATFORM_MAC;
                default -> platform = LT_PLATFORM_WINDOWS;
            }
            String username = System.getenv("LT_USERNAME");
            String accessKey = System.getenv("LT_ACCESS_KEY");

            if (username == null || accessKey == null) {
                throw new RuntimeException("LambdaTest credentials not found in environment variables");
            }

            String env =
                    System.getProperty("env", "qa").toUpperCase();
            String buildName =
                    getLambdaBuildName();
            Map<String, Object> ltOptions = new HashMap<>();
            ltOptions.put("platformName", platform);
            ltOptions.put("build", buildName);
            ltOptions.put("tunnel", true);
            ltOptions.put("network",true);
            ltOptions.put("performance",true);
            String scenarioName = SCENARIO_NAME.get();
            if (scenarioName == null || scenarioName.isBlank()) {
                scenarioName = "UnnamedScenario";
            }
            ltOptions.put("name", scenarioName + " [" + env + "]");
            ltOptions.put("user", username);
            ltOptions.put("accessKey", accessKey);
            capabilities.setCapability("LT:Options", ltOptions);


            return new RemoteWebDriver(
                    new URL("http://hub.lambdatest.com/wd/hub"),
                    capabilities
            );

        } catch (Exception e) {
            throw new RuntimeException("Failed to create RemoteWebDriver", e);
        }
    }

    private static WebDriver createSelenoidDriver(BrowserType browserType) {

        try {
            MutableCapabilities capabilities = new MutableCapabilities();

            capabilities.setCapability("browserName", browserType.name().toLowerCase());
            capabilities.setCapability("browserVersion", "latest");

            Map<String, Object> selenoidOptions = new HashMap<>();
            selenoidOptions.put("enableVNC", true);
            selenoidOptions.put("enableVideo", true);

            capabilities.setCapability("selenoid:options", selenoidOptions);

            return new RemoteWebDriver(
                    new URL("http://localhost:4444/wd/hub"),
                    capabilities
            );

        } catch (Exception e) {
            throw new RuntimeException("Failed to create Selenoid driver", e);
        }
    }

    public static String getLambdaBuildName() {
        String env =
                System.getProperty("env", "qa").toUpperCase();
        String date =
                LocalDate.now().toString();
        String featureName = FEATURE_NAME.get();
        if (featureName == null || featureName.isBlank()) {
            featureName = "General";
        }

        return "[EMPRESAS-WEB]"
                + "[" + featureName + "]"
                + "[" + env + "]"
                + " - "
                + date;
    }
}
