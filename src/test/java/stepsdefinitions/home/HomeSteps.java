package stepsdefinitions.home;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.home.HomePage;

public class HomeSteps {
    HomePage homePage = new HomePage();

    @Then("valido que el saldo se muestra correctamente")
    public void validoQueElSaldoSeMuestraCorrectamente() {
        homePage.validoSaldo();
    }

    @And("realizo la accion de mostrar en saldo")
    public void realizoLaAccionDeMostrarEnSaldo() {
        homePage.clickBtnMostrar();
    }

    @Then("valido el funcionamiento del ofuscado de datos en el home")
    public void validoElFuncionamientoDelOfuscadoDeDatosEnElHome() {
        homePage.validoFuncionamientoOfuscadoSaldos();
    }

    @Then("valido acceso a cada operacion pendiente")
    public void validoAccesoACadaOperacionPendiente() {
        homePage.validoAccesoACadaOperacionHome();
    }

    @Then("valido el mensaje del tooltip de saldos")
    public void validoElMensajeDelTooltipDeSaldos() {
        homePage.validoMensajeDeTooltipHomeCardSaldos();
    }

    @Then("cambio entre todas las cuentas existentes y valido el saldo de cada una")
    public void cambioEntreTodasLasCuentasExistentesYValidoElSaldoDeCadaUna() {
        homePage.validoCambioEntreCuentasCardHome();

    }

    @Then("cambio entre todas las empresas existentes y valido el saldo de cada una")
    public void cambioEntreTodasLasEmpresasExistentesYValidoElSaldoDeCadaUna() {
        homePage.validoSaldosDeTodasLasEmpresas();
    }

    @Then("valido redireccionamiento de links Revisar Saldo y Cartola provisoria")
    public void validoRedireccionamientoDeLinksRevisarSaldoYCartolaProvisoria() {
        homePage.validoFuncionamientoDeLinksRevisarSaldoHome();
    }

    @Then("valido que se visualice informacion de cuenta")
    public void validoQueSeVisualiceInformacionDeCuenta() {
        homePage.validarDivAccountVisible();
    }

    @And("selecciono la empresa {string}")
    public void seleccionoLaEmpresa(String empresa) {
        homePage.seleccionarEmpresa(empresa);
    }

    @When("ingreso a la opcion {string} del menu {string}")
    public void ingresoALaOpcionDelMenu(String arg0, String arg1) {
        homePage.clickOpcionMenu(arg0, arg1);
    }

    @Then("valido el despliegue de sitio de Consulta de saldo")
    public void validoElDespliegueDeSitioDeConsultaDeSaldo() {
        homePage.validarDespligueConsultaSaldo();
    }

    @When("navego al menu {string}")
    public void navegoAlMenu(String arg0) throws Exception {
        homePage.clickMenu(arg0);
    }
    @And("ingreso a la opcion {string} del submenu {string} del menu {string}")
    public void ingresoALaOpcionDelSubmenuDelMenu(String opcionMenu, String subMenu, String menu) {
        homePage.seleccionoOpcionMenu(opcionMenu,subMenu, menu);
    }

    @And("ingreso al portal {string} en una nueva pestana")
    public void ingresoAlPortalEmpresasEnUnaNuevaPestana(String url) throws Exception {
        homePage.abrirNuevaPestanaPortal(url);
    }

    @And("presiono menu para desplegar opciones")
    public void presionoMenuParaDesplegarOpciones() throws Exception {
        homePage.presionarMenuHamburguesaVistaMobile();
    }

    @And("redirijo a la URL {string}")
    public void redirijoALaURL(String url) {
        homePage.redirigirAUrl(url);
    }

    @Then("valido que se visualice card con el saldo disponible")
    public void validoQueSeVisualiceCardConElSaldoDisponibleDeLaCuenta() throws Exception {
        homePage.validoCardDeSaldo();
    }

    @And("carga correctamente el home banking")
    public void cargaCorrectamenteElHomeBanking() {
        homePage.comprobarCargaHome();
    }

    @When("ingreso en Administrar perfiles")
    public void ingresoAdministrarPerfiles() throws Exception {
        homePage.ingresoAdministrarPerfiles();
    }
}
