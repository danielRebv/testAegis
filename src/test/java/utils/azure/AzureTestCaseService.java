package utils.azure;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okhttp3.Response;
import org.json.JSONObject;

import java.util.*;
import java.io.IOException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


public class AzureTestCaseService {
    private static final Logger logger = LoggerFactory.getLogger(AzureTestCaseService.class);
    private static final Set<String> UPDATED_AUTOMATION_IDS = ConcurrentHashMap.newKeySet();

    private static final ObjectMapper mapper = new ObjectMapper();

    public static int createTestCase(
            String title,
            List<String> steps,
            List<Map<String, String>> examples,
            String automationId
    ) throws IOException {

        String endpoint = AzureClient.getProject() +
                "/_apis/wit/workitems/$Test%20Case?api-version=7.1";

        String stepsXml = buildStepsXml(steps, examples);
        String parametersXml = buildParametersDefinition(examples);
        String dataSourceXml = buildLocalDataSource(examples);

        //System.out.println("Steps XML: " + stepsXml);
        //System.out.println("DataSource XML: " + dataSourceXml);


        stepsXml = stepsXml.replace("\"", "\\\"").replace("\n", "").replace("\r", "");
        parametersXml = parametersXml.replace("\"", "\\\"").replace("\n", "").replace("\r", "");
        dataSourceXml = dataSourceXml.replace("\"", "\\\"").replace("\n", "").replace("\r", "");

        String body = """
                [
                  {
                    "op": "add",
                    "path": "/fields/System.Title",
                    "value": "%s"
                  },
                  {
                    "op": "add",
                    "path": "/fields/Microsoft.VSTS.TCM.Steps",
                    "value": "%s"
                  },
                  {
                    "op": "add",
                    "path": "/fields/Microsoft.VSTS.TCM.Parameters",
                    "value": "%s"
                  },
                  {
                    "op": "add",
                    "path": "/fields/Microsoft.VSTS.TCM.LocalDataSource",
                    "value": "%s"
                  },
                  {
                    "op": "add",
                    "path": "/fields/System.Tags",
                    "value": "tc:%s"
                  }
                ]
                """.formatted(title, stepsXml, parametersXml, dataSourceXml, automationId);

        try (Response response = AzureClient.patchJson(endpoint, body)) {

            String json = AzureClient.getValidatedBody(response);
            JsonNode root = mapper.readTree(json);

            return root.get("id").asInt();
        }
    }


    public static int createOrGetTestCase(
            String title,
            List<String> steps,
            List<Map<String, String>> examples,
            String automationId
    ) throws IOException {
        Integer existingId = findTestCaseByAutomationId(automationId);
        if (existingId != null) {
            if (UPDATED_AUTOMATION_IDS.add(automationId)) {
                updateTestCase(existingId, title, steps, examples, automationId);
            }
            return existingId;
        }
        return createTestCase(title, steps, examples, automationId);
    }

    public static Integer findTestCaseByTitle(String title) throws IOException {

        // 🔹 Query WIQL
        String query = """
                {
                  "query": "SELECT [System.Id] FROM WorkItems WHERE [System.Title] = '%s' AND [System.WorkItemType] = 'Test Case'"
                }
                """.formatted(title);

        RequestBody body = RequestBody.create(
                query,
                MediaType.parse("application/json")
        );

        // 🔹 Endpoint
        String endpoint = AzureClient.getProject() + "/_apis/wit/wiql?api-version=7.1";

        // 🔹 Llamada
        try (Response response = AzureClient.post(endpoint, body)) {
            String responseBody = AzureClient.getValidatedBody(response);

            ObjectMapper mapper = new ObjectMapper();
            JsonNode root = mapper.readTree(responseBody);

            JsonNode workItems = root.get("workItems");

            if (workItems != null && workItems.size() > 0) {
                int id = workItems.get(0).get("id").asInt();
                return id;
            }
            ;
        }

        return null;
    }

