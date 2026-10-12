package stepsdefinitions.biceInversiones.informacionDocumentos;

import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.biceInversiones.informacionDocumentos.RegistroParticipeFondoPage;

public class RegistroParticipeFondoSteps {

    RegistroParticipeFondoPage registroParticipeFondo = new RegistroParticipeFondoPage();


    @And("selecciono {string} con un solo mes de actividad")
    public void seleccionoCuentaConUnSoloMesDeActividad(String fondo) throws Exception {
        registroParticipeFondo.clickEnFondo(fondo);
    }

    @Then("valido que se despliega informacion de {string} en Cantidad de cuotas a la fecha")
    public void validoQueSeDespliegaInformacionDeEn(String titulos) {
        registroParticipeFondo.validarCantidadCuotasDesplegado();

    }

    @And("visualizo que se carga la tabla con el registro de movimiento del mes correspondiente")
    public void visualizoQueSeCargaLaTablaConElRegistroDeMovimientoDelMesCorrespondiente() throws Exception {
        registroParticipeFondo.validarColumnasTabla();
        registroParticipeFondo.validarExisteResultadoTabla();
    }

    @And("visualizo que se despliega informacion del detalle del folio al seleccionar el registro")
    public void visualizoQueSeDespliegaInformacionDelDetalleDelFolioAlSeleccionarElRegistro() throws Exception {
        registroParticipeFondo.clickBtnToggle();
        registroParticipeFondo.validarExisteDetalleFolio();
    }

    @And("selecciono {string} con distintos meses de actividad")
    public void seleccionoDeCuentaConDistintosMesesDeActividad(String fondo) throws Exception {
        registroParticipeFondo.clickEnFondo(fondo);
    }

    @And("selecciono el {string} mes en dropdown Elige un mes")
    public void seleccionoElMesEnDropdown(String mes) throws Exception {
        registroParticipeFondo.clickBtnEligeMes();
        registroParticipeFondo.presionoPrimerMes();
    }

    @And("Valido que al volver a buscar el {string} mes se despliega movimientos en la tabla")
    public void validoQueAlVolverABuscarElMesSeDespliegaMovimientosEnLaTabla(String mes) throws Exception {
        registroParticipeFondo.clickBtnEligeMes();
        registroParticipeFondo.presionoUltimoMes();
        registroParticipeFondo.validarExisteResultadoTabla();
    }

    @And("valido el subtitulo {string}")
    public void validoElSubtitulo(String txt) {
        registroParticipeFondo.validarTextoTagP(txt);
    }

    @And("valido elementos de la pantalla dropdown {string} dropdown {string} y boton {string}")
    public void validoElementosDeLaPantallaDropdownDropdownYBoton(String arg0, String arg1, String arg2) {
        registroParticipeFondo.validarElementosFormularioBusqueda();
    }

    @And("valido boton {string}")
    public void validoBoton(String arg0) {
        registroParticipeFondo.validarBotonIrAInicio();
    }

    @And("selecciono el mes {string} en dropdown Elige un mes")
    public void seleccionoElMesEnDropdownEligeUnMes(String arg0) throws Exception {
        registroParticipeFondo.clickBtnEligeMes();
        registroParticipeFondo.elegirMesConParametro(arg0);
    }

    @Then("valido que aparecen botones de paginacion al tener mas de {int} movimientos")
    public void validoQueAparecenBotonesDePaginacionAlTenerMasDeMovimientos(int arg0) {
        registroParticipeFondo.validarBotonesNavegacion();
    }

    @And("presiono el boton de paginacion {string}")
    public void presionoElBotonDePaginacion(String arg0) throws Exception {
        registroParticipeFondo.clickBotonNavegacion(arg0);
    }

    @And("valido el detalle del movimiento desplegado")
    public void validoElDetalleDelMovimientoDesplegado() throws Exception {
        registroParticipeFondo.validarExisteDetalleFolio();
    }

    @And("valido que se cierra el detalle del {string} movimiento al abrir el del {string}")
    public void validoQueSeCierraElDetalleDelMovimientoAlAbrirElDel(String arg0, String arg1) throws Exception {
        registroParticipeFondo.validarExisteDetalleFolio();
    }

