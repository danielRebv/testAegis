package pages.logout;

import core.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.time.Duration;

public class LogoutPage extends BasePage {

    @FindBy(id = "username")
    private WebElement inputUserName;

    @FindBy(id = "password")
    private WebElement inputPassword;

    @FindBy(id = "kc-login")
    private WebElement btnLogin;

    @FindBy(xpath = "//portal-logout//span[text()='No']")
    private WebElement opcionNoInactividad;

    @FindBy(xpath = "//portal-logout//span[text()='Sí']")
    private WebElement opcionSiInactividad;

    public void aceptoORechazoPopupInactividad(String opcion) {
        switch (opcion.toLowerCase()) {
            case "rechazo" -> {
                assertInactivityPopupDisplayed(opcionNoInactividad,9);
                click(opcionNoInactividad);
            }
            case "acepto" -> {
                assertInactivityPopupDisplayed(opcionSiInactividad,9);
                click(opcionSiInactividad);
            }
            default -> failTest("Opción de inactividad no válida: " + opcion);
        }
    }

    public void validoPopupInactividad() {
        assertInactivityPopupDisplayed(opcionNoInactividad, 9);
    }

    public void validoCierreSesionInactividad() {
        assertInactivityPopupDisplayed(btnLogin, 10);
    }

    public void validoCierreSesion() {
        assertElementsDisplayed(inputUserName, inputPassword, btnLogin);
    }

}
