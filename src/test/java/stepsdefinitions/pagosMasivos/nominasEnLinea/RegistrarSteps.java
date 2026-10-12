package stepsdefinitions.pagosMasivos.nominasEnLinea;

import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import pages.pagosMasivos.nominasEnLinea.RegistrarPage;

public class RegistrarSteps {

    RegistrarPage registrarPage = new RegistrarPage();

    @And("valido pantalla principal de registro nominas en linea")
    public void validoPantallaPrincipalDeRegistroNominasEnLinea() {
        registrarPage.validarPantallaRegistrarNominas();
    }

    @And("selecciono primera cuenta origen en datos de origen")
    public void seleccionoPrimeraCuentaOrigenEnDatosDeOrigen() {
        registrarPage.seleccionarPrimeraCtaOrigen();
    }

    @And("ingreso cuenta origen {string} en datos de origen")
    public void ingresoCuentaOrigenEnDatosDeOrigen(String ctaOrigen) {
        registrarPage.seleccionarCtaOrigen(ctaOrigen);
    }

    @And("ingreso mail {string} en datos de origen")
    public void ingresoMailEnDatosDeOrigen(String email) {
        registrarPage.ingresarEmail(email);
    }

    @And("ingreso tipo nomina {string} en datos de la nomina")
    public void ingresoTipoNominaEnDatosDeLaNomina(String tipoNomina) {
        registrarPage.seleccionarTipoNomina(tipoNomina);
    }

    @And("ingreso formato archivo {string} en datos de la nomina")
    public void ingresoFormatoArchivoEnDatosDeLaNomina(String formatoArchivo) {
        registrarPage.seleccionarFormatoArchivo(formatoArchivo);
    }

    @And("ingreso nombre de nomina {string} en datos de la nomina")
    public void ingresoNombreDeNominaEnDatosDeLaNomina(String nombreNomina) {
        registrarPage.ingresarNombreNomina(nombreNomina);
    }

    @And("cargo archivo de nomina {string} en paso cargar archivo")
    public void cargoArchivoDeNominaEnPasoCargarArchivo(String archivo) {
        registrarPage.cargarArchivoNomina(archivo);
    }

    @And("presiono boton continuar en paso cargar archivo")
    public void presionoBotonContinuarEnPasoCargarArchivo() {
        registrarPage.presionoBtnContinuarCargarArchivo();
    }

    @And("valido contenido de las columnas en paso revisar nomina")
    public void validoContenidoDeLasColumnasEnPasoRevisarNomina() {
        registrarPage.validarTablaVisible();
    }

    @And("presiono firmar en otro momento en paso revisar nomina")
    public void presionoFirmarEnOtroMomentoEnPasoRevisarNomina() {
        registrarPage.presionarBtnFirmarEnOtroMomento();
    }

    @Then("valido registro de nomina completado")
    public void validoRegistroDeNominaCompletado() {
        registrarPage.validarRegistroNominaCompletado();
    }

    @Then("presiono boton {string} y valido que me pantalla")
    public void presionoBotonYValidoQueMePantalla(String btnRedirigir) {
        registrarPage.presionarBtnRedirigirYValidarPantalla(btnRedirigir);
    }

    @And("presiono boton continuar en paso revisar nomina")
    public void presionoBotonContinuarEnPasoRevisarNomina() {
        registrarPage.presionoBtnContinuarRevisarNomina();
    }

    @And("valido que no se muetre boton firmar")
    public void validoQueNoSeMuetreBotonFirmar() {
        registrarPage.noVisualizarBtnFirmar();
    }

    @Then("valido boton continuar se encuentra deshabilitado")
    public void validoBotonContinuarSeEncuentraDeshabilitado() {
        registrarPage.validarBtnContinuarDeshabilitado();
    }

    @And("valido que al cargar archivo de nomina {string} boton continuar se habilita")
    public void validoQueAlCargarArchivoDeNominaBotonContinuarSeHabilita(String archivo) {
        registrarPage.cargarArchivoNomina(archivo);
        registrarPage.validarBtnContinuarHabilitado();
    }

    @And("presiono en mostrar detalle")
    public void presionoEnMostrarDetalle() {
        registrarPage.clickBtnMostrarDetalle();
    }

    @Then("valido que se despliega informacion en detalle de saldo")
    public void validoQueSeDespliegaInformacionEnDetalleDeSaldo() {
        registrarPage.validarDetalleSaldo();
    }

    @And("ingreso email ordenante no valido {string}")
    public void ingresarEmailOrdenanteNoValido(String email) {
        registrarPage.ingresarEmail(email);
    }

    @And("visualizo mensaje de advertencia de {string}")
    public void visualizoMensajeDeAdvertenciaDeMailOrdenante(String input) {
        registrarPage.validarMsgAdvertenciaInput(input);
    }

    @And("valido que al ingresar email valido {string} desaparece mensaje advertencia")
    public void validoQueAlIngresarEmailValidoDesapareceMensajeAdvertencia(String email) {
        registrarPage.ingresarEmail(email);
        registrarPage.validarMsgAdvertenciaEmailNoVisible();
    }

    @And("visualizo los valores esperados en el desplegable {string}")
    public void visualizoLosValoresEsperadosEnElDesplegable(String dropdown) {
        registrarPage.validarListaTipoNomina(dropdown);
    }