    @Then("valido que se muestra seccion {string} con su informacion correspondiente")
    public void validoQueSeMuestraSeccionConSuInformacionCorrespondiente(String arg0) {
        registroParticipeFondo.validarCantidadCuotasDesplegado();
    }

    @When("presiono flecha para ordenar fecha de movimiento en forma descendente")
    public void presionoFlechaParaOrdenarFechaDeMovimientoEnFormaDescendente() throws Exception {
        registroParticipeFondo.validarYPresionarBtnFlechaDescendente();
    }

    @Then("valido que los movimientos se ordenan por fecha del mas reciente al mas antiguo")
    public void validoQueLosMovimientosSeOrdenanPorFechaDelMasRecienteAlMasAntiguo() {
        registroParticipeFondo.validarFechasOrdenadasDeMasRecienteAMasAntigua();
    }

    @When("presiono flecha para ordenar fecha de movimiento en forma ascendente")
    public void presionoFlechaParaOrdenarFechaDeMovimientoEnFormaAscendente() throws Exception {
        registroParticipeFondo.validarYPresionarBtnFlechaAscendente();
    }

    @Then("valido que los movimientos se ordenan por fecha del mas antiguo al mas reciente")
    public void validoQueLosMovimientosSeOrdenanPorFechaDelMasAntiguoAlMasReciente() {
        registroParticipeFondo.validarFechasOrdenadasDeMasAntiguaAMasReciente();
    }

    @And("visualizo que se carga la tabla con el registro de movimiento del mes con las columnas obligatorias")
    public void visualizoQueSeCargaLaTablaConElRegistroDeMovimientoDelMesConLasColumnasObligatorias() throws Exception {
        registroParticipeFondo.validarColumnasTabla();
        registroParticipeFondo.validarExisteResultadoTabla();
    }

    @Then("valido que cada movimiento de la tabla tiene un chevron para desplegar su detalle")
    public void validoQueCadaMovimientoDeLaTablaTieneUnChevronParaDesplegarSuDetalle() {
        registroParticipeFondo.validarCantidadFlechasDetalleFolioCoincideConFilasMovimientos();
    }

    @And("valido las series de cuotas desplegadas en la seccion {string}")
    public void validoLasSeriesDeCuotasDesplegadasEnLaSeccion(String arg0) {
        registroParticipeFondo.validarSeriesOpcionalesSinFallo();
    }

    @When("visualizo campo {string} en el resumen del movimiento")
    public void visualizoCampoEnElResumenDelMovimiento(String arg0) {
        registroParticipeFondo.validarHorasVistaMobileYValores();
    }

    @Then("presiono boton {string} del movimiento para validar que hora no se muestra en el detalle del movimiento")
    public void presionoBotonDelMovimientoParaValidarQueHoraNoSeMuestraEnElDetalleDelMovimiento(String arg0) throws Exception {
        registroParticipeFondo.presionarMasInformacionYValidarQueNoEsteLaHora();
    }

    @Then("valido el titulo {string} de registro de participes")
    public void validoElTituloDeRegistroDeParticipes(String txt) {
        registroParticipeFondo.validarTextoTagH5(txt);
    }

    @Then("valido el titulo {string} en acceso denegado")
    public void validoElTituloEnAccesoDenegado(String txt) {
        registroParticipeFondo.validarTextoTagP(txt);
    }

    @Then("valido el titulo {string} sin movimientos")
    public void validoElTituloSinMovimientos(String txt) {
        registroParticipeFondo.validarTextoTagH5(txt);
    }

    @And("presiono el chevron del primer movimiento para desplegar su detalle")
    public void presionoElChevronDelPrimerMovimientoParaDesplegarSuDetalle() {
        registroParticipeFondo.clickPrimerChevronDetalleFolio();
    }

    @Then("presiono el chevron del segundo movimiento para desplegar su detalle")
    public void presionoElChevronDelSegundoMovimientoParaDesplegarSuDetalle() {
        registroParticipeFondo.clickSegundoChevronDetalleFolio();
    }

    @And("presiono boton Buscar en registros participes en fondos")
    public void presionoBotonBuscarEnRegistrosParticipesEnFondos() {
        registroParticipeFondo.clickBtnBuscar();
    }
}
