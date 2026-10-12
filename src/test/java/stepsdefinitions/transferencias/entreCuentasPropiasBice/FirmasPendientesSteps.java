package stepsdefinitions.transferencias.entreCuentasPropiasBice;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import pages.transferencias.entreCuentasPropiasBice.FirmasPendientesPage;

public class FirmasPendientesSteps {

    FirmasPendientesPage firmasPendientesPage = new FirmasPendientesPage();

    @Then("valido que puedo acceder a la pantalla de Firma de operaciones")
    public void validoQuePuedoAccederALaPantallaDeFirmaDeOperaciones() {
        firmasPendientesPage.validarPantallaCargada();
    }

    @And("valido que se despliegan las operaciones pendientes de firma")
    public void validoQueSeDesplieganLasOperacionesPendientesDeFirma() {
        firmasPendientesPage.validarColumnaOperaciones();
    }

    @Then("valido mensaje no operaciones pendientes de firma")
    public void validoMensajeNoOperacionesPendientesDeFirma() {
        firmasPendientesPage.validarMsjNoOperaciones();
    }

    @Then("valido que se despliega detalle de la operacion")
    public void validoQueSeDespliegaDetalleDeLaOperacion() {
        firmasPendientesPage.validarDespliegueDetalle();
    }

    @And("valido que se pueden abrir {string} detalles en paralelo")
    public void validoQueSePuedenAbrirDosDetallesEnParalelo(String cantidad) {
        firmasPendientesPage.desplegarDetallesOperacion(cantidad);
        firmasPendientesPage.validarDosDetallesDesplegados();
    }

    @Then("valido que se despliega el desafio de bicepass")
    public void validoQueSeDespliegaElDesafioDeBicepass() {
        firmasPendientesPage.validarDespliegueBicePass();
    }

    @Then("valido que se despliega comprobante de la operacion")
    public void validoQueSeDespliegaComprobante() {
        firmasPendientesPage.validarDespliegueComprobante();
    }

    @And("valido que operacion ya no existe al volver al panel")
    public void validoQueOperacionYaNoExisteAlVolverAlPanel() {
        firmasPendientesPage.irAlPanelDesdeComprobante();
        firmasPendientesPage.validarOperacionNoExiste();
    }

    @And("retorno a la primera pestana")
    public void retornoALaPrimeraPestana() {
        firmasPendientesPage.retornarPrimeraVentana();
    }

    @And("completo flujo de {string} en primera operacion")
    public void completoFlujoDeEnPrimeraOperacion(String accion) {
        firmasPendientesPage.completarAccionOperacion(accion);
    }

    @And("valido comprobante indicando que la operacion fue firmada exitosamente y no quedan firmas pendientes")
    public void validoComprobanteIndicandoQueLaOperacionFueFirmadaExitosamenteYNoQuedanFirmasPendientes() {
        firmasPendientesPage.validarComprobanteFirma();
    }

    @Then("visualizo mensaje No pudimos {string} la transferencia")
    public void visualizoMensajeNoPudimosLaTransferencia(String accion) {
        firmasPendientesPage.validarMsjNoPudimos(accion);
    }

    @Then("valido que boton {string} me redigire a vista {string}")
    public void validoQueBotonMeRedigireAVista(String btn, String vista) {
        firmasPendientesPage.presionarBtnDesdeComprbnte(btn);
        firmasPendientesPage.validarRedireccionamiento(vista);
    }

    @And("valido comprobante indicando que la operacion fue firmada pero aun quedan firmas pendientes")
    public void validoComprobanteLaOperacionFueFirmadaAunQuedanFirmasPendientes() {
        firmasPendientesPage.validarComprobanteFirmaPendiente();
    }
}
