package utils.azure;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public final class AzureResultCollector {

    private static final Map<ResultKey, ResultGroup> RESULTS =
            new ConcurrentHashMap<>();

    private AzureResultCollector() {
    }

    public record ResultKey(int runId, int testCaseId) {
    }

    public static final class ResultGroup {

        private final int testPointId;
        private final String testCaseTitle;
        private final List<AzureIteration> iterations =
                new ArrayList<>();

        private ResultGroup(int testPointId, String testCaseTitle) {
            this.testPointId = testPointId;
            this.testCaseTitle = testCaseTitle;
        }

        public int testPointId() {
            return testPointId;
        }

        public String testCaseTitle() {
            return testCaseTitle;
        }

        public synchronized void add(AzureIteration iteration) {
            iterations.add(iteration);
        }

        public synchronized List<AzureIteration> iterations() {
            return iterations.stream()
                    .sorted(Comparator.comparingInt(
                            AzureIteration::sourceLine
                    ))
                    .toList();
        }
    }

    public static void collect(
            int runId,
            int testCaseId,
            int testPointId,
            String testCaseTitle,
            AzureIteration iteration
    ) {
        ResultKey key = new ResultKey(runId, testCaseId);

        ResultGroup group = RESULTS.computeIfAbsent(
                key,
                ignored -> new ResultGroup(
                        testPointId,
                        testCaseTitle
                )
        );

        if (group.testPointId() != testPointId) {
            throw new IllegalStateException(
                    "El Test Case " + testCaseId
                            + " tiene distintos Test Points dentro del Run "
                            + runId
            );
        }

        group.add(iteration);
    }

    public static Map<ResultKey, ResultGroup> snapshot() {
        return Map.copyOf(RESULTS);
    }

    public static void clear() {
        RESULTS.clear();
    }
}