package stepsdefinitions.tarjetas_credito.consultar;

import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import pages.tarjetas_credito.consultar.SaldosMovimientosPage;

public class SaldosMovimientosSteps {

    SaldosMovimientosPage saldosMovimientosPage = new SaldosMovimientosPage();

    @And("valido pantalla saldos y movimientos de tarjeta de credito")
    public void validoPantallaSaldosYMovimientosDeTarjetaDeCredito() {
        saldosMovimientosPage.validarPantallaEstadoCuentaInternacional();
    }

    @And("selecciono primera tarjeta bloqueada en saldos y movimientos tarjeta de credito")
    public void seleccionoPrimeraTarjetaBloqueadaEnSaldosYMovimientosTarjetaDeCredito() {
        saldosMovimientosPage.seleccionarPrimeraTCBloqueada();
    }

    @And("selecciono la tarjeta {string} en saldos y movimientos tarjeta de credito")
    public void seleccionoLaTarjetaEnSaldosYMovimientosTarjetaDeCredito(String numeroTarjeta) {
        saldosMovimientosPage.seleccionarTarjetaCredito(numeroTarjeta);
    }

    @Then("visualizo que al tener mas de cuatro tarjetas se genera un desplegable")
    public void visualizoQueAlTenerMasDeCuatroTarjetasSeGeneraUnDesplegable() {
        saldosMovimientosPage.validacionCantidadTarjetasDesplegadas();
    }

    @Then("visualizo que la tarjeta esta bloqueada en saldos y movimientos tarjeta de credito")
    public void visualizoQueLaTarjetaEstaBloqueadaEnSaldosYMovimientosTarjetaDeCredito() {
        saldosMovimientosPage.validacionTarjetaBloqueadaDdlTarjetas();
    }

    @Then("valido mensaje {string} en saldos y movimientos tarjeta de credito")
    public void validoMensajeEnSaldosYMovimientosTarjetaDeCredito(String mensaje) {
        saldosMovimientosPage.validarMsjTarjetaCredito(mensaje);
    }

    @And("selecciono primera tarjeta activa en saldos y movimientos tarjeta de credito")
    public void seleccionoPrimeraTarjetaActivaEnSaldosYMovimientosTarjetaDeCredito() {
        saldosMovimientosPage.seleccionarPrimeraTCActiva();
    }

    @And("visualizo saldos nacional e internacional en tarjeta de credito")
    public void visualizoSaldosNacionalEInternacionalEnTarjetaDeCredito() {
        saldosMovimientosPage.validacionSaldosTarjeta();
    }

    @And("selecciono pestana de transacciones con tarjeta de credito {string}")
    public void seleccionoPestanaDeransaccionesConTarjetaDeCredito(String tipoTransaccion) {
        saldosMovimientosPage.seleccionarTabTransacciones(tipoTransaccion);
    }

    @And("selecciono pestana de movimientos {string} con tarjeta de credito")
    public void seleccionoPestanaDeMovimientosConTarjetaDeCredito(String tipoMovimiento) {
        saldosMovimientosPage.seleccionarTabMovimientos(tipoMovimiento);
    }

    @Then("visualizo cargo y abonos realizados con tarjeta de credito")
    public void visualizoCargoYAbonosRealizadosConTarjetaDeCredito() {
        saldosMovimientosPage.validoAbonosCargosEnMovimientos();
    }

    @And("presiono monto y valido orden descendente de columna en movimientos tarjeta de credito")
    public void presionoMontoYValidoOrdenDescendenteDeColumnaEnMovimientosTarjetaDeCredito() {
        saldosMovimientosPage.validarOrdenMovimientosMontoAsc();
    }

    @And("presiono fecha y valido orden ascendente de columna en movimientos tarjeta de credito")
    public void presionoFechaYValidoOrdenAscendenteDeColumnaEnMovimientosTarjetaDeCredito() {
        saldosMovimientosPage.validarOrdenMovimientosFechaAsc();
    }

    @And("valido filtro por tipo de movimiento {string} en tarjeta de credito")
    public void validoFiltroPorTipoDeMovimientoEnTarjetaDeCredito(String tipoMovimiento) {
        saldosMovimientosPage.validarFiltroPorTipoMovimiento(tipoMovimiento);
    }

    @And("busco movimientos por la descripcion {string} y valido la busqueda")
    public void buscoMovimientosPorLaDescripcionYValidoLaBusqueda(String descripcion) {
        saldosMovimientosPage.validarMovimientoBuscado(descripcion);
    }

    @And("valido descarga de pdf movimientos de tarjeta de credito")
    public void validoDescargaDePdfMovimientosDeTarjetaDeCredito() {
        saldosMovimientosPage.validarDescargarPdfMovimientos();
    }

    @Then("valido respuesta de acceso {string} en saldos y movimientos de tarjeta de credito")
    public void validoRespuestaDeAcceso(String encabezado) {
        saldosMovimientosPage.validarRespuestaAcceso(encabezado);
    }
}