    private static String buildStepsXml(
            List<String> steps,
            List<Map<String, String>> examples
    ) {
        StringBuilder xml = new StringBuilder();
        xml.append("<steps id=\"0\" last=\"")
                .append(steps.size())
                .append("\">");
        int i = 1;
        for (String step : steps) {
            xml.append("<step id=\"")
                    .append(i++)
                    .append("\" type=\"ActionStep\">")
                    .append("<parameterizedString isformatted=\"true\">")
                    .append(step)
                    .append("</parameterizedString>")
                    .append("<parameterizedString isformatted=\"true\"></parameterizedString>")
                    .append("</step>");
        }
        xml.append("</steps>");
        return xml.toString();
    }


    public static void updateTestCase(
            int id,
            String title,
            List<String> steps,
            List<Map<String, String>> examples,
            String automationId
    ) throws IOException {

        String endpoint = AzureClient.getProject() +
                "/_apis/wit/workitems/" + id + "?api-version=7.1";

        String stepsXml = buildStepsXml(steps, examples);
        String parametersXml = buildParametersDefinition(examples);
        String dataSourceXml = buildLocalDataSource(examples);

//        System.out.println("Steps XML: " + stepsXml);
//        System.out.println("DataSource XML: " + dataSourceXml);


        stepsXml = stepsXml.replace("\"", "\\\"").replace("\n", "").replace("\r", "");
        parametersXml = parametersXml.replace("\"", "\\\"").replace("\n", "").replace("\r", "");
        dataSourceXml = dataSourceXml.replace("\"", "\\\"").replace("\n", "").replace("\r", "");

        String body = """
                [
                  {
                    "op": "replace",
                    "path": "/fields/System.Title",
                    "value": "%s"
                  },
                  {
                    "op": "replace",
                    "path": "/fields/Microsoft.VSTS.TCM.Steps",
                    "value": "%s"
                  },
                  {
                    "op": "replace",
                    "path": "/fields/Microsoft.VSTS.TCM.Parameters",
                    "value": "%s"
                  },
                  {
                    "op": "replace",
                    "path": "/fields/Microsoft.VSTS.TCM.LocalDataSource",
                    "value": "%s"
                  },
                  {
                    "op": "add",
                    "path": "/fields/System.Tags",
                    "value": "tc:%s"
                  }
                ]
                """.formatted(title, stepsXml, parametersXml, dataSourceXml, automationId);

        try (Response response = AzureClient.patch(endpoint, body)) {
            if (!response.isSuccessful()) {
                throw new RuntimeException("Error updating test case: " + response.code());
            }
        }
    }


    public static boolean addTestCaseToSuite(int testCaseId, int planId, int suiteId) throws IOException {

        String endpoint = AzureClient.getProject() +
                "/_apis/test/Plans/" + planId +
                "/Suites/" + suiteId +
                "/testcases/" + testCaseId +
                "?api-version=7.1";

        try (Response response = AzureClient.post(
                endpoint,
                RequestBody.create(new byte[0]))) {
            String responseBody = response.body().string();
            //logger.info("ADD TO SUITE RESPONSE{}", responseBody);

            if (response.code() != 200 && response.code() != 201 && response.code() != 409 && response.code() != 400) {
                throw new RuntimeException("Error agregando test case a suite: " + response.code());
            }
        }
        return true;
        //logger.info("ADD TO SUITE STATUS: {}",response.code());

    }

    public static int createTestRun(int planId) throws IOException {

        String body = """
                {
                  "name": "Automation Run",
                  "plan": { "id": %d },
                  "automated": true 
                }
                """.formatted(planId);

        try (Response response = AzureClient.post(
                AzureClient.getProject() + "/_apis/test/runs?api-version=7.1",
                RequestBody.create(body, MediaType.parse("application/json"))
        )) {

            String responseBody = AzureClient.getValidatedBody(response);
            return new JSONObject(responseBody).getInt("id");
        }
    }

