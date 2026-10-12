package stepsdefinitions.pagosMasivos.nominasEnLinea;

import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import pages.pagosMasivos.nominasEnLinea.ConsultarPage;

public class ConsultarSteps {

    ConsultarPage consultarPage = new ConsultarPage();

    @Then("visualizo las pestanias {string} en nominas en linea")
    public void visualizoLasPestaniasEnNominasEnLinea(String pestanas) {
        consultarPage.validarPestanias(pestanas);
    }

    @And("selecciono el detalle de la primera nomina en linea")
    public void seleccionoElDetalleDeLaPrimeraNominaEnLinea() {
        consultarPage.seleccionoMasDetalleNomina();
    }

    @Then("visualizo el detalle de la nomina en linea")
    public void visualizoElDetalleDeLaNominaEnLinea() {
        consultarPage.visualizoDetalleNomina();
    }

    @And("selecciono primer boton anular de una nomina en linea")
    public void seleccionoPrimerBotonAnularDeUnaNominaEnLinea() {
       consultarPage.presionarPrimerBtnAnularEnLista();
    }

    @Then("visualizo el boton registrar nomina en linea en nominas en linea")
    public void visualizoElBotonRegistrarNominaEnLineaEnNominasEnLinea() {
        consultarPage.validarBtnRegistrarNomina();
    }


    @And("presiono boton detalle de registros de una nomina")
    public void presionoBotonDetalleDeRegistrosDeUnaNomina() {
        consultarPage.presionarBtnDetalleRegistros();
    }

    @And("visualizo accion anular en nominas estado por firmar")
    public void visualizoAccionAnularEnNominasEstadoPorFirmar() {
        consultarPage.visualizarBtnesAnularNominasParaFirmar();
    }

    @Then("visualizo los registros de una nomina")
    public void visualizoLosRegistrosDeUnaNomina() {
        consultarPage.visualizoRegistrosDeNomina();
    }

    @And("selecciono pestania {string} del modulo nominas en linea")
    public void seleccionoPestaniaDelModuloNominasEnLinea(String pestania) {
        consultarPage.seleccionoPestania(pestania);
    }

    @And("selecciono la primera nomina para firmar")
    public void seleccionoLaPrimeraNominaParaFirmar() {
        consultarPage.seleccionoPrimerRegistroFirmas();
    }

    @And("valido pantalla principal de consultar nominas en linea")
    public void validoPantallaPrincipalDeConsultarNominasEnLinea() {
        consultarPage.validarPantallaConsultarNominas();
    }

    @And("valido pantalla principal de consultar nominas en linea para apoderado")
    public void validoPantallaPrincipalDeConsultarNominasEnLineaParaApoderado() {
        consultarPage.validarPantallaConsultarNominasApoderado();
    }

    @And("valido pantalla principal de consultar nominas en linea para delegado")
    public void validoPantallaPrincipalDeConsultarNominasEnLineaParaDelegado() {
        consultarPage.validarPantallaConsultarNominasDelegado();
    }

    @And("selecciono accion revisar registros en primera nomina estado rechazada")
    public void seleccionoAccionRevisarRegistrosEnPrimeraNominaEstadoRechazada() {
        consultarPage.seleccionarPrimerRevisarRegistroEstadoRechazado();
    }

    @And("selecciono {string} de una nomina en estado {string}")
    public void seleccionoDeUnaNominaEnEstado(String boton, String estado) {
        consultarPage.seleccionarDetalleRegistroEstado(estado, boton);
    }

    @And("despliego el detalle del primer registro {string}")
    public void despliegoElDetalleDelPrimerRegistro(String estado) {
        consultarPage.seleccionarDetallePrimerRegistroNomina(estado);
    }

    @And("despliego el detalle del primer registro rechazado")
    public void despliegoElDetalleDelPrimerRegistroRechazado() {
        consultarPage.seleccionarDetallePrimerRegistroNominaRechazado();
    }

    @Then("se visualiza el detalle del rechazo")
    public void seVisualizaElDetalleDelRechazo() {
        consultarPage.validarDetalleNoVacio();
    }

    @And("ingreso el valor {string} en el campo de busqueda")
    public void ingresoElValorEnElCampoDeBusqueda(String valor) {
        consultarPage.ingresarBusqueda(valor);
    }

    @Then("visualizo resultados que coincidan con la busqueda realizada {string}")
    public void visualizoResultadosQueCoincidanConLaBusquedaRealizada(String busqueda) {
        consultarPage.validarResultadoBusqueda(busqueda);
    }

    @Then("visualizo mensaje {string} para la consulta realizada {string}")
    public void visualizoMensajeParaLaConsultaRealizada(String mensaje, String valor) {
        consultarPage.validarBusquedaSinResultados(mensaje, valor);
    }

