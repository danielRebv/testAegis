package utils.azure;

import java.io.IOException;
import java.util.concurrent.ConcurrentHashMap;

public final class AzureRunManager {

    private static final ConcurrentHashMap<Integer, Integer> RUNS =
            new ConcurrentHashMap<>();

    private AzureRunManager() {
    }

    public static int getOrCreateRun(int planId) throws IOException {

        Integer existing = RUNS.get(planId);

        if (existing != null) {
            return existing;
        }

        synchronized (RUNS) {

            existing = RUNS.get(planId);

            if (existing != null) {
                return existing;
            }

            int runId = AzureTestCaseService.createTestRun(planId);

            RUNS.put(planId, runId);

            return runId;
        }
    }
}