    @Then("valido que al no seleccionar alternativa se despliega mensaje de advertencia en {string}")
    public void validoQueAlNoSeleccionarAlternativaSeDespliegaMensajeDeAdvertencia(String nombreCampo) {
        registrarPage.validarMsgAdvertenciaDropdownNomina(nombreCampo);
    }

    @And("ingreso limite {string} de caracteres validos permitidos en Nombre de la nomina")
    public void ingresoLimiteDeCaracteresValidosPermitidosEnNombreDeLaNomina(String cantidad) {
        registrarPage.ingresarMaxPermitidoNombreNomina(cantidad);
    }

    @And("visualizo indicador de caracteres corresponda a cantidad ingresada en Nombre de la nomina")
    public void visualizoIndicadorDeCaracteresCorrespondaACantidadIngresadaEnNombreDeLaNomina() {
        registrarPage.validarContadorNombreNomina();
    }

    @Then("visualizo mensaje de alerta por nomina de {string}")
    public void visualizoMensajeDeAlertaPorNominaDe(String tipoNomina) {
        registrarPage.validarMsjAlertCargaArchivo(tipoNomina);
    }

    @And("descargo plantilla {string}")
    public void descargoPlantilla(String nombrePlantilla) {
        registrarPage.descargarPlantilla(nombrePlantilla);
    }

    @Then("valido se descarga archivo zip con nombre {string}")
    public void validoSeDescargaArchivoZipConNombre(String nombreArchivo) {
        registrarPage.validarDescargaZip(nombreArchivo);
    }

    @And("busco por {string} en buscador de revisar nomina")
    public void buscoPorEnBuscadorDeRevisarNomina(String txt) {
        registrarPage.buscarEnRevisarNomina(txt);
    }

    @Then("valido mensaje de alerta en buscador")
    public void validoMensajeDeAlertaEnBuscador() {
        registrarPage.validarMsjAlertInputBuscar();
    }

    @Then("valido mensaje no encontramos resultados en tabla")
    public void validoMensajeNoEncontramosResultadosEnTabla() {
        registrarPage.validarMsjSinResultadosBusqueda();
    }

    @And("valido que al limpiar busqueda se vuelven a mostrar los registros de nomina")
    public void validoQueAlLimpiarBusquedaSeVuelvenAMostrarLosRegistrosDeNomina() {
        registrarPage.limpiarInputBusqueda();
        registrarPage.validarResultadosEnTabla();
    }

    @Then("valido resultado de busqueda por {string} de categoria {string}")
    public void validoResultadoDeBusquedaPorDe(String valor, String categoria) {
        registrarPage.validarResultadoBusqueda(valor, categoria);
        registrarPage.limpiarInputBusqueda();
    }

    @And("valido el orden de los montos {string} en la tabla revisar nomina")
    public void validoElOrdenDeLosMontosEnLaTablaRevisarNomina(String orden) {
        registrarPage.validarOrdenMonto(orden);
    }

    @And("selecciono el boton de orden de montos en la tabla revisar nomina")
    public void seleccionoElBotonDeOrdenDeMontosEnLaTablaRevisarNomina() {
        registrarPage.presionarBtnOrdenMonto();
    }

    @Then("valido que se despliegue el total de registros y montos")
    public void validoQueSeDespliegueElTotalDeRegistrosYMontos() {
        registrarPage.validarTotalizador();
    }

    @And("presiono boton volver al paso anterior")
    public void presionoBotonVolverAlPasoAnterior() {
        registrarPage.clickBtnVolverPaso();
    }

    @Then("valido que puedo navegar a la pagina {string}")
    public void validoQuePuedoNavegarALaPagina(String paginacion) {
        registrarPage.validarPaginacion(paginacion);
    }

    @And("presiono firmar en paso revisar nomina")
    public void presionoFirmarEnPasoRevisarNomina() {
        registrarPage.presionoBtnFirmar();
    }

    @Then("valido comprobante de firma existosa")
    public void validoComprobanteDeFirmaExistosa() {
        registrarPage.validarComprobanteFirmado();
    }

    @And("valido que los valores de los registros coincidan con el archivo {string}")
    public void validoQueLosValoresDeLosRegistrosCoincidanConElArchivo(String archivo) {
        registrarPage.validarColumasNominaCsv(archivo);
    }

    @And("valido que los valores del primer registro visualizado coincidan con el archivo {string}")
    public void validoQueLosValoresDelPrimerRegistroVisualizadoCoincidanConElArchivo(String archivo) {
        registrarPage.validarValoresDetallePrimeraNominaCsv(archivo);
    }

    @And("valido banner de registro con error")
    public void validoBannerDeRegistroConError() {
        registrarPage.validarBannerAdvertenciaRegistroErrorEnNomina();
    }

    @And("valido detalle de motivo de error {string}")
    public void validoDetalleDeMotivoDeError(String error) {
        registrarPage.validarDvMotivoDeError(error);
    }

    @Then("valido que en comprobante no se muestre el boton firmar")
    public void validoQueEnComprobanteNoSeMuestreElBotonFirmar() {
        registrarPage.validarNoExisteBtnFirmarComprobante();
    }

    @And("registro y {string} nomina con datos {string} {string} {string} {string} {string}")
    public void registroNominaCon(String firma, String cuenta, String tipoNomina, String formatoArchivo, String nombreNomina, String archivo) {
        registrarPage.registrarYFirmarNomina(cuenta, tipoNomina, formatoArchivo, nombreNomina, archivo, firma);
    }


}
