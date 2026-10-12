package config;


public class EnvironmentConfig {

    private String environment;
    private String baseUrl;
    private String browser;
    private String execution;
    private DatabaseConfig database;



    public String getEnvironment() {
        return environment;
    }

    public String getBaseUrl() {
        return baseUrl;
    }

    public String getBrowser() {
        return browser;
    }

    public String getExecution() {
        return execution;
    }

    public void setEnvironment(String environment) {
        this.environment = environment;
    }

    public void setBaseUrl(String baseUrl) {
        this.baseUrl = baseUrl;
    }

    public void setBrowser(String browser) {
        this.browser = browser;
    }

    public void setExecution(String execution) {
        this.execution = execution;
    }

    public DatabaseConfig getDatabase() {
        return database;
    }

    public void setDatabase(DatabaseConfig database) {
        this.database = database;
    }




}



