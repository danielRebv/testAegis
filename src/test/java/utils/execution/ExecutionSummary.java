package utils.execution;

public class ExecutionSummary {

    private final String environment;

    private final String execution;

    private final String browser;

    private final String scenario;

    private final String build;

    private final String sessionId;

    private final String executionUrl;

    private final String outcome;

    public ExecutionSummary(

            String environment,

            String execution,

            String browser,

            String scenario,

            String build,

            String sessionId,

            String executionUrl,

            String outcome

    ) {

        this.environment = environment;

        this.execution = execution;

        this.browser = browser;

        this.scenario = scenario;

        this.build = build;

        this.sessionId = sessionId;

        this.executionUrl = executionUrl;

        this.outcome = outcome;

    }

    public String getEnvironment() {

        return environment;

    }

    public String getExecution() {

        return execution;

    }

    public String getBrowser() {

        return browser;

    }

    public String getScenario() {

        return scenario;

    }

    public String getBuild() {

        return build;

    }

    public String getSessionId() {

        return sessionId;

    }

    public String getExecutionUrl() {

        return executionUrl;

    }

    public String getOutcome() {

        return outcome;

    }

}