    @Then("visualizo que el registro corresponda al numero de cuenta {string}")
    public void visualizoQueElRegistroCorrespondaAlNumeroDeCuenta(String cuenta) {
        consultarPage.validarNroDeCuenta(cuenta);
    }

    @And("selecciono el filtro {string} en consultar nominas en linea")
    public void seleccionoElFiltroEnConsultarNominasEnLinea(String filtro) {
        consultarPage.seleccionarFiltro(filtro);
    }

    @And("selecciono el check {string} del tipo de filtro seleccionado")
    public void seleccionoElCheckDelTipoDeFiltroSeleccionado(String opcion) {
        consultarPage.seleccionarOpcionFiltro(opcion);
    }

    @And("presiono boton aplicar filtros en consultar nominas en linea")
    public void presionoBotonAplicarFiltrosEnConsultarNominasEnLinea() {
        consultarPage.presionarBtnAplicarFiltros();
    }

    @Then("valido que los resultados correspondan al estado {string}")
    public void validoQueLosResultadosCorrespondanAlEstado(String estado) {
        consultarPage.validarResultadoFiltroEstado(estado);
    }

    @And("valido que los resultados correspondan al tipo {string}")
    public void validoQueLosResultadosCorrespondanAlTipo(String tipo) {
        consultarPage.validarResultadoFiltroTipo(tipo);
    }

    @And("visualizo la pestania {string} en nominas en linea")
    public void visualizoLaPestaniaEnNominasEnLinea(String pestana) {
        consultarPage.validarPestanaPantalla(pestana);
    }

    @Then("visualizo sin nominas para consultar")
    public void visualizoSinNominasParaConsultar() {
        consultarPage.visualizoPantallaConsultarSinNominas();
    }

    @Then("valido mensaje informativo {string} de la nomina en estado enviada con rechazos")
    public void validoMensajeInformativoDeLaNominaEnEstadoEnviadaConRechazos(String msjInformativo) {
        consultarPage.validoTooltipEstadoEnviadaConRechazos(msjInformativo);
    }

    @Then("visualizo callout horario de funcionamiento")
    public void visualizoCalloutHorarioDeFuncionamiento() {
        consultarPage.visualizoCalloutHorarioFuncionamiento();
    }

    @And("abro las opciones de descarga de la primera nomina disponible")
    public void abroLasOpcionesDeDescargaDeLaPrimeraNominaDisponible() {
        consultarPage.abrirMenuAccionesPrimeraNomina();
    }

    @And("selecciono la opcion {string} en las opciones de descarga")
    public void seleccionoLaOpcionEnLasOpcionesDeDescarga(String opcion) {
        consultarPage.seleccionarOpcionMenuNomina(opcion);
    }

    @Then("valido que se descargue el archivo de registros")
    public void validoQueSeDescargueElArchivoDeRegistros() {
        consultarPage.validoDescargaArchivo();
    }

    @Then("valido los resultados desde el primer dia del mes")
    public void validoLosResultadosDesdeElPrimerDiaDelMes() {
        consultarPage.validoResultadosDesdePrimerDiaMes();
    }

    @And("valido firmma en timeline")
    public void validoFirmmaEnTimeline() {
        consultarPage.validarFirmaEnTimeline();
    }

    @And("visualizo el modal para anular nomina en linea")
    public void visualizoElModalParaAnularNominaEnLinea() {
        consultarPage.validoDespliegueModalAnulacion();
    }

    @And("selecciono el boton {string} del modal anular nomina en linea")
    public void seleccionoElBotonDelModalAnularNominaEnLinea(String boton) {
        consultarPage.seleccionarBotonModal(boton);
    }

    @Then("valido distribucion de filtros en una sola lina en {string}")
    public void validoDistribucionDeFiltrosEnUnaSolaLinaEn(String filtro) {
        consultarPage.validarOrdenFilaFiltro(filtro);
    }

    @Then("valido que el filtro muestre los botones limpiar filtro y aplicar filtro")
    public void validoQueElFiltroMuestreLosBotonesLimpiarFiltroYAplicarFiltro() {
        consultarPage.validarBtnsFiltroDesplegado();
    }

    @Then("valido espaciado en mensaje de resultado de no encontro nominas")
    public void validoEspaciadoEnMensajeDeResultadoDeNoEncontroNominas() {
        consultarPage.validarEspaciadoContenedorMsg();
    }

    @And("exporto registro con {string}")
    public void exportoRegistroCon(String estado) {
        consultarPage.exportarPorEstado(estado);
    }

