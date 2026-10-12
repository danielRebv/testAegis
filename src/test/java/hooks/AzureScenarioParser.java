package hooks;

import io.cucumber.gherkin.GherkinParser;
import io.cucumber.messages.types.*;

import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

final class AzureScenarioParser {
    private AzureScenarioParser() {
    }

    record Parsed(List<String> steps, List<Map<String, String>> examples, boolean outline) {
    }

    static Parsed parse(URI uri, int executionLine) throws IOException {
        try (InputStream input = "classpath".equals(uri.getScheme())
                ? AzureScenarioParser.class.getClassLoader().getResourceAsStream(uri.getSchemeSpecificPart())
                : Files.newInputStream(Path.of(uri))) {
            if (input == null) {
                throw new IOException("Feature no encontrada: " + uri);
            }
            return parse(uri.toString(), input.readAllBytes(), executionLine);
        }
    }

    static Parsed parse(String uri, byte[] source, int executionLine) throws IOException {
        List<Envelope> envelopes = GherkinParser.builder().build().parse(uri, source).toList();
        for (Envelope envelope : envelopes) {
            if (envelope.getParseError().isPresent()) {
                throw new IOException("Gherkin inválido: " + envelope.getParseError().get().getMessage());
            }
        }
        Feature feature = envelopes.stream().flatMap(e -> e.getGherkinDocument().stream())
                .flatMap(d -> d.getFeature().stream()).findFirst()
                .orElseThrow(() -> new IOException("Feature ausente: " + uri));
        List<Step> background = new ArrayList<>();
        for (FeatureChild child : feature.getChildren()) {
            if (child.getBackground().isPresent()) {
                background.addAll(child.getBackground().get().getSteps());
            } else if (child.getScenario().isPresent()) {
                Scenario scenario = child.getScenario().get();
                if (matches(scenario, executionLine)) {
                    return extract(scenario, background);
                }
            } else if (child.getRule().isPresent()) {
                List<Step> ruleBackground = new ArrayList<>(background);
                for (RuleChild ruleChild : child.getRule().get().getChildren()) {
                    if (ruleChild.getBackground().isPresent()) {
                        ruleBackground.addAll(ruleChild.getBackground().get().getSteps());
                    } else if (ruleChild.getScenario().isPresent()) {
                        Scenario scenario = ruleChild.getScenario().get();
                        if (matches(scenario, executionLine)) {
                            return extract(scenario, ruleBackground);
                        }
                    }
                }
            }
        }
        throw new IOException("No se encontró Scenario/Examples para " + uri + ":" + executionLine);
    }

    private static boolean matches(Scenario scenario, int line) {
        return scenario.getLocation().getLine() == line || scenario.getExamples().stream()
                .flatMap(e -> e.getTableBody().stream())
                .anyMatch(row -> row.getLocation().getLine() == line);
    }

    private static Parsed extract(Scenario scenario, List<Step> background) throws IOException {
        List<String> steps = new ArrayList<>();
        List<Step> allSteps = new ArrayList<>(background);
        allSteps.addAll(scenario.getSteps());
        for (Step step : allSteps) {
            if (step.getDataTable().isPresent() || step.getDocString().isPresent()) {
                throw new IOException("Azure no representa Data Tables/DocStrings: paso en línea "
                        + step.getLocation().getLine() + ". No se descartará su contenido.");
            }
            steps.add(step.getKeyword() + step.getText());
        }
        List<Map<String, String>> rows = new ArrayList<>();
        List<String> expectedHeaders = null;
        for (Examples examples : scenario.getExamples()) {
            if (examples.getTableHeader().isEmpty()) {
                continue;
            }
            List<String> headers = examples.getTableHeader().get().getCells().stream()
                    .map(TableCell::getValue).toList();
            if (new HashSet<>(headers).size() != headers.size()) {
                throw new IOException("Examples contiene columnas duplicadas en " + scenario.getName());
            }
            if (expectedHeaders != null && !expectedHeaders.equals(headers)) {
                throw new IOException("Azure requiere las mismas columnas entre bloques Examples: "
                        + scenario.getName());
            }
            expectedHeaders = headers;
            for (TableRow row : examples.getTableBody()) {
                if (row.getCells().size() != headers.size()) {
                    throw new IOException("Examples tiene una cantidad de celdas incompatible");
                }
                Map<String, String> values = new LinkedHashMap<>();
                for (int i = 0; i < headers.size(); i++) {
                    values.put(headers.get(i), row.getCells().get(i).getValue());
                }
                rows.add(Collections.unmodifiableMap(values));
            }
        }
        return new Parsed(List.copyOf(steps), List.copyOf(rows), !scenario.getExamples().isEmpty());
    }
}
