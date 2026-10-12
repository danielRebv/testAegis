package utils.api.faculties;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import core.BasePage;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.junit.jupiter.api.Assertions;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;

import static io.restassured.RestAssured.given;

public class MsFacultiesInvestment extends BasePage {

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
        Map<String, Object> body = Map.of(
                "operators", Map.of(
                        "validateAllFaculties", true,
                        "facultiesToRead", List.of(),
                        "facultiesToOperate", List.of("094", "095"),
                        "typeContract", List.of("164", "166", "167"),
                        "amount", 0,
                        "flag", "2"
                ),
                "fisban", Map.of(
                        "validateAllFaculties", true,
                        "facultiesToRead", List.of(),
                        "facultiesToOperate", List.of("057", "056", "048"),
                        "amount", 0,
                        "flag", "2"
                )
        );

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
        JsonNode root = new ObjectMapper().readTree(obtenerFacultadesUsuario(rutApoderado, rutEmpresa).getBody().asString());

        Stream.of(root.path("operators").path("faculties"), root.path("fisban").path("faculties"))
                .filter(JsonNode::isArray)
                .flatMap(nodo -> StreamSupport.stream(nodo.spliterator(), false))
                .map(f -> new FacultyInfo(f.path("faculty").asText(), f.path("canOperate").asBoolean()))
                .forEach(f -> System.out.println(f.faculty + " - canOperate: " + f.canOperate));
    }


    public void validarFactultadEsperadaFisban(String rutApoderado, String rutEmpresa, String facultad) throws JsonProcessingException {
        JsonNode root = new ObjectMapper().readTree(obtenerFacultadesUsuario(rutApoderado, rutEmpresa).getBody().asString());

        Set<String> facultiesCanOperate = StreamSupport.stream(root.path("fisban").path("faculties").spliterator(), false)
                .filter(f -> f.path("canOperate").asBoolean())
                .map(f -> f.path("faculty").asText())
                .collect(Collectors.toSet());

        Set<String> expectedFaculties = Arrays.stream(facultad.replaceAll("([A-Z])\\w+", " ").replace("y", ",").split(","))
                .map(String::trim)
                .collect(Collectors.toSet());

        if (!facultiesCanOperate.equals(expectedFaculties)) {
            throw new AssertionError("ERROR: Se esperaba " + expectedFaculties + " pero fue: " + facultiesCanOperate);
        }

        printSuccess("Se validan facultades esperadas: " + expectedFaculties);
    }


    public void validarFacultadOperadorIdContrado(String facultadOperador, String idContrato, String rutApoderado, String rutEmpresa) {
        if (validarCodigoOperador(facultadOperador)){
            System.out.println("Facultad Operador valido");
        } else {
            Assertions.fail("Código de operador no valido, revisar [\"095\", \"096\", \"097\"]");
        }
        Response response = obtenerFacultadesUsuario(rutApoderado, rutEmpresa);
        Assertions.assertTrue(facultadOperador(response,facultadOperador,idContrato), "Fallo por data");
        printSuccess("Se valida operador con facultad " + facultadOperador + " con id contrato " + idContrato);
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
        printSuccess("Se valida apoderado con facultad" + facultadApoderado + " y sin contratos como operador");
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
