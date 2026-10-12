package utils.execution;
public final class ExecutionSummaryFormatter {
    private ExecutionSummaryFormatter() {
    }
    public static String format(ExecutionSummary summary) {
        return """
               🚀 Execution Summary
               Environment : %s
               Execution   : %s
               Browser     : %s
               Scenario
               %s
               LambdaTest Build
               %s
               Build URL
               %s
               Session ID
               %s
               Result
               %s
               """.formatted(
                summary.getEnvironment(),
                summary.getExecution(),
                summary.getBrowser(),
                summary.getScenario(),
                summary.getBuild(),
                summary.getExecutionUrl(),
                summary.getSessionId(),
                summary.getOutcome()
        );
    }
}