package config;

public class ExecutionConfig {

    private static final EnvironmentConfig ENV_CONFIG = ConfigLoader.getConfig();

    public static String getExecution() {
        return System.getProperty("execution", ENV_CONFIG.getExecution());
    }

    public static String getBrowser() {
        return System.getProperty("browser", ENV_CONFIG.getBrowser());
    }

    public static String getBaseUrl() {
        return System.getProperty("baseUrl", ENV_CONFIG.getBaseUrl());
    }

    public static boolean isHeadless() {
       return Boolean.parseBoolean(System.getProperty("headless", "false"));
    }
}

