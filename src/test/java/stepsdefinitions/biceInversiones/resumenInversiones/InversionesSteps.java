package stepsdefinitions.biceInversiones.resumenInversiones;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import pages.biceInversiones.resumenInversiones.InversionesPage;

public class InversionesSteps {

    InversionesPage inversionesPage = new InversionesPage();

    @Then("valido pantalla inversiones de resumen de inversiones")
    public void validoPantallaInversionesDeResumenDeInversiones() throws Exception {
        inversionesPage.validaPantallaInversionesExpress();
    }

    @Then("valido que se despliegue el grafico correcto para {string}")
    public void validoQueSeDespliegueElGraficoCorrectoPara(String tab) throws Exception {
        inversionesPage.seleccionarTabGraficos(tab);
        inversionesPage.validarTabGraficos(tab);
    }

    @And("presiono boton de enlace de {string}")
    public void presionoBotonDeEnlaceDe(String seccion) throws Exception {
        inversionesPage.presionarBtnEnlace(seccion);
    }

    @Then("valido que me redirige a la url {string}")
    public void validoQueMeRedirigeALaPaginaAdecuadaDe(String url) throws Exception {
        inversionesPage.validarUrl(url);
    }
    @And("valido el mensaje emergente {string} que indica que no tengo el CGF firmado")
    public void validoElMensajeEmergenteQueIndicaQueNoTengoElCgfFirmado(String mensaje) throws Exception {
        inversionesPage.validarMensajeClienteSinContrato(mensaje);
    }

    @Then("valido el mensaje general {string} de cliente sin inversiones ni contratos")
    public void validoElMensajeGeneralDeClienteSinInversionesNiContratos(String mensaje) throws Exception {
        inversionesPage.validarMensajeClienteSinContratosEInversiones(mensaje);
    }

    @Then("valido que cliente {string} posee la facultad {string} contrato {string} y {string} visualizar pantalla {string}")
    public void validoQueClientePoseeLaFacultadContratoYVisualizarPantalla(String arg0, String arg1, String arg2, String arg3, String arg4) throws Exception {
        inversionesPage.validoTitulosResumenInversion(arg3);
    }

    @And("validamos Perfil de inversionista")
    public void validamos_perfil_de_inversionista() throws Exception {
        inversionesPage.validarPerfilInversionista();
    }
    @And("validar label perfil inversionista")
    public void validarLabelPerfilInversionista() throws Exception {
        inversionesPage.validarCargaPerfilInversionista();
    }

    @And("Validar interaccion tooplip activos")
    public void validarInteraccionTooltipActivos() throws Exception {
        inversionesPage.validarTooltipActivos();
    }

    @And("validar interacción tooplip rentabilidad")
    public void validarInteraccionTooltipRentabilidad() throws Exception {
        inversionesPage.validarTooltipRentabilidad();
    }

    @And("validamos tabla de Resumen")
    public void validamos_tabla_de_resumen() throws Exception {
        inversionesPage.validarTablaResumenCompleta();
    }

    @Then("se verifica en la consola que el evento 'page_view' se haya disparado")
    public void verificarEventoPageView() throws Exception {
        inversionesPage.validarEventoPageView();
    }

    @And("validamos presencia de la card evolucion {string}")
    public void validamosPresenciaDeLaCardEvolucion(String nombreCard) {
        inversionesPage.validarVisibilidadEvolucion();
    }

    @And("validamos presencia de la card distribucion {string}")
    public void validarPresenciaDeLaCardDistribucion(String nombreCard) {
        inversionesPage.validarVisibilidadDistribucion();
    }

    @Then("validamos que la tabla muestre la moneda {string}")
    public void validamosQueLaTablaMuestreLaMoneda(String moneda) throws Exception {
        inversionesPage.validarMonedaEnTabla(moneda);
    }

    @Then("validamos cliente con contrato y sin inversion {string}")
    public void ClienteConContratoSinInversion(String contratoSinInversion) throws Exception {
        inversionesPage.visibilidadCard(contratoSinInversion);
    }

    @And("validamos que el usuario se encuentra en el modulo de inversiones")
    public void moduloInversiones() throws Exception {
        inversionesPage.validarBreadcrum();
    }

    @And("validamos la card de Mercados en linea")
    public void validarMercadoEnLinea() throws Exception {
        inversionesPage.validoMercadoEnLinea();
    }

    @And("validamos la card de informate para invertir")
    public void validamosLaCardDeInformateParaInvertir() throws Exception{
        inversionesPage.validoSeccionInformateInvertir();
    }

    @And("Validamos la card de Servicio al cliente BICE")
    public void validamosLaCardDeServicioAlClienteBICE() {
        inversionesPage.validoBannerClienteBice();
    }

    @And("seleccionamos url revisar indicadores {string}")
    public void seleccionamosUrlRevisarIndicadores(String texto) throws Exception {
        inversionesPage.presionoRevisarIndicadores();
    }

    @And("seleccionamos url revisar {string}")
    public void seValidaElHomeDeMasInformacion(String texto) throws Exception {
        inversionesPage.presionoMercadoEnLinea();
    }

    @Then("validamos ver mas y menos en aclaraciones sobre la informacion")
    public void validamosVerMasyMenosEnAclaracionesSobreLaInformación() throws Exception {
        inversionesPage.validarBotonMasMenos();
    }

    @Then("valido el mensaje {string} y su redireccion a fondos mutuos")
    public void validoElMensajeYSuRedireccionAFondosMutuos(String txt) {
        inversionesPage.validarClienteSinInversiones(txt);
    }

    @Then("valido el grafico de evolucion de activos con texto {string} mostrando las inversiones de mi ultimo anio")
    public void validoElGraficoDeEvolucionDeActivosConTextoMostrandoLasInversionesDeMiUltimoAnio(String txt) {
        inversionesPage.validarGraficoPatrimonio(txt);
    }

    @Then("valido despliega correctamente la seccion Cuentas en las que inviertes")
    public void validoDespliegaCorrectamenteLaSeccionCuentasEnLasQueInviertes() {
        inversionesPage.validarSeccionCuentasEnLasQueInviertes();
                ;
    }

    @And("valido despliega correctamente la seccion Servicio al cliente BICE Inversiones")
    public void validoDespliegaCorrectamenteLaSeccionServicioAlClienteBICEInversiones() {
        inversionesPage.validarSeccionServicioAlClienteBICE();
    }

    @And("valido despliega correctamente la seccion Aclaraciones sobre la informacion")
    public void validoDespliegaCorrectamenteLaSeccionAclaracionesSobreLaInformacion() {
        inversionesPage.validarSeccionAclaracionesSobreLaInformacion();
    }

    @And("valido despliega correctamente la seccion Footer BANCO BICE")
    public void validoDespliegaCorrectamenteLaSeccionFooterBANCOBICE() {
        inversionesPage.validarSeccionFooterBANCOBICE();
    }
}
