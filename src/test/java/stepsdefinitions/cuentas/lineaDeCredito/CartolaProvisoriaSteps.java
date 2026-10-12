package stepsdefinitions.cuentas.lineaDeCredito;

import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import pages.cuentas.lineaDeCredito.CartolaProvisoriaPage;

public class CartolaProvisoriaSteps {

    CartolaProvisoriaPage cartolaProvisoriaPage = new CartolaProvisoriaPage();


    @Then("se cargan los movimientos de la cartola provisoria")
    public void seCarganLosMovimientosDeLaCartolaProvisoria() {
        cartolaProvisoriaPage.validarMovimientosCargados();
    }

    @And("valido que a cada movimiento se muestra el Saldo posterior a ese movimiento")
    public void validoQueAcadaMovimientoSeMuestreElSaldoPosteriorAeseMovimiento() {
        cartolaProvisoriaPage.validarSaldoEnUltimaColumna();
    }

    @Then("se visualiza el resumen con los campos {string}")
    public void validarResumen(String campos) {
        cartolaProvisoriaPage.validarResumenCampos(campos);
    }


    @And("valido que el boton pagina anterior este deshabilitado")
    public void validoBtnPaginaAnteriorDeshabilitado() throws Exception {
        cartolaProvisoriaPage.validoBtnPaginaAnteriorDeshabilitado();
    }

    @And("valido que el boton pagina siguiente este deshabilitado")
    public void validoBtnPaginaSiguienteDeshabilitado() {
        cartolaProvisoriaPage.validoBtnPaginaSiguienteDeshabilitado();
    }

    @And("valido que la pagina actual sea {string}")
    public void validoPaginaActual(String actual) throws Exception {
        cartolaProvisoriaPage.validoPaginaActual(actual);
    }

    @And("selecciono una linea de credito para cartola {string}")
    public void seleccionoLineaCredito(String linea) throws Exception {
        cartolaProvisoriaPage.seleccionoLineaCredito(linea);
    }

    @And("selecciono la pagina siguiente en cartola")
    public void seleccionoPaginaSiguiente() throws Exception {
        cartolaProvisoriaPage.seleccionoPaginaSiguiente();
    }

    @And("selecciono la pagina anterior en cartola")
    public void seleccionoPaginaAnterior() throws Exception {
        cartolaProvisoriaPage.seleccionoPaginaAnterior();
    }

    @And("valido filtro con cantidad de filas {string}")
    public void seleccionoPaginaSiguiente(String filas) throws Exception {
        cartolaProvisoriaPage.validoFilasActual(filas);
    }

    @And("valido linea de credito vigente {string}")
    public void validoLineaCreditoVigente(String linea) throws Exception {
        cartolaProvisoriaPage.validoLineaCreditoVigenteFormato(linea);
    }

    @And("valido que se cierre el dropdown linea de credito")
    public void validoCierreDropdownLineaCredito() throws Exception {
        cartolaProvisoriaPage.validoCierreDropdownLineaCredito();
    }

    @And("valido orden opciones lineas de credito dropdown")
    public void validoOrdenLineasCredito() throws Exception {
        cartolaProvisoriaPage.validoOrdenLineasCredito();
    }

    @And("selecciono la opcion de descarga {string} de la cartola provisoria")
    public void seleccionoOpcionDescarga(String archivo) throws Exception {
        cartolaProvisoriaPage.descargarArchivo(archivo);
    }

    @And("valido modal de preparacion de archivo descarga")
    public void validoModalPrepararArchivoDescarga() throws Exception {
        cartolaProvisoriaPage.validoModalPrepararArchivoDescarga();
    }

    @And("valido los tooltips del resumen en cartola provisoria")
    public void validoTooltipsResumen() throws Exception {
        cartolaProvisoriaPage.validoTooltipsResumen();
    }

    @And("valido archivo {string} descargado correctamente en cartola provisoria")
    public void validoArchivoDescargado(String archivo) throws Exception {
        cartolaProvisoriaPage.validoArchivoDescargado(archivo);
    }

    @And("valido los saldos de cartola provisoria con formato correcto")
    public void validoFormatoSaldos() throws Exception {
        cartolaProvisoriaPage.validoFormatoSaldos();
    }

    @And("valido el contenido del {string} descargado correctamente en cartola provisoria")
    public void validoContenidoArchivo(String archivo) throws Exception {
        cartolaProvisoriaPage.validoContenidoArchivoDescargado(archivo);
    }

    @And("presiono la pagina actual")
    public void seleccionoPaginaActual() throws Exception {
        cartolaProvisoriaPage.seleccionoPaginaActual();
    }

    @And("valido las fechas de cartola provisoria con formato correcto")
    public void validoFormatoFechas() throws Exception {
        cartolaProvisoriaPage.validoFormatoFechas();
    }

    @And("valido que los movimientos esten ordenados correctamente en cartola provisoria")
    public void validoOrdenFechas() throws Exception {
        cartolaProvisoriaPage.validarOrdenFechas();
    }

    @And("valido consistencia de los saldos en cartola provisoria")
    public void validoConsistenciaSaldos() throws Exception {
        cartolaProvisoriaPage.validoConsistenciaSaldos();
    }

    @And("realizo doble click sobre la pagina actual")
    public void realizoDobleClickPaginaActual() throws Exception {
        cartolaProvisoriaPage.realizoDobleClickPaginaActual();
    }

    @And("valido que el rango de fechas sea el correspondiente")
    public void validoRangoFechas() throws Exception {
        cartolaProvisoriaPage.validoRangoFechas();
    }


}