    public static int getTestPointId(int planId, int suiteId, int testCaseId) throws IOException {

        String endpoint =
                AzureClient.getProject() +
                        "/_apis/test/Plans/" + planId +
                        "/Suites/" + suiteId +
                        "/points?testCaseId=" + testCaseId +
                        "&api-version=7.1";

        try (Response response = AzureClient.get(endpoint)) {

            String body = response.body().string();

            if (response.code() != 200) {
                throw new RuntimeException("Error obteniendo test points: " + response.code());
            }

            JSONObject json = new JSONObject(body);

            if (!json.has("value") || json.getJSONArray("value").isEmpty()) {
                throw new RuntimeException("❌ No se encontró testPoint para el testCase");
            }

            return json.getJSONArray("value")
                    .getJSONObject(0)
                    .getInt("id");
        }
    }

    public static int addTestCaseToRun(
            int runId,
            int testPointId,
            int testCaseId,
            String testCaseTitle,
            String outcome,
            String comment
    ) throws IOException {

        String body = """
                [
                  {
                    "testPoint": { "id": %d },
                    "testCase": { "id": %d },
                    "testCaseRevision": 1,
                    "testCaseTitle": "%s",
                    "outcome": "%s",
                    "state": "Completed",
                    "comment": "%s"
                  }
                ]
                """.formatted(testPointId, testCaseId, testCaseTitle, outcome, comment);

        try (Response response = AzureClient.post(
                AzureClient.getProject() + "/_apis/test/Runs/" + runId + "/results?api-version=7.1",
                RequestBody.create(body, MediaType.parse("application/json"))
        )) {

            if (response.code() != 200 && response.code() != 201) {
                throw new RuntimeException("Error agregando resultado al run: " + response.code()
                        + " Body: " + response.body().string());
            }

            String responseBody = response.body().string();

            JSONObject json = new JSONObject(responseBody);

            if (!json.has("value")) {
                throw new RuntimeException("Azure response sin value 'value : " + responseBody);
            }

            int resultId = json.getJSONArray("value")
                    .getJSONObject(0)
                    .getInt("id");

            updateResultRunBy(
                    runId,
                    resultId,
                    AzureClient.getCurrentUserId()
            );


            return resultId;
        }
    }

    public static void attachFileToResult(
            int runId,
            int resultId,
            byte[] file,
            String fileName
    ) throws IOException {

        String endpoint = AzureClient.getProject()
                + "/_apis/test/Runs/" + runId
                + "/Results/" + resultId
                + "/attachments?api-version=7.1";

        JSONObject body = new JSONObject();

        body.put("stream", Base64.getEncoder().encodeToString(file));
        body.put("fileName", fileName);
        body.put("comment", "Extent Report - Resultado consolidado");
        body.put("attachmentType", "GeneralAttachment");

        try (Response response = AzureClient.post(
                endpoint,
                RequestBody.create(
                        body.toString(),
                        MediaType.parse("application/json")
                )
        )) {

            if (!response.isSuccessful()) {
                throw new IOException(
                        "Error adjuntando Extent al Test Result "
                                + resultId
                                + " | HTTP " + response.code()
                                + " | " + response.body().string()
                );
            }

            logger.info(
                    "📎 Extent adjuntado | Run {} | Result {}",
                    runId,
                    resultId
            );
        }
    }

