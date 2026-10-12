package stepsdefinitions.biceInversiones.resumenInversiones;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.biceInversiones.resumenInversiones.MovimientosPage;

public class MovimientosSteps {

    MovimientosPage movimientosPage = new MovimientosPage();

    @And("selecciono la cuenta de inversion numero {string}")
    public void seleccionoLaCuentaDeInversionNumero(String nroCuenta) throws Exception {
        movimientosPage.seleccionarCuentaInversion(nroCuenta);
    }
    @And("selecciono el filtro de anio {string} y mes {string}")
    public void seleccionoElFiltroDePeriodo(String anio, String mes) throws Exception {
        movimientosPage.filtrarPeriodo(anio, mes);
    }

    @When("seleciono en la tabla el desplegable instrumento")
    public void selectEnLaTablaElDesplegableInstrumento() throws Exception{
        movimientosPage.selectBtnInstrumento();
    }

    @And("selecciono checkbox {string}")
    public void seleccionarCheck(String nombreFiltro) throws Exception {
        movimientosPage.seleccionarFiltro(nombreFiltro);
    }

    @And("selecciono boton aplicar filtros")
    public void aplicarLosFiltro() throws Exception {
        movimientosPage.clickAplicarFiltro();

    }


    @And("se valida que la tabla muestre la lista filtrada {string}")
    public void stepValidarTabla(String nombreFiltro)  throws Exception {
        movimientosPage.validarResultados(nombreFiltro);

    }

    @Then("selecciono limpiar filtros")
    public void borrarfiltros() throws Exception{
        movimientosPage.btnLimpiarFiltros();
    }

    @Then("valido el resultado de movimientos con descarga de PDF con titulo {string} o tabla vacia")
    public void resultadoDeMovimientoyDescargaExitosa(String txt) throws Exception {
        movimientosPage.validarResultadoBusqueda(txt);

    }

    @And("selecciono la página {string} de la tabla")
    public void seleccionoPagina(String numero) throws Exception {
        movimientosPage.irAPagina(numero);
    }

    @And("valido que la página activa sea la {string}")
    public void stepValidarPagina(String numero) {
        movimientosPage.validarPaginaActiva(numero);

    }
    @Then("cambio la cantidad de filas por página a {string}")
    public void cambioFilas(String filas) throws Exception {
        movimientosPage.cambiarFilasPorPagina(filas);
    }

    @And("selecciono la pestana movimientos de caja")
    public void seleccionoPestanaCaja() throws Exception {
        movimientosPage.irAMovimientosCaja();
    }

    @And("selecciono la moneda en movimientos de caja Pesos {string}")
    public void seleccionoLaMonedaEnMovimientosDeCaja(String moneda) throws Exception {
        movimientosPage.seleccionarMoneda(moneda);
    }

    @When("seleciono en la tabla el desplegable categoria")
    public void selectEnLaTablaElDesplegableCategoria() throws Exception {
        movimientosPage.selectBtnCategoria();
    }

    @And("validamos el mensaje aun no tienes habilitada la seccion")
    public void validamosAunNoTienesHabilitadaLaSección() throws Exception {
        movimientosPage.seccionHabilitada();

    }
    @And("seleciono columna  monto clickeable de menor a mayor")
    public void ClickeableMenorMayor() throws Exception {
        movimientosPage.montoClickeableMenorMayor();
    }

    @And("seleccionamos boton con nombre ir a inicio")
    public void seleccionamosbotonIrAlInicio () throws Exception {
        movimientosPage.btnIrAlInicio();
    }

    @And("valido redireccion al inicio")
    public void redireccionarInicio() throws Exception {
        movimientosPage.redireccionarAlInicio();
    }

    @Then("valido el resultado de movimientos de caja monto Dolares o Pesos")
    public void resultadoMonedaEnMonto () throws Exception {
        movimientosPage.monedaEnMonto();
    }

    @Then("selecciono el tab {string} y valido mensaje {string}")
    public void seleccionoElTabYValidoMensaje(String arg0, String arg1) throws Exception {
        movimientosPage.seleccionarTipoCuentaYValidarMensaje(arg0,arg1);
    }

    @And("selecciono la pestana operaciones en proceso")
    public void seleccionoLaPestanaOperacionesEnProceso() throws Exception {
        movimientosPage.irAOperacionesEnProceso();
    }
}
