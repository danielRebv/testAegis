package stepsdefinitions.tarjetas_credito.consultar;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import pages.tarjetas_credito.consultar.EstadoCuentaInternacionalPage;

public class EstadoCuentaInternacionalSteps {

    EstadoCuentaInternacionalPage estadoCuentaInternacionalPage = new EstadoCuentaInternacionalPage();

    @And("valido pantalla estado de cuenta internacional")
    public void validoPantallaEstadoDeCuentaInternacional() {
        estadoCuentaInternacionalPage.validarPantallaEstadoCuentaInternacional();
    }

    @Then("visualizo documento ultimo periodo de facturacion en estado cuenta internacional")
    public void visualizoDocumentoUltimoPeriodoDeFacturacionEnEstadoCuentaInternacional() {
        estadoCuentaInternacionalPage.visualizarUltimoEstadoCuentaInternacional();
    }

    @Then("descargo archivo ultimo periodo de facturacion en estado cuenta internacional")
    public void descargoArchivoUltimoPeriodoDeFacturacionEnEstadoCuentaInternacional() {
        estadoCuentaInternacionalPage.descargarUltimoEstadoCuentaInternacional();
    }

    @Then("valido mensaje {string} en estado cuenta internacional")
    public void validoMensajeEnEstadoCuentaInternacional(String mensajeError) {
        estadoCuentaInternacionalPage.validoMensajeEstadoCuenta(mensajeError);
    }

    @Then("valido el mensaje de error pagina ya no existe en tarjeta de credito internacional")
    public void validoElMensajeDeErrorPaginaYaNoExisteEnTarjetaDeCreditoInternacional() {
        estadoCuentaInternacionalPage.validoLblPaginaNoExisteCambiadaLugar();
    }
}
