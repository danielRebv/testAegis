package utils.azure;

import config.ExecutionContext;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.LinkedHashSet;
import java.util.Set;

public class AzureUploader {
    private static final Set<String> ATTEMPTED = new LinkedHashSet<>();
    private static final Set<String> ATTACHED = new LinkedHashSet<>();
    private static final Set<Integer> CLOSED = new LinkedHashSet<>();

    public static synchronized void main(String[] args) throws Exception {
        if (!ExecutionContext.canPublishOfficialResult()) {
            throw new IllegalStateException("El uploader requiere una ejecución oficial.");
        }
        if (!AzureResultCollector.snapshot().isEmpty()) {
            throw new IllegalStateException("Existen resultados Azure pendientes; no se cerrarán los runs.");
        }
        Path reportPath = Path.of("build/reports/extent-report.html");
        Path runFile = Path.of("build/azure-run.txt");
        if (!Files.exists(runFile)) {
            if (AzureRunManager.hasOpenRuns()) {
                throw new IllegalStateException("Existen runs sin resultados confirmados; no se cerrarán.");
            }
            return;
        }
        if (!Files.exists(reportPath)) {
            throw new IllegalStateException("No se encontró el reporte Extent.");
        }

        Set<String> results = new LinkedHashSet<>();
        Set<Integer> runIds = new LinkedHashSet<>();
        for (String line : Files.readAllLines(runFile)) {
            if (line.isBlank()) {
                continue;
            }
            String[] parts = line.trim().split(",", -1);
            if (parts.length != 2) {
                throw new IllegalArgumentException("Registro Azure inválido: " + line);
            }
            int runId = Integer.parseInt(parts[0]);
            int resultId = Integer.parseInt(parts[1]);
            if (runId <= 0 || resultId <= 0) {
                throw new IllegalArgumentException("IDs Azure inválidos: " + line);
            }
            if (!AzureRunManager.isOpenRun(runId) && !CLOSED.contains(runId)) {
                throw new IOException("Run fuera del contexto de esta JVM: " + runId
                        + ". Requiere conciliación; no se reanudará un manifiesto externo.");
            }
            results.add(runId + "," + resultId);
            runIds.add(runId);
        }
        if (results.isEmpty() && AzureRunManager.hasOpenRuns()) {
            throw new IOException("Manifiesto vacío con runs abiertos.");
        }
        if (!runIds.containsAll(AzureRunManager.openRunIds())) {
            throw new IOException("Existen runs sin resultados confirmados en el manifiesto.");
        }
        byte[] fileBytes = Files.readAllBytes(reportPath);
        for (String entry : results) {
            if (ATTACHED.contains(entry)) {
                continue;
            }
            if (!ATTEMPTED.add(entry)) {
                throw new IOException("Adjunto Azure sin confirmación para " + entry
                        + ". Requiere conciliación; no se duplicará el adjunto.");
            }
            String[] parts = entry.split(",");
            AzureTestCaseService.attachFileToResult(
                    Integer.parseInt(parts[0]), Integer.parseInt(parts[1]),
                    fileBytes, "extent-report.html");
            ATTACHED.add(entry);
        }
        for (int runId : runIds) {
            if (!CLOSED.contains(runId)) {
                AzureTestCaseService.completeTestRun(runId);
                CLOSED.add(runId);
                AzureRunManager.completed(runId);
                AzureResultPublisher.completed(runId);
            }
        }
        Files.deleteIfExists(runFile);
    }
}
