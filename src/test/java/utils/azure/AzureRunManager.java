package utils.azure;

import java.io.IOException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.Set;

public final class AzureRunManager {

    private static final ConcurrentHashMap<Integer, Integer> RUNS =
            new ConcurrentHashMap<>();

    private AzureRunManager() {
    }

    public static boolean hasOpenRuns() {
        return !RUNS.isEmpty();
    }

    public static boolean isOpenRun(int runId) {
        return RUNS.containsValue(runId);
    }

    public static Set<Integer> openRunIds() {
        return Set.copyOf(RUNS.values());
    }

    public static void completed(int runId) {
        synchronized (RUNS) {
            RUNS.entrySet().removeIf(entry -> entry.getValue() == runId);
        }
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
