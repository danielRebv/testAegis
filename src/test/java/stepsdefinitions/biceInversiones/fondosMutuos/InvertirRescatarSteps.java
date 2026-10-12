package stepsdefinitions.biceInversiones.fondosMutuos;

import utils.api.faculties.MsFacultiesInvestment;
import com.fasterxml.jackson.core.JsonProcessingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import pages.biceInversiones.fondosMutuos.InvertirRescatarPage;


public class InvertirRescatarSteps {

    InvertirRescatarPage invertirRescatarPage = new InvertirRescatarPage();
    MsFacultiesInvestment msFacultiesInvestment = new MsFacultiesInvestment();

    @Given("validar apoderado {string} de cliente empresa {string} con facultad {string} en ms faculties investment")
    public void validarApoderadoDeClienteEmpresaConFacultadEnMsFacultiesInvestment(String rutApoderado, String rutEmpresa, String facultad) throws JsonProcessingException {
        msFacultiesInvestment.validarFactultadEsperadaFisban(rutApoderado, rutEmpresa, facultad);
    }

    @And("visualizo pantalla invertir y rescatar fondos mutuos")
    public void visualizoPantallaInvertirYRescatarFondosMutuos() throws Exception {
        invertirRescatarPage.validarPantallaInvertirRescatar();
    }

    @And("selecciono primer fondo mutuo para invertir")
    public void seleccionoPrimerFondoMutuoAInvertir() throws Exception {
        invertirRescatarPage.seleccionarPrimerFondoInvertir();
    }

    @And("selecciono fondo mutuo {string} para {string}")
    public void seleccionoFondoMutuoAInvertir(String fondoMutuo, String btn) throws Exception {
        invertirRescatarPage.seleccionarFondoInvertir(fondoMutuo, btn);
    }

    @And("selecciono tipo cuenta {string} en fondo mutuo a invertir")
    public void seleccionoTipoCuentaTipoCuentaEnFondoMutuoAInvertir(String tipoCuenta) throws Exception {
        invertirRescatarPage.seleccionarTipoCuentaInvertir(tipoCuenta);
    }

    @And("selecciono tipo serie {string} en fondo mutuo a invertir")
    public void seleccionoTipoSerieTipoSerieEnFondoMutuoAInvertir(String tipoSerie) throws Exception {
        invertirRescatarPage.seleccionarTipoSerieInvertir(tipoSerie);
    }

    @And("ingreso monto a invertir {string}")
    public void ingresarMontoAInvertirMontoInvertir(String montoInvertir) throws Exception {
        invertirRescatarPage.ingresarMontoInvertir(montoInvertir);
    }

    @And("selecciono cuenta inversion {string} en fondo mutuo a invertir")
    public void seleccionoCuentaInversionEnFondoMutuoAInvertir(String cuentaInversion) throws Exception {
        invertirRescatarPage.seleccionarCuentaInversion(cuentaInversion);
    }

    @And("presiono boton continuar en fondo mutuo a invertir")
    public void presionoBotonContinuarEnFondoMutuoAInvertir() throws Exception {
        invertirRescatarPage.presionarBtnContinuarInvertir();
    }

    @And("ingreso {string} en autoriza la inversion")
    public void ingresarClaveInternetEnAutorizaLaInversion(String clave) throws Exception {
        invertirRescatarPage.ingresarClaveInternet(clave);
    }

    @And("presiono boton confirmar en fondo mutuo a invertir")
    public void presionoBotonConfirmarEnFondoMutuoAInvertir() throws Exception {
        invertirRescatarPage.presionarBtnConfirmar();
    }

    @Then("valido ingreso de inversion listo")
    public void validoIngresoDeInversionListo() throws Exception {
        invertirRescatarPage.validarInversionLista();
    }

    @And("selecciono fondo mutuo con monto a rescatar")
    public void seleccionoFondoMutuoConMontoARescatar() throws Exception {
        invertirRescatarPage.seleccionarPrimerFondoMutuoRescatar();
    }

    @And("selecciono tipo rescate {string} en rescata tu inversion")
    public void seleccionoTipoRescateTipoRescateEnRescataTuInversion(String tipoRescate) throws Exception {
        invertirRescatarPage.seleccionartipoRescate(tipoRescate);
    }

