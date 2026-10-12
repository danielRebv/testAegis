package utils.azure;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

public final class AzureResultPublisher {

    private static final Logger log =
            LoggerFactory.getLogger(AzureResultPublisher.class);

    private AzureResultPublisher() {
    }

    private static final Map<AzureResultCollector.ResultKey, Integer> RESULT_IDS = new HashMap<>();
    private static final Set<AzureResultCollector.ResultKey> ATTEMPTED = new HashSet<>();
    private static final Set<AzureResultCollector.ResultKey> PUBLISHED = new HashSet<>();

    public static synchronized void completed(int runId) {
        RESULT_IDS.keySet().removeIf(key -> key.runId() == runId);
        ATTEMPTED.removeIf(key -> key.runId() == runId);
        PUBLISHED.removeIf(key -> key.runId() == runId);
    }

    public static synchronized void publish() throws IOException {

        Map<AzureResultCollector.ResultKey,
                AzureResultCollector.ResultGroup> groups =
                AzureResultCollector.snapshot();

        if (groups.isEmpty()) {
            log.info("No existen resultados Azure pendientes.");
            return;
        }

        Path runFile = Path.of("build/azure-run.txt");

        Files.createDirectories(runFile.getParent());

        for (var entry : groups.entrySet()) {

            var key = entry.getKey();
            var group = entry.getValue();

            if (PUBLISHED.contains(key)) {
                continue;
            }

            List<AzureIteration> iterations = group.iterations();

            if (iterations.isEmpty()) {
                continue;
            }

            boolean anyFailed = iterations.stream()
                    .anyMatch(i -> !"Passed".equalsIgnoreCase(i.outcome()));

            String outcome = anyFailed ? "Failed" : "Passed";

            String comment = String.format(
                    "Ejecución consolidada: %d iteraciones | Resultado: %s",
                    iterations.size(),
                    outcome
            );

            log.info(
                    "Publicando Test Case {} | Run {} | Iteraciones {}",
                    key.testCaseId(),
                    key.runId(),
                    iterations.size()
            );

            Integer resultId = RESULT_IDS.get(key);
            if (resultId == null) {
                if (!ATTEMPTED.add(key)) {
                    throw new IOException("Creación de resultado Azure sin confirmación para " + key
                            + ". Requiere conciliación antes de reintentar; no se duplicará el POST.");
                }
                resultId = AzureTestCaseService.addTestCaseToRun(
                        key.runId(),
                        group.testPointId(),
                        key.testCaseId(),
                        group.testCaseTitle(),
                        outcome,
                        comment
                );
                RESULT_IDS.put(key, resultId);
            }

            AzureTestCaseService.updateTestResultWithIterations(
                    key.runId(),
                    resultId,
                    iterations
            );

            // Verificar qué iteraciones persistió realmente Azure.
            AzureTestCaseService.debugIterations(
                    key.runId(),
                    resultId,
                    iterations.size()
            );

            Files.writeString(
                    runFile,
                    key.runId() + "," + resultId + System.lineSeparator(),
                    StandardCharsets.UTF_8,
                    StandardOpenOption.CREATE,
                    StandardOpenOption.APPEND
            );
            PUBLISHED.add(key);

            log.info(
                    "Resultado publicado | Run {} | Result {} | Iteraciones {}",
                    key.runId(),
                    resultId,
                    iterations.size()
            );
        }

        AzureResultCollector.clear();
    }
}