    public static void attachFileToRun(
            int runId,
            byte[] file,
            String fileName
    ) throws IOException {

        String endpoint = AzureClient.getProject()
                + "/_apis/test/Runs/" + runId
                + "/attachments?api-version=7.1";

        String base64 = Base64.getEncoder().encodeToString(file);

        JSONObject body = new JSONObject();
        body.put("stream", base64);
        body.put("fileName", fileName);
        body.put("comment", "Extent Report - Ejecución completa");
        body.put("attachmentType", "GeneralAttachment");

        try (Response response = AzureClient.post(
                endpoint,
                RequestBody.create(
                        body.toString(),
                        MediaType.parse("application/json")
                )
        )) {

            if (!response.isSuccessful()) {
                String error = response.body() != null
                        ? response.body().string()
                        : "Sin detalle";

                throw new IOException(
                        "Error adjuntando Extent al Test Run "
                                + runId
                                + " | HTTP " + response.code()
                                + " | " + error
                );
            }

            logger.info(
                    "📎 Extent Report adjuntado al Test Run {}",
                    runId
            );
        }
    }

    public static void updateTestCaseFields(
            int testCaseId,
            String priority,
            String tipoTest,
            String tipoSuite,
            String component,
            String tags
    ) throws IOException {

        String endpoint = AzureClient.getProject() +
                "/_apis/wit/workitems/" + testCaseId + "?api-version=7.1";


        List<String> operations = new ArrayList<>();

// TAGS
        if (tags != null) {
            operations.add("""
                    {
                      "op": "add",
                      "path": "/fields/System.Tags",
                      "value": "%s"
                    }
                    """.formatted(tags.replace(",", ";")));
        }

// PRIORITY
        if (priority != null) {
            operations.add("""
                    {
                      "op": "add",
                      "path": "/fields/Microsoft.VSTS.Common.Priority",
                      "value": %s
                    }
                    """.formatted(priority));
        }

// TIPO TEST
        //if (tipoTest != null) {
        operations.add("""
                {
                  "op": "add",
                  "path": "/fields/Custom.TipoTest",
                  "value": "Web"
                }
                """.formatted(tipoTest));
        //}

// TIPO SUITE
        //if (tipoSuite != null) {
        operations.add("""
                {
                  "op": "add",
                  "path": "/fields/Custom.TipoSuite",
                  "value": "Regresión"
                }
                """.formatted(tipoSuite));
        // }

// COMPONENT
        if (component != null) {
            operations.add("""
                    {
                      "op": "add",
                      "path": "/fields/Custom.Component",
                      "value": "%s"
                    }
                    """.formatted(component));
        }

        //automated STATUS
        operations.add("""
                 {
                  "op": "add",
                  "path": "/fields/System.State",
                  "value": "Automated"
                 }   \s
                \s""");


        if (operations.isEmpty()) {
            return;
        }


        String body = "[" + String.join(",", operations) + "]";

        try (Response response = AzureClient.patch(endpoint, body)) {
            AzureClient.getValidatedBody(response);
            //System.out.println("🛠 UPDATE STATUS: " + response.code());
            //System.out.println("🛠 UPDATE RESPONSE: " + response.body().string());
        }
    }

    private static String buildParametersDefinition(List<Map<String, String>> examples) {
        if (examples == null || examples.isEmpty()) return "";
        StringBuilder xml = new StringBuilder();
        xml.append("<parameters>");
        examples.get(0).keySet()
                .forEach(k -> xml.append("<param name=\"").append(k).append("\" />"));
        xml.append("</parameters>");
        return xml.toString();
    }

    private static String transformStep(String step, List<String> paramOrder) {
        return step;
    }

    private static String buildLocalDataSource(List<Map<String, String>> examples) {

        if (examples == null || examples.isEmpty()) return "";

        StringBuilder xml = new StringBuilder();

        xml.append("<NewDataSet>");

        for (Map<String, String> row : examples) {

            xml.append("<Table1>");

            row.forEach((k, v) ->
                    xml.append("<")
                            .append(k)
                            .append(">")
                            .append(v)
                            .append("</")
                            .append(k)
                            .append(">")
            );

            xml.append("</Table1>");
        }

        xml.append("</NewDataSet>");

        return xml.toString();
    }

