package utils.api.login;

import io.restassured.response.Response;
import org.junit.jupiter.api.Assertions;


import static io.restassured.RestAssured.given;

public class MsCambioClave {

    private static final String URL_CAMBIO_CLAVE =
            "http://osbcqa.bice.local/Claves/CambioClave/CambioClaveGral?wsdl=null";

    public void cambiarClave(String rut) {

        String requestXml = generarRequestCambioClave(rut);

        System.out.println("========== REQUEST ==========");
        System.out.println(requestXml);
        System.out.println("=============================");

        Response response = given()
                .header("Content-Type", "application/xml")
                .body(requestXml)
                .when()
                .post(URL_CAMBIO_CLAVE)
                .then()
                .extract()
                .response();

        System.out.println("========== RESPONSE ==========");
        System.out.println("STATUS CODE: " + response.getStatusCode());
        System.out.println(response.asString());
        System.out.println("==============================");

        Assertions.assertEquals(
                response.getStatusCode(),
                200,
                "Error al consumir el servicio CambioClaveGral"
        );
    }

    private String generarRequestCambioClave(String rut) {
        return
                "<soapenv:Envelope xmlns:soapenv=\"http://schemas.xmlsoap.org/soap/envelope/\" "
                        + "xmlns:cam=\"http://bpel.bice.cl/CambioClaveGral\">"
                        + "<soapenv:Header/>"
                        + "<soapenv:Body>"
                        + "<cam:CambioClaveGral>"
                        + "<cam:rut>" + rut + "</cam:rut>"
                        + "<cam:canal>PORTAL</cam:canal>"
                        + "<cam:ipOrigen>10.1.3.161</cam:ipOrigen>"
                        + "<cam:usuario>SMARTINEZ</cam:usuario>"
                        + "<cam:sucursal>01</cam:sucursal>"
                        + "<cam:clave>D3?whG</cam:clave>"
                        //<!--corresponde a bice01 -->
                        + "<cam:tipoCliente>5</cam:tipoCliente>"
                        + "</cam:CambioClaveGral>"
                        + "</soapenv:Body>"
                        + "</soapenv:Envelope>";
    }
}