    @Then("valido descarga de csv contenga los valores de registros con estado {string}")
    public void validoDescargaDeCsvContengaLosValoresDeRegistrosConEstado(String estado) {
        consultarPage.obtenerRutMontoEnDetalleRegistroPorEstado(estado);
        consultarPage.validarCsvContengaTxt();
    }

    @Then("valido que el archivo csv se encuentra vacio")
    public void validoQueElArchivoCsvSeEncuentraVacio() {
        consultarPage.validarCsvVacio();
    }

    @And("cambio visualizacion por pagina a {string} registros")
    public void cambioLaVisualizacionPorPaginaARegistros(String cantidad) {
        consultarPage.cambiarVisualizacionRegistros(cantidad);
    }

    @Then("valido la visualizacion de registros cambie a {string} registros")
    public void validoLaVisualizacionDeRegistrosCambieARegistros(String cantidad) {
        consultarPage.validarCantidadRegistros(cantidad);
    }

    @And("selecciono siguiente en el paginador detalle de registros")
    public void seleccionoSiguienteEnElPaginadorDetalleDeRegistros() {
        consultarPage.seleccionarSiguientePaginador();
    }

    @And("selecciono la ultima pagina en detalle de registros")
    public void seleccionoLaUltimaPaginaEnDetalleDeRegistros() {
        consultarPage.seleccionarUltimaPagina();
    }

    @And("selecciono siguiente en el paginador nominas en linea")
    public void seleccionoSiguienteEnElPaginadorNominasEnLinea() {
        consultarPage.seleccionarSiguientePaginador();
    }

    @And("selecciono anterior en el paginador nominas en linea")
    public void seleccionoAnteriorEnElPaginadorNominasEnLinea() {
        consultarPage.seleccionarAnteriorPaginador();
    }

    @And("selecciono la primera pagina en nominas en linea")
    public void seleccionoLaPrimeraPaginaEnNominasENLinea() {
        consultarPage.seleccionarPrimeraPagina();
    }

    @And("selecciono la ultima pagina en nominas en linea")
    public void seleccionoLaUltimaPaginaEnNominasEnLinea() {
        consultarPage.seleccionarUltimaPagina();
    }

    @And("selecciono el orden de fecha en forma ascendente")
    public void seleccionoElOrdenDeFechaEnFormaAscendente() {
        consultarPage.seleccionarOrdenFechaAscendente();
    }

    @And("selecciono el orden de fecha en forma descendente")
    public void seleccionoElOrdenDeFechaEnFormaDescendente() {
        consultarPage.seleccionarOrdenFechaDescendente();
    }

    @Then("valido que los registros esten ordenados por fecha desde la mas reciente")
    public void validoQueLosRegistrosEstenOrdenadosPorFechaDesdeLaMasReciente() {
        consultarPage.validarFechasOrdenadasDescendente();
    }

    @Then("valido que los registros esten ordenados por fecha desde la mas antigua")
    public void validoQueLosRegistrosEstenOrdenadosPorFechaDesdeLaMasAntigua() {
        consultarPage.validarFechasOrdenadasAscendente();
    }

    @And("selecciono el rango de fechas desde {string} hasta {string} en el calendario")
    public void seleccionoElRangoDeFechasDesdeHastaEnElCalendario(String fechaDesde, String fechaHasta) {
        consultarPage.seleccionarFechasEnCalendario(fechaDesde, fechaHasta);
    }

    @And("selecciono el rango de fechas desde el primer dia del mes hasta hoy en el calendario")
    public void seleccionoElRangoDeFechasDesdeElPrimerDiaDelMesHastaHoyEnElCalendario() {
        consultarPage.seleccionarFechasMesActualEnCalendario();
    }

    @Then("valido que los resultados se encuentren dentro del rango de fechas desde {string} hasta {string}")
    public void validoQueLosResultadosSeEncuentrenDentroDelRangoDeFechasDesdeHasta(String fechaDesde, String fechaHasta) {
        consultarPage.validarResultadosEnRangoFechas(fechaDesde, fechaHasta);
    }

    @Then("visualizo sin nominas {string} en nominas en linea")
    public void visualizoSinNominasParaConsultarEnNominasEnLinea(String tipoNomina) throws Exception {
        consultarPage.visualizoPantallaSinNominas(tipoNomina);
    }

    @And("selecciono la pagina {string} en el paginador nominas en linea")
    public void seleccionoLaPaginaEnElPaginadorNominasEnLinea(String numeroPagina) {
        consultarPage.seleccionarNumeroPagina(numeroPagina);
    }

    @Then("valido el estado anulada de la nomina en linea")
    public void validoElEstadoAnuladaDeLaNominaEnLinea() {
       consultarPage.validarNominaAnulada();
    }
}