    public static Integer findTestCaseByAutomationId(String automationId) throws IOException {

        if (automationId == null) return null;

        String query = """
                {
                  "query": "SELECT [System.Id] FROM WorkItems 
                            WHERE [System.WorkItemType] = 'Test Case'
                            AND [System.Tags] CONTAINS 'tc:%s'"
                }
                """.formatted(automationId);

        RequestBody body = RequestBody.create(
                query,
                MediaType.parse("application/json")
        );

        String endpoint = AzureClient.getProject() + "/_apis/wit/wiql?api-version=7.1";

        try (Response response = AzureClient.post(endpoint, body)) {

            String responseBody = AzureClient.getValidatedBody(response);
            JsonNode root = mapper.readTree(responseBody);

            JsonNode workItems = root.get("workItems");

            if (workItems != null && workItems.size() > 0) {
                return workItems.get(0).get("id").asInt();
            }
        }

        return null;
    }


    public static void debugIterations(
            int runId,
            int resultId,
            int expectedIterations
    ) throws IOException {

        String endpoint = AzureClient.getProject()
                + "/_apis/test/Runs/" + runId
                + "/Results/" + resultId
                + "/iterations?includeActionResults=true"
                + "&api-version=7.1";

        try (Response response = AzureClient.get(endpoint)) {

            String body = AzureClient.getValidatedBody(response);

            JsonNode root = mapper.readTree(body);
            JsonNode values = root.path("value");

            if (!values.isArray()) {
                throw new IOException(
                        "Azure no devolvió una lista de iteraciones: " + body
                );
            }

            int actualIterations = values.size();

            logger.info(
                    "Azure Iterations | runId={} | resultId={} | esperadas={} | obtenidas={}",
                    runId,
                    resultId,
                    expectedIterations,
                    actualIterations
            );

            if (actualIterations != expectedIterations) {
                throw new IOException(
                        "Azure no persistió todas las iteraciones. "
                                + "Esperadas: " + expectedIterations
                                + " | Obtenidas: " + actualIterations
                                + " | runId: " + runId
                                + " | resultId: " + resultId
                );
            }

//            logger.info(
//                    "Validación de iteraciones exitosa | {} iteraciones",
//                    actualIterations
//            );
        }
    }

    public static void updateTestResultWithSteps(
            int runId,
            int resultId,
            List<String> steps,
            Integer failedStepIndex
    ) throws IOException {

        List<String> actionResults = new ArrayList<>();

        for (int i = 0; i < steps.size(); i++) {

            String actionPath = String.format("%08d", i + 1);

            String stepOutcome = getStepOutcome(i, failedStepIndex);

            actionResults.add("""
                    {
                      "actionPath": "%s",
                      "iterationId": 1,
                      "outcome": "%s",
                      "comment": %s
                    }
                    """.formatted(
                    actionPath,
                    stepOutcome,
                    mapper.writeValueAsString(steps.get(i))
            ));
        }

        String iterationOutcome =
                failedStepIndex == null ? "Passed" : "Failed";

        String body = """
                [
                  {
                    "id": %d,
                    "state": "Completed",
                    "outcome": "%s",
                    "iterationDetails": [
                      {
                        "id": 1,
                        "outcome": "%s",
                        "comment": "Iteración 1 - %s",
                        "actionResults": [
                          %s
                        ]
                      }
                    ]
                  }
                ]
                """.formatted(
                resultId,
                iterationOutcome,
                iterationOutcome,
                iterationOutcome,
                String.join(",", actionResults)
        );

        String endpoint = AzureClient.getProject()
                + "/_apis/test/Runs/" + runId
                + "/results?api-version=7.1";

        try (Response response = AzureClient.patchJsonBody(endpoint, body)) {
            AzureClient.getValidatedBody(response);
        }
    }