    @And("ingreso monto {string} en rescata tu inversion")
    public void ingresoMontoEnRescataTuInversion(String montoRescatar) throws Exception {
        invertirRescatarPage.ingresarMontoRescate(montoRescatar);
    }

    @And("ingreso {string} en autoriza el rescate")
    public void ingresarPasswordEnAutorizaElRescate(String clave) throws Exception {
        invertirRescatarPage.ingresarClaveInternetRescate(clave);
    }

    @And("presiono boton continuar en rescata tu inversion")
    public void presionoBotonContinuarEnRescataTuInversion() throws Exception {
        invertirRescatarPage.presionarBtnContinuarRescate();
    }

    @Then("valido ingreso de rescate en proceso")
    public void validoIngresoDeRescateEnProceso() throws Exception {
        invertirRescatarPage.validarIngresoRescarte();
    }

    @Then("visualizo boton invertir deshabilitado")
    public void visualizoBotonInvertirDeshabilitado() throws Exception {
        invertirRescatarPage.validarBtnInvertirDeshabilitado();
    }

    @And("selecciono tab {string} en invertir y rescatar fondos mutuos")
    public void seleccionoTabEnInvertirYRescatarFondosMutuos(String tab) throws Exception {
        invertirRescatarPage.seleccionarTabInvertir(tab);
    }

    @Then("valido mensaje {string} en monto aporte fondo mutuo")
    public void validoMensajeEnMontoAporteFondoMutuo(String msjEsperado) throws Exception {
        invertirRescatarPage.validarMsjErrorMonto(msjEsperado);
    }

    @Then("valido mensaje {string} en monto rescate fondo mutuo")
    public void validoMensajeEnMontoRescateFondoMutuo(String msjEsperado) throws Exception {
        invertirRescatarPage.validarMsjErrorMonto(msjEsperado);
    }

    @And("ingreso monto superior al total disponible")
    public void ingresoMontoSuperiorAlTotalDisponible() throws Exception {
        invertirRescatarPage.ingresarMontoSuperiorAlDisponible();
    }

    @And("selecciono fondo mutuo {string} para rescatar")
    public void seleccionoFondoMutuoARescatar(String fondoMutuo) throws Exception {
        invertirRescatarPage.seleccionarFondoRescatar(fondoMutuo);
    }

    @And("selecciono tipo serie {string} para rescatar")
    public void seleccionoTipoSerieARescatar(String tipoSerie) throws Exception {
        invertirRescatarPage.seleccionarTipoSerieRescatar(tipoSerie);
    }

    @Then("presiono boton abrir en documento {string} en resumen de la inversion")
    public void presionoBotonAbrirEnDocumentoEnResumenDeLaInversion(String documento) throws Exception {
        invertirRescatarPage.validarDocumentoDescarga(documento);
    }

    @And("valido despliegue de mensaje para aceptar reinversion sin MLT")
    public void validoDespliegueDeMensajeParaAceptarReinversionSinMLT() throws Exception {
        invertirRescatarPage.validarMsjReinvertirWebSinBeneficioTributario();
    }

    @And("valido que al cambiar a opcion sin reinversion mensaje se oculta")
    public void validoQueAlCambiarAOpcionSinReinversionMensajeSeOculta() throws Exception {
        invertirRescatarPage.noValidarMsjReinvertirWebSinBeneficioTributario();
    }

    @And("valido que al marcar la casilla permite continuar la operacion")
    public void validoQueAlMarcarLaCasillaPermiteContinuarLaOperacion() throws Exception {
        invertirRescatarPage.validarContinuarRescateConCasillaMarcada();
    }

    @Then("valido que al no marcar la casilla no permite continuar la operacion")
    public void validoQueAlNoMarcarLaCasillaNoPermiteContinuarLaOperacion() throws Exception {
        invertirRescatarPage.validarNoContinuarRescateConCasillaDesmarcada();
    }

