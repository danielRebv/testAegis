package stepsdefinitions.cuentas.enMoneda;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.cuentas.enMoneda.CartolaProvisoriaPage;

public class CartolaProvisoriaSteps {

    CartolaProvisoriaPage cartolaProvisoriaPage = new CartolaProvisoriaPage();

    @Then("visualizo el tooltip de la descripcion de los movimientos")
    public void visualizoTooltipMovimientos()  {
        cartolaProvisoriaPage.validoDespliegueTooltipsMovimientos();
    }

    @When("selecciono {string} del selector de cuentas")
    public void seleccionoDelSelectorDeCuentas(String cuenta)  {
        cartolaProvisoriaPage.seleccionarCuenta(cuenta);
    }

    @Then("coinciden los saldos al volver a la pagina dos")
    public void coincidenLosSaldosAlVolverALaPaginaDos() {
        cartolaProvisoriaPage.validarRegistrosPaginaDos();
    }

    @Then("valido que el archivo en formato {string} se descarga correctamente con nombre {string}")
    public void validoQueElArchivoEnFormatoSeDescargaCorrectamenteConNombre(String formato, String nombre)  {
        cartolaProvisoriaPage.comprobarDescargaArchivo(formato, nombre);
    }

    @And("visualizo la pagina de Cartola provisoria con su tabla")
    public void visualizoLaPaginaDeCartolaProvisoriaConSuTabla() {
        cartolaProvisoriaPage.validoContenidoPantallaCartolaProvisoria();
    }

    @Then("valido despliegue tooltips de los saldos")
    public void validoDespliegueTooltipsCartolaOtrosPeriodos() {
        cartolaProvisoriaPage.validoDespliegueTooltipsSaldos();
    }

    @And("selecciono boton agendar una hora")
    public void seleccionoBotonAgendarUnaHora() {
        cartolaProvisoriaPage.seleccionoBotonAgendarHora();
    }

    @Then("valido redireccionamiento a pantalla de agendamiento")
    public void validoRedireccionamientoAPantallaDeAgendamiento() {
        cartolaProvisoriaPage.validarRedireccionAgendamient();
    }

    @And("selecciono dropdown opcion periodo")
    public void seleccionoDropdownOpcionPeriodo()  {
        cartolaProvisoriaPage.seleccionoDropdownPeriodo();
    }

    @And("selecciono el periodo {string}")
    public void seleccionoElPeriodo(String periodo)  {
        cartolaProvisoriaPage.seleccionoPeriodo(periodo);
    }

    @And("cambio la visualizacion por pagina a {string} registros")
    public void cambioLaVisualizacionPorPaginaARegistros(String cantidad)  {
        cartolaProvisoriaPage.cambiarVisualizacionRegistros(cantidad);
    }

    @Then("valido que la visualizacion de registros cambie a {string} registros")
    public void validoQueLaVisualizacionDeRegistrosCambieARegistros(String cantidad) {
        cartolaProvisoriaPage.validarCantidadRegistros(cantidad);
    }

    @And("selecciono boton buscar")
    public void seleccionoBotonBuscar()  {
        cartolaProvisoriaPage.seleccionoBotonBuscar();
    }

    @And("selecciono el boton Opciones de descarga")
    public void seleccionoElBotonOpcionesDeDescarga()  {
        cartolaProvisoriaPage.seleccionoOpionesDeDescarga();
    }

    @And("selecciono la opcion de descarga {string}")
    public void seleccionoLaOpcionDeDescarga(String opcion)  {
        cartolaProvisoriaPage.seleccionoOpcionDeDescarga(opcion);
    }

    @Then("se previsualiza pantalla de impresion de documento")
    public void sePrevisualizaPantallaDeImpresionDeDocumento()  {
        cartolaProvisoriaPage.visualizoImpresionDocumento();
    }

    @When("despliego el selector de cuentas")
    public void despliegoElSelectorDeCuentas()  {
        cartolaProvisoriaPage.seleccionoSelectorDeCuentas();
    }

    @Then("se muestran todas las cuentas disponibles")
    public void seMuestranTodasLasCuentasDisponibles()  {
        cartolaProvisoriaPage.validoVisualizacionDeCuentas();
    }

    @And("visualizo los primeros registros de la pagina {int} de resultados")
    public void visualizoLosPrimerosRegistrosDeLaPaginaDeResultados(int nroPagina)  {
        cartolaProvisoriaPage.comprobarPaginaActual(nroPagina);
        cartolaProvisoriaPage.registroPrimerosRegistros();
    }

    @And("selecciono la opcion {string} del paginador y navego a pagina {int}")
    public void seleccionoLaOpcionDelPaginador(String opcion, int nroPagina){
        cartolaProvisoriaPage.cambiarPaginaCartolas(opcion);
        cartolaProvisoriaPage.comprobarPaginaActual(nroPagina);
    }

    @Then("valido que ambas listas coincidan")
    public void validoQueAmbasListasCoincidan() {
        cartolaProvisoriaPage.validarRegistrosIniciales();
    }

    @Then("valido que los saldos en archivo {string} descargado en formato {string} coincidan con el resumen de la cuenta {string}")
    public void validoQueLosSaldosEnArchivoDescargadoCoincidanConElResumen(String cartola, String formato, String cuenta)  {
        cartolaProvisoriaPage.validoSaldosExcel(cartola, formato, cuenta);
    }

    @And("visualizo pantalla de periodo actual sin movimientos")
    public void visualizoPantallaDePeriodoActualSinMovimientos() {
        cartolaProvisoriaPage.visualizoPantallaCartolaProvisoriaSinMovimientos();
    }

    @Then("visualizo pop up de descarga exitosa con texto {string}")
    public void visualizoPopUpDeDescargaExitosaConTexto(String txt) {
        cartolaProvisoriaPage.visualizoPopUpDescarga(txt);
    }

    @And("visualizo la pagina de Cartola histórica con su tabla")
    public void visualizoLaPaginaDeCartolaHistóricaConSuTabla() {
        cartolaProvisoriaPage.validoContenidoPantallaCartolaHistorica();
    }

    @And("obtengo registros de la pagina actual")
    public void obtengoRegistrosDeLaPaginaActual() {
        cartolaProvisoriaPage.registroPaginaActualRegistros();
    }
}