    public static void updateTestResultWithIterations(
            int runId,
            int resultId,
            List<AzureIteration> iterations
    ) throws IOException {

        if (iterations == null || iterations.isEmpty()) {
            throw new IllegalArgumentException(
                    "No existen iteraciones para publicar en Azure."
            );
        }

        List<Map<String, Object>> iterationDetails = new ArrayList<>();

        boolean anyFailed = false;

        for (int i = 0; i < iterations.size(); i++) {

            AzureIteration iteration = iterations.get(i);
            int iterationId = i + 1;

            if (!"Passed".equalsIgnoreCase(iteration.outcome())) {
                anyFailed = true;
            }

            List<Map<String, Object>> actionResults = new ArrayList<>();

            for (int stepIndex = 0;
                 stepIndex < iteration.steps().size();
                 stepIndex++) {

                Map<String, Object> action = new LinkedHashMap<>();

                action.put(
                        "actionPath",
                        String.format("%08d", stepIndex + 1)
                );

                action.put("iterationId", iterationId);

                action.put(
                        "outcome",
                        getStepOutcome(
                                stepIndex,
                                iteration.failedStepIndex()
                        )
                );

                action.put(
                        "comment",
                        iteration.steps().get(stepIndex)
                );

                actionResults.add(action);
            }

            Map<String, Object> detail = new LinkedHashMap<>();

            detail.put("id", iterationId);
            detail.put("outcome", iteration.outcome());
            detail.put(
                    "comment",
                    "Iteración " + iterationId + " - " + iteration.outcome()
            );
            detail.put("actionResults", actionResults);

            iterationDetails.add(detail);
        }

        Map<String, Object> result = new LinkedHashMap<>();

        result.put("id", resultId);
        result.put("state", "Completed");
        result.put("outcome", anyFailed ? "Failed" : "Passed");
        result.put("iterationDetails", iterationDetails);

        String body = mapper.writeValueAsString(List.of(result));

        String endpoint = AzureClient.getProject()
                + "/_apis/test/Runs/" + runId
                + "/results?api-version=7.1";

        try (Response response = AzureClient.patchJsonBody(endpoint, body)) {

            String responseBody = AzureClient.getValidatedBody(response);

            logger.info(
                    "Azure Test Result actualizado | runId={} | resultId={} | iteraciones={} | outcome={}",
                    runId,
                    resultId,
                    iterations.size(),
                    anyFailed ? "Failed" : "Passed"
            );
        }
    }


    private static String getStepOutcome(
            int index,
            Integer failedStepIndex
    ) {

        if (failedStepIndex == null) {
            return "Passed";
        }

        if (index < failedStepIndex) {
            return "Passed";
        }

        if (index == failedStepIndex) {
            return "Failed";
        }

        return "NotExecuted";
    }

    public static void updateResultRunBy(
            int runId,
            int resultId,
            String userId
    ) throws IOException {
        String body = """
           [
             {
               "id": %d,
               "runBy": {
                 "id": "%s"
               }
             }
           ]
           """.formatted(resultId, userId);
        try (Response response = AzureClient.patchJsonBody(
                AzureClient.getProject()
                        + "/_apis/test/Runs/"
                        + runId
                        + "/results?api-version=7.1",
                body
        )) {
            AzureClient.getValidatedBody(response);
        }
    }

    public static void completeTestRun(int runId) throws IOException {

        String endpoint = AzureClient.getProject()
                + "/_apis/test/runs/" + runId
                + "?api-version=7.1";

        JSONObject body = new JSONObject();
        body.put("state", "Completed");

        try (Response response = AzureClient.patch(
                endpoint,
                body.toString(),
                "application/json"
        )) {

            if (!response.isSuccessful()) {
                String error = response.body() != null
                        ? response.body().string()
                        : "Sin detalle";

                throw new IOException(
                        "Error cerrando Test Run " + runId
                                + " | HTTP " + response.code()
                                + " | " + error
                );
            }

            logger.info("✅ Test Run {} cerrado correctamente", runId);
        }
    }

}