    @And("valido mensaje aun no tienes habilitada la seccion de aporte y rescate de fondos mutuos")
    public void validoMensajeAunNoTienesHabilitadaLaSeccionDeAporteYRescateDeFondosMutuos() throws Exception {
        invertirRescatarPage.validarMsjCuentaNoHabilitadaFFMM();
    }

    @Given("valido operador {string} y {string} de apoderado {string} con empresa {string} en ms faculties investment")
    public void validoOperadorYDeApoderadoConEmpresaEnMsFacultiesInvestment(String facultadOperador, String idContrato, String rutApoderado, String rutEmpresa) throws JsonProcessingException {
        msFacultiesInvestment.validarFacultadOperadorIdContrado(facultadOperador, idContrato, rutApoderado, rutEmpresa);
    }

    @Given("valido apoderado {string} con facultad {string} en empresa {string} en ms faculties investment")
    public void validoApoderadoConFacultadEnEmpresaEnMsFacultiesInvestment(String rutApoderado, String facultadApoderado, String rutEmpresa) {
        msFacultiesInvestment.validarFacultadSoloApoderado(rutApoderado, facultadApoderado, rutEmpresa);
    }

    @And("valido que botones {string} esten habilitados en tab {string}")
    public void validoQueBotonesEstenHabilitadosEnTab(String arg0, String arg1) {
        invertirRescatarPage.validarBotonesHabilitados(arg0);
    }

    @Then("valido que tab {string} no se encuentre presente")
    public void validoQueTabNoSeEncuentrePresente(String arg0) {
        invertirRescatarPage.validarBotonNoExiste(arg0);
    }

    @And("presiono el chevron del {string} fondo para desplegar su detalle")
    public void presionoElChevronDelFondoParaDesplegarSuDetalle(String arg0) throws Exception {
        invertirRescatarPage.presionarPrimerChevronDetalleFondo();
    }

    @Then("valido que se despliegue el detalle del fondo mutuo con botones para {string} e {string}")
    public void validoQueSeDespliegueElDetalleDelFondoMutuoConBotonesParaE(String arg0, String arg1) {
        invertirRescatarPage.validarDetalleFondo("Fondos");
    }

    @And("cierro el detalle del fondo mutuo")
    public void cierroElDetalleDelFondoMutuo() throws Exception {
        invertirRescatarPage.presionarBtnCerrarDetalle();
    }

    @And("valido botones {string} habilidos en tab {string}")
    public void validoBotonesHabilidosEnTab(String arg0, String arg1) {
        invertirRescatarPage.validarListaBtnInvertirHabilitados();
    }

    @Then("valido que se despliegue el detalle del fondo mutuo con boton para {string}")
    public void validoQueSeDespliegueElDetalleDelFondoMutuoConBotonPara(String arg0) {
        invertirRescatarPage.validarDetalleFondo("otros fondos");
    }

    @And("presiono filtro {string} selecciono opcion {string} y luego presiono boton Aplicar filtros")
    public void presionoFiltroSeleccionoOpcionYLuegoPresionoBotonAplicarFiltros(String arg0, String arg1) throws Exception {
        invertirRescatarPage.seleccionarYAplicarFiltroRiesgoAlto();
    }

    @Then("visualizo filtros limpios en {string}")
    public void visualizoFiltrosLimpiosEn(String arg0) throws Exception {
        invertirRescatarPage.validarFiltroVacio();
    }

    @Then("presiono {string} y valido texto {string}")
    public void presionoYValidoTexto(String arg0, String arg1) throws Exception {
        invertirRescatarPage.validartxtCopiado();
    }

    @Then("visualizo mensaje {string} al ingresar clave incorrecta")
    public void visualizoMensajeAlIngresarClaveIncorrecta(String arg0) {
        invertirRescatarPage.validarTxtClaveIncorrecta(arg0);
    }

    @And("visualizo boton Continuar deshabilitado")
    public void visualizoBotonContinuarDeshabilitado() {
        invertirRescatarPage.validarBtnContinuarRescateDeshabilitado();
    }

    @Then("visualizo nombre de serie unico en formato texto sin dropdown con opciones")
    public void visualizoNombreDeSerieUnicoEnFormatoTextoSinDropdownConOpciones() {
        invertirRescatarPage.validarSerieDelFondoVisible();
    }

