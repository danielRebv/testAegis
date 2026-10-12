package stepsdefinitions.tarjetas_credito.consultar;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import pages.tarjetas_credito.consultar.EstadoCuentaNacionalPage;

public class EstadoCuentaNacionalSteps {

    EstadoCuentaNacionalPage estadoCuentaNacionalPage = new EstadoCuentaNacionalPage();

    @And("valido pantalla estado de cuenta nacional")
    public void validoPantallaEstadoDeCuentaNacional() {
        estadoCuentaNacionalPage.validarPantallaEstadoCuentaNacional();
    }

    @Then("visualizo documento ultimo periodo de facturacion en estado cuenta nacional")
    public void visualizoDocumentoUltimoPeriodoDeFacturacionEnEstadoCuentaNacional() {
        estadoCuentaNacionalPage.visualizarUltimoEstadoCuentaNacional();
    }

    @Then("descargo archivo ultimo periodo de facturacion en estado cuenta nacional")
    public void descargoArchivoUltimoPeriodoDeFacturacionEnEstadoCuentaNacional() {
        estadoCuentaNacionalPage.descargarUltimoEstadoCuentaNacional();
    }

    @Then("valido mensaje {string} en estado cuenta nacional")
    public void validoMensajeEnEstadoCuentaNacional(String mensajeError) {
        estadoCuentaNacionalPage.validoMensajeEstadoCuenta(mensajeError);
    }

    @Then("valido respuesta de acceso {string} en estado de cuenta nacional")
    public void validoRespuestaDeAcceso(String encabezado) {
        estadoCuentaNacionalPage.validarRespuestaAcceso(encabezado);
    }
}
