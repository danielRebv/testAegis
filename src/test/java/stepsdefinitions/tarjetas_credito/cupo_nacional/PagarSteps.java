package stepsdefinitions.tarjetas_credito.cupo_nacional;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import pages.tarjetas_credito.cupo_nacional.PagarPage;

public class PagarSteps {

    PagarPage pagarPage = new PagarPage();

    @And("visualizo eskeleton en las secciones {string} {string} y {string}")
    public void visualizoEskeletonEnLasSeccionesY(String arg0, String arg1, String arg2) {
        pagarPage.validarSkeletonVisibles();
    }

    @And("presiono en Elige una tarjeta")
    public void presionoEnEligeUnaTarjeta() {
        pagarPage.desplegarDropdownEligeTc();
    }

    @And("visualizo las opciones de tarjeta en orden alfabetico")
    public void visualizoLasOpcionesDeTarjetaEnOrdenAlfabetico() {
        pagarPage.validarOrdenTarjetas();
    }

    @Then("valido que muestra el numero ofuscado detallando solo los ultimos {int} digitos")
    public void validoQueMuestraElNumeroOfuscadoDetallandoSoloLosUltimosDigitos(int arg0) {
        pagarPage.validarNumerosVisiblesTc();
    }

    @And("valido que secciones carguen correctamente")
    public void validoQueSeccionesCarguenCorrectamente() {
        pagarPage.validarCargaVista();
    }

    @And("visualizo datos en cuenta corriente")
    public void visualizoDatosEnCuentaCorriente() {
        pagarPage.obtenerNroCuentaCorriente();
    }

    @And("valido que al seleccionar cuenta {string} los datos en la cuenta corriente no se haya modificado")
    public void validoQueAlSeleccionarCuentaLosDatosEnLaCuentaCorrienteNoSeHayaModificado(String nroCuenta) {
        pagarPage.clickCuentaDesplegada(nroCuenta);
        pagarPage.validarNoCambioNroCuenta();
    }

    @And("valido que al seleccionar otra cuenta {string} los datos en la cuenta corriente no se haya modificado")
    public void validoQueAlSeleccionarOtraCuentaLosDatosEnLaCuentaCorrienteNoSeHayaModificado(String nroCuenta) {
        pagarPage.seleccionarTarjetaCredito(nroCuenta);
        pagarPage.validarNoCambioNroCuenta();
    }

    @And("selecciono tarjeta de credito {string}")
    public void seleccionoTarjetaDeCredito(String nroCuenta) {
        pagarPage.seleccionarTarjetaCredito(nroCuenta);
    }

    @Then("valido despliegue de cupo utilizado, cupo disponible, cupo total")
    public void validoDespliegueDeCupoUtilizadoCupoDisponibleCupoTotal() {
        pagarPage.validarDatosTc();
    }

    @And("valido carga de {string}")
    public void validoCargaDe(String arg0) {
        pagarPage.validarCargaUltCard();
    }

    @And("selecciono {string} en la seccion Elige cuanto vas a pagar")
    public void seleccionoEnLaSeccionEligeCuantoVasAPagar(String opcion) {
        pagarPage.clickRadiobtnCuantoPagar(opcion);
    }

    @And("ingreso otro monto valido sin usar sobregiro {string}")
    public void ingresoOtroMontoValidoSinUsarSobregiro(String monto) {
        pagarPage.ingresarOtroMonto(monto);
    }

    @Then("valido que el boton Pagar se habilita")
    public void validoQueElBotonPagarSeHabilita() {
        pagarPage.validarBtnPagarHabilitado();
    }

    @And("valido que avanza en el flujo de pago sin indicar alertas")
    public void validoQueAvanzaEnElFlujoDePagoSinIndicarAlertas() {
        pagarPage.validarAvanceAutorizaBice();
    }

    @And("visualizo boton pagar deshabilitado")
    public void visualizoBotonApagardeshabilitado() {
        pagarPage.validarBtnPagarDeshabilitado();
    }

    @And("valido que al presionar boton pagar aparece un spinner en el boton")
    public void validoQueAlPresionarBotonPagarApareceUnSpinnerEnElBoton() {
        pagarPage.clickBtnPagar();
        pagarPage.validarSpinnerBtnPagar();
    }

    @And("ingreso otro monto que sobrepase el monto utilizado")
    public void ingresoOtroMontoQueSobrepaseElMontoUtilizado() {
        pagarPage.ingresarMontoMayorUtilizado();
    }

    @Then("valido que aparezca mensaje de alerta {string}")
    public void validoQueAparezcaMensajeDeAlerta(String msn) {
        pagarPage.validarMsgExcedeCupoUsado();
    }

    @And("visualizo la unica tc del cliente preseleccionada")
    public void visualizoLaUnicaTcDelClientePreseleccionada() {
        pagarPage.validarTarjPreseleccionada();
    }

    @Then("valido que no se puede desplegar opciones de tarjeta")
    public void validoQueNoSePuedeDesplegarOpcionesDeTarjeta() {
        pagarPage.validarListaTcNoDesplegable();
    }

    @And("valido que no aaprece mensaje informativo en la parte superior")
    public void validoQueNoAapreceMensajeInformativoEnLaParteSuperior() {
        pagarPage.validarNoMsgPorNoPac();
    }

    @Then("valido que se muestre mensaje {string}")
    public void validoQueSeMuestreMensaje(String arg0) {
        pagarPage.validarMsjNoContratadaTc();
    }

    @Then("valido respuesta de acceso {string} en pagar tarjeta de credito")
    public void validoRespuestaDeAcceso(String encabezado) {
        pagarPage.validarRespuestaAcceso(encabezado);
    }
}