    @And("valido informacion {string} {string} {string} del rescate en paso {string}")
    public void validoInformacionDelRescateEnPaso(String arg0, String arg1, String arg2, String arg3) {
        invertirRescatarPage.validarPasoDosRescate(arg0, arg1, arg2);
    }

    @Then("valido textos y valores en paso {string} luego de presionar boton continuar")
    public void validoTextosYValoresEnPasoLuegoDePresionarBotonContinuar(String arg0) {
        invertirRescatarPage.validarComprobanteRescate(arg0);
    }

    @And("presiono boton {string} en el detalle del fondo mutuo")
    public void presionoBotonEnElDetalleDelFondoMutuo(String arg0) throws Exception {
        invertirRescatarPage.presionarRescatarEnDetalleFondo();
    }

    @And("presiono boton {string} en paso {string}")
    public void presionoBotonEnPaso(String arg0, String arg1) throws Exception {
        invertirRescatarPage.presionarBtnIrAFondosMutuosEnComprobante();
    }

    @And("visualizo boton {string} en detalle del fondo mutuo")
    public void visualizoBotonEnDetalleDelFondoMutuo(String arg0) throws Exception {
        invertirRescatarPage.validoBtnDescargarFicha();
    }

    @And("presiono boton {string} y valido que se abre el PDF y nombre de pestaña coincida con el titulo del fondo mutuo seleccionado")
    public void presionoBotonYValidoQueSeAbreElPDFYNombreDePestañaCoincidaConElTituloDelFondoMutuoSeleccionado(String arg0) throws Exception {
        invertirRescatarPage.validarTituloNuevaPestanaAlDescargarFicha();
    }

    @And("cambio de pestaña para volver al detalle del fondo mutuo")
    public void cambioDePestañaParaVolverAlDetalleDelFondoMutuo() {
        invertirRescatarPage.changeTab();
    }

    @And("presiono el boton {string}")
    public void presionoElBoton(String arg0) throws Exception {
        invertirRescatarPage.presionarRevisarDetalleFondo();
    }

    @And("valido despliegue de detalle fondo mutuo desde boton {string} en {string}")
    public void validoDespliegueDeDetalleFondoMutuoDesdeBotonEn(String arg0, String arg1) {
        invertirRescatarPage.validarDetalleFondoEnRescate();
    }

    @Then("valido mensaje {string}")
    public void validoMensaje(String arg0) {
        invertirRescatarPage.validarMsjSerieNoDisponible(arg0);
    }

    @And("valido mensaje {string} en invertir")
    public void validoMensajeEnInvertir(String arg0) {
        invertirRescatarPage.validarMsjMontoSuperaElDisponible(arg0);
    }

    @And("selecciono {string} en Que quieres hacer con rescate")
    public void seleccionoEnQueQuieresHacerConRescate(String opc) {
        invertirRescatarPage.seleccionarOpcionQueHacerConRescate(opc);
    }

    @And("selecciono opcion {string} en Donde recibir el rescate")
    public void seleccionoOpcionEnDondeRecibirElRescate(String opc) {
        invertirRescatarPage.seleccionarOpcionDondeRecibirRescate(opc);
    }

    @And("selecciono check mandato en Que quieres hacer con rescate")
    public void seleccionoCheckMandatoEnQueQuieresHacerConRescate() {
        invertirRescatarPage.seleccionarCheckMandatoQueHacerConRescate();
    }

    @And("selecciono fondo {string} en Donde recibir el rescate")
    public void seleccionoFondoEnDondeRecibirElRescate(String fondo) {
        invertirRescatarPage.seleccionarFondoDondeRecibirRescate(fondo);
    }

    @And("selecciono serie {string} en Donde recibir el rescate")
    public void seleccionoSerieEnDondeRecibirElRescate(String serie) {
        invertirRescatarPage.seleccionarSerieDondeRecibirRescate(serie);
    }

    @And("selecciono primer fondo en Donde recibir el rescate")
    public void seleccionoPrimerFondoEnDondeRecibirElRescate() {
        invertirRescatarPage.seleccionarPrimerFondoDondeRecibirRescate();
    }
}
