package stepsdefinitions.login;


import api.login.MsCambioClave;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.login.LoginPage;

public class LoginSteps {

    LoginPage loginPage = new LoginPage();
    MsCambioClave msCambioClave = new MsCambioClave();

    @Given("validar ingreso al portal empresas")
    public void validarIngresoAlPortalEmpresas() {
        loginPage.validarLoginScreen();
    }

    @Given("ingreso al portal empresas")
    public void ingresoAlPortal() {
        loginPage.validarLoginScreen();
    }

    @When("inicio sesion con rut {string} y contrasena {string}")
    public void inicioSesionConRutYContrasena(String arg0, String arg1) {
        loginPage.iniciarSesion(arg0, arg1);
    }

    @Then("valido pagina principal del portal")
    public void validoPaginaPrincipalDelPortalY() {
        loginPage.validarHomeBanking();
        loginPage.obtenerNumeroCuenta();

    }

    @Then("valido que el mensaje de error del login sea {string}")
    public void validoQueElMensajeDeErrorDelLoginSea(String arg0) {
        loginPage.validarMsjErrorLogin(arg0);
    }

    @And("ingreso al perfil y cierro sesion")
    public void ingresoAlPerfilYCierroSesion() {
        loginPage.cerrarSesion();
    }

    @Then("valido que el mensaje de error del login sea usuario bloqueado {string}")
    public void validoQueElMensajeDeErrorDelLoginSeaUsuarioBloqueado(String arg0) {
        loginPage.validarMsjUsuarioLogueado(arg0);
    }

    @And("realizo el llamado del servicio de cambio de clave con el {string}")
    public void realizoElLlamadoDelServicioDeCambioDeClaveConEl(String rut) {
        msCambioClave.cambiarClave(rut);
    }

    @When("realizo el cambio de clave ingresando {string}")
    public void realizoElCambioDeClaveIngresando(String nuevaPassword) {
        loginPage.crearNuevaClaveInternet(nuevaPassword);
    }

    @Then("valido que el numero de cuenta visualizado corresponda al campo {string} de base de datos")
    public void validoNumeroCuentaContraBaseDeDatos(String column) {
        //loginPage.validoNumeroCuentaContraBaseDeDatos(column);
    }

    @Given("realizo {string} al rut {string}")
    public void realizoAlRut(String accion, String rut) {
        // Write code here that turns the phrase above into concrete actions
        throw new PendingException();
    }
}
