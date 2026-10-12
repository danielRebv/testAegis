package utils.azure;

import java.util.List;

public record AzureIteration(
        int sourceLine,
        String scenarioName,
        String outcome,
        String comment,
        List<String> steps,
        Integer failedStepIndex
) {
    public AzureIteration {
        steps = List.copyOf(steps);
    }
}