package api.faculties;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.junit.jupiter.api.Assertions;
import java.util.*;
import java.util.stream.Collectors;
import static io.restassured.RestAssured.given;


public class MsFacultiesInvestment {

    static class FacultyInfo {
        String faculty;
        boolean canOperate;

        FacultyInfo(String faculty, boolean canOperate) {
            this.faculty = faculty;
            this.canOperate = canOperate;
        }
    }

    private static final String BASE_URL_FACULTY = "https://apiqa.bice.local/ms-faculties-investment/v1/faculties";

    public Response obtenerFacultadesUsuario(String rutApoderado, String rutEmpresa) {

        Map<String, Object> operators = new HashMap<>();
        operators.put("validateAllFaculties", true);
        operators.put("facultiesToRead", Collections.emptyList());
        operators.put("facultiesToOperate", Arrays.asList("094","095"));
        operators.put("typeContract", Arrays.asList("164","166","167"));
        operators.put("amount", 0);
        operators.put("flag", "2");

        Map<String, Object> fisban = new HashMap<>();
        fisban.put("validateAllFaculties", true);
        fisban.put("facultiesToRead", Collections.emptyList());
        fisban.put("facultiesToOperate", Arrays.asList("057","056","048"));
        fisban.put("amount", 0);
        fisban.put("flag", "2");

        Map<String, Object> body = new HashMap<>();
        body.put("operators", operators);
        body.put("fisban", fisban);

        return given()
                .relaxedHTTPSValidation()
                .contentType(ContentType.JSON)
                .header("trx-canal", "IE")
                .header("x-trace-id", "550e8400-e29b-41d4-a716-446655440000")
                .header("x-rut-usuario", rutApoderado)
                .header("x-rut-cliente", rutEmpresa)
                .body(body)
                .when()
                .post(BASE_URL_FACULTY)
                .then()
                .statusCode(200)
                .log()
                .all()
                .extract()
                .response();
    }

    public void obtenerFacultades(String rutApoderado, String rutEmpresa) throws JsonProcessingException {
        Response response = obtenerFacultadesUsuario(rutApoderado, rutEmpresa);

        ObjectMapper mapper = new ObjectMapper();
        JsonNode root = mapper.readTree(response.getBody().asString());

        List<FacultyInfo> result = new ArrayList<>();
        JsonNode facultadesOperador = root.path("operators").path("faculties");
        agregarFacultades(facultadesOperador, result);

        JsonNode facultadesFisban = root.path("fisban").path("faculties");
        agregarFacultades(facultadesFisban, result);

        result.forEach(f ->
                System.out.println(f.faculty + " - canOperate: " + f.canOperate)
        );

    }


    private static void agregarFacultades(JsonNode facultades, List<FacultyInfo> result) {
        if (facultades.isArray()) {
            for (JsonNode f : facultades) {
                result.add(new FacultyInfo(
                        f.path("faculty").asText(),
                        f.path("canOperate").asBoolean()
                ));
            }
        }
    }

    public void validarFactultadEsperadaFisban(String rutApoderado, String rutEmpresa, String facultad) throws JsonProcessingException {
        Response response = obtenerFacultadesUsuario(rutApoderado, rutEmpresa);

        ObjectMapper mapper = new ObjectMapper();
        JsonNode root = mapper.readTree(response.getBody().asString());

        Set<String> facultiesCanOperate = new HashSet<>();

        for (JsonNode f : root.path("fisban").path("faculties")) {
            if (f.path("canOperate").asBoolean()) {
                facultiesCanOperate.add(f.path("faculty").asText());
            }
        }

        String facultadesEsperadas = facultad.replaceAll("([A-Z])\\w+", " ").replace("y", ",");
        Set<String> expectedFaculties = Arrays.stream(facultadesEsperadas.split(","))
                .map(String::trim)
                .collect(Collectors.toSet());

        if (!facultiesCanOperate.equals(expectedFaculties)) {
            throw new AssertionError(
                    "ERROR: Se esperaba "+expectedFaculties+" pero fue: " + facultiesCanOperate
            );
        } else {
            System.out.println("Se validan facultades esperadas: " + expectedFaculties);
        }
    }

    public void validarFacultadOperadorIdContrado(String facultadOperador, String idContrato, String rutApoderado, String rutEmpresa) {
        if (validarCodigoOperador(facultadOperador)){
            System.out.println("Facultad Operador valido");
        } else {
            Assertions.fail("Código de operador no valido, revisar [\"095\", \"096\", \"097\"]");
        }
        Response response = obtenerFacultadesUsuario(rutApoderado, rutEmpresa);
        Assertions.assertTrue(facultadOperador(response,facultadOperador,idContrato), "Fallo por data");
        System.out.println("Se valida operador con facultad " + facultadOperador + " con id contrato " + idContrato);
    }

    public boolean facultadOperador(Response response, String facultadOperador, String idContrato) {
        return response.jsonPath()
                .getList("operators.faculties", Map.class)
                .stream()
                .filter(f -> facultadOperador.equals(f.get("faculty")))
                .anyMatch(f -> idContrato.equals(f.get("contractId")) &&
                        Boolean.TRUE.equals(f.get("canOperate")));
    }

    public void validarFacultadSoloApoderado(String rutApoderado, String facultadApoderado, String rutEmpresa) {
        Response response = obtenerFacultadesUsuario(rutApoderado, rutEmpresa);
        Assertions.assertTrue(facultadApoderado(response,facultadApoderado), "Fallo por data");
        System.out.println("Se valida apoderado con facultad" + facultadApoderado + " y sin contratos como operador");
    }

    public boolean facultadApoderado(Response response, String facultadApoderado) {
        Assertions.assertTrue(response.jsonPath()
                        .getList("operators.faculties", Map.class)
                        .stream()
                        .noneMatch(f -> Boolean.TRUE.equals(f.get("canOperate")))
                ,"Tiene Facultades activas como operador"
        );
        return response.jsonPath()
                .getList("fisban.faculties", Map.class)
                .stream()
                .filter(f -> facultadApoderado.equals(f.get("faculty")))
                .anyMatch(f -> Boolean.TRUE.equals(f.get("canOperate")));
    }


    public boolean validarCodigoOperador(String codOperador) {
        return codOperador != null && codOperador.matches("0\\d{2}");
    }


}
