package stepsdefinitions.pagosMasivos.nominasEnLinea;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import pages.pagosMasivos.nominasEnLinea.FirmarPage;

public class FirmarSteps {

    FirmarPage firmarPage = new FirmarPage();

    @And("valido pantalla principal de firmar nominas en linea")
    public void validoPantallaPrincipalDeFirmarNominasEnLinea() {
        firmarPage.validarPantallaFirmarNominas();
    }

    @Then("valido mensaje no tienes nominas pendientes para firmar")
    public void validoMensajeNoTienesNominasPendientesParaFirmar() {
        firmarPage.validarMensajeSinNominasPendientes();
    }

    @Then("no visualizo pestana firmar nominas en linea")
    public void noVisualizoPestanaFirmarNominasEnLinea() {
        firmarPage.noVisualizarPestanaFirmarNominas();
    }

    @Then("valido orden de fecha descentende en firmar nominas en linea")
    public void validoOrdenDeFechaDescentendeEnFirmarNominasEnLinea() {
        firmarPage.validarOrdenFechasDescendente();
    }

    @Then("valido totalizador contenga los componentes correspondientes")
    public void validoTotalizadorContengaLoscomponentesCorrespondientes() {
        firmarPage.validarTotalizadorFirma();
    }

    @Then("valido espaciado en mensaje de no existencia de nominas en {string}")
    public void validarEspaciadoEnMensajeDeNoExistenciaDeNominas(String tab) {
        firmarPage.ingresarTab(tab);
        firmarPage.validarPaddingContenedorMsgNoNominas();
    }

    @And("firmo el primer registro de nomina con exito")
    public void firmoElPrimerRegistroDeNominaConExito() {
        firmarPage.firmarPrimeraNomina();
    }

    @Then("valido que no se encuentra disponible para firmar la misma nomina")
    public void validoQueNoSeEncuentraDisponibleParaFirmarLaMismaNomina() {
        firmarPage.validarNominaFirmadaDesaparece();
    }

    @And("retorno a la pestana {string} desde comprobante de firma")
    public void retornoALaPestanaFirmarDesdeComprobante(String tab) {
        firmarPage.validarTtlComprobante();
        firmarPage.retornarTabDesdeComprobt(tab);
    }

    @Then("valido que se desplieguen botones {string} {string}")
    public void validoQueSeDesplieguenBotones(String arg0, String arg1) {
        firmarPage.validarBtnsLiberarComprobante();
    }

    @And("firmo las dos primeras operaciones desde el tab firma")
    public void firmoLasDosOperacionesDesdeElTabFirma() {
        firmarPage.ingresarTab("firmas");
        firmarPage.firmarDosNominas();

    }

    @Then("valido que coincida la suma de nominas y cantidad de nominas en comprobante")
    public void validoQueCoincidaLaSumaDeNominasYCantidadDeNominasEnComprobante() {
        firmarPage.validarSumaOpeComprobante();
    }

    @And("valido descarga correcta de resumen individual de registros firmados")
    public void validoDescargaCorrectaDeResumenIndividualDeRegistrosFirmados() {
        firmarPage.descargarResumenesObteniendoDatos();
        firmarPage.validarDescargaResumenes();
    }

    @And("ingreso a tab {string}")
    public void ingresoATab(String tab) {
        firmarPage.ingresarTab(tab);
    }

    @Then("valido que se visualiza nomina con valor {string}")
    public void validoQueSeVisualizaNominaConValor(String valor) {
        firmarPage.validarValorEnRegistroFirma(valor);
    }

    @And("valido comprobante de firma existosa pero pendiente de firmas")
    public void validoComprobanteDeFirmaExistosaPeroPendienteDeFirmas() {
        firmarPage.validarTtlFirmaConFirmaPend();
    }

    @And("valido timeline de nomina {string}")
    public void validoTimelineDeNomina(String estadoFirma) {
        firmarPage.expandirDetalleNomina(estadoFirma);
        firmarPage.validarTimelineFimaParcial();
    }

    @Then("valido el detalle de la nomina en autoriza con dispositivo")
    public void validoElDetalleDeLaNominaEnAutorizaConDispositivo() {
        firmarPage.validarDetallePantallaAutorizacion();
    }

    @And("valido el contador de nominas en pestana firmar")
    public void validoElContadorDeNominasEnPestanaFirmar() {
        firmarPage.validarContadorNominas();
    }

    @And("valido mensaje al ingresar codigo incorrecto en autoriza con dispositivo")
    public void validoMensajeAlIngresarCodigoIncorrectoEnAutorizaConDispositivo() {
        firmarPage.validarMensajeCodigoIncorrecto();
    }
}
