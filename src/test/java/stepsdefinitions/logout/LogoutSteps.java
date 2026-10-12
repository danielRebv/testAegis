package stepsdefinitions.logout;

import io.cucumber.java.en.And;
import pages.logout.LogoutPage;


public class LogoutSteps {

    LogoutPage logoutPage = new LogoutPage();

    @And("^(acepto|rechazo) el popup de inactividad$")
    public void aceptar(String opcion) {
        logoutPage.aceptoORechazoPopupInactividad(opcion);
    }

    @And("valido que aparece el popup de inactividad correctamente")
    public void validoQueApareceElPopupDeInactividadCorrectamente() {
        logoutPage.validoPopupInactividad();
    }

    @And("valido el cierre de sesion por inactividad")
    public void cierreSesionUsuarioInactivo() {
        logoutPage.validoCierreSesionInactividad();
    }

    @And("valido el cierre de sesion exitoso")
    public void cierreSesionCorrecto() {
        logoutPage.validoCierreSesion();
    }

}
