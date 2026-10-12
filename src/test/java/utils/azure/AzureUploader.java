package utils.azure;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class AzureUploader {

    public static void main(String[] args) throws Exception {

        Path reportPath = Path.of("build/reports/extent-report.html");
        Path runFile = Path.of("build/azure-run.txt");

        if (!Files.exists(reportPath) || !Files.exists(runFile)) {
            throw new IllegalStateException(
                    "No se encontró el reporte Extent o azure-run.txt"
            );
        }

        byte[] fileBytes = Files.readAllBytes(reportPath);
        List<String> lines = Files.readAllLines(runFile);

        // Cada registro contiene runId,resultId
        Set<String> results = lines.stream()
                .map(String::trim)
                .filter(line -> !line.isBlank())
                .collect(Collectors.toSet());

        // 1. Adjuntar Extent a cada Test Result
        for (String entry : results) {

            String[] parts = entry.split(",");

            if (parts.length != 2) {
                throw new IllegalArgumentException(
                        "Registro Azure inválido: " + entry
                );
            }

            int runId = Integer.parseInt(parts[0].trim());
            int resultId = Integer.parseInt(parts[1].trim());

            System.out.println(
                    "📎 Adjuntando Extent | Run: " + runId
                            + " | Result: " + resultId
            );

            AzureTestCaseService.attachFileToResult(
                    runId,
                    resultId,
                    fileBytes,
                    "extent-report.html"
            );
        }

//        System.out.println(
//                "✅ Extent adjuntado a " + results.size()
//                        + " Test Result(s)."
  //      );

        // 2. Cerrar cada Test Run una sola vez
        Set<Integer> runIds = results.stream()
                .map(entry -> Integer.parseInt(
                        entry.split(",")[0].trim()
                ))
                .collect(Collectors.toSet());

        for (int runId : runIds) {

            System.out.println(
                    "🔒 Cerrando Test Run: " + runId
            );

            AzureTestCaseService.completeTestRun(runId);

            System.out.println(
                    "✅ Test Run " + runId + " completado."
            );
        }

//        System.out.println(
//                "🎉 Publicación Azure finalizada correctamente."
//        );
    }
}