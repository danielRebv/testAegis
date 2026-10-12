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

public final class AzureResultPublisher {

    private static final Logger log =
            LoggerFactory.getLogger(AzureResultPublisher.class);

    private AzureResultPublisher() {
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

            int resultId = AzureTestCaseService.addTestCaseToRun(
                    key.runId(),
                    group.testPointId(),
                    key.testCaseId(),
                    group.testCaseTitle(),
                    outcome,
                    comment
            );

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