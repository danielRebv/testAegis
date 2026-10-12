package pages.login;

import core.BasePage;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage {


    @FindBy(xpath = "//p[text()='Portal Express Empresas']")
    private WebElement labelPortalExpressEmpresas;

    @FindBy(xpath = "//p[normalize-space()='Nuevo Portal Empresas']")
    private WebElement titlePortalExpress;

    @FindBy(id = "username")
    private WebElement inputUserName;

    @FindBy(id = "password")
    private WebElement inputPassword;

    @FindBy(id = "kc-login")
    private WebElement btnLogin;

    @FindBy(id = "alertSpan")
    private WebElement msjErrorLogin;

    @FindBy(xpath = "//div[@class='w300 error-form' and contains(@style,'inline-block')]")
    private WebElement msjErrorVisible;

    @FindBy(xpath = "//p[normalize-space()='Inicio']")
    private WebElement btnInicio;

    @FindBy(xpath = "//div[@id='textTwo']")
    private WebElement textErrorInput;

    @FindBy(xpath = "//div[@class='user-icon-svg']")
    private WebElement btnUserIcon;

    @FindBy(xpath = "//div[contains(text(),'Cerrar sesión')]")
    private WebElement btnCerrarSesion;

    @FindBy(id = "password-new")
    private WebElement inputNuevaPassword;

    @FindBy(id = "password-confirm")
    private WebElement inputConfirmarPassword;

    @FindBy(id = "success")
    private WebElement btnCrearClave;

    @FindBy(xpath = "//div[@id='textTwo']")
    private WebElement errorRut;

    @FindBy(xpath = "//div[@id='textOne']")
    private WebElement errorClave;

    @FindBy(xpath = "//div[@class='alert alert-danger']")
    private WebElement mensajeBloquiado;

    @FindBy(xpath = "//p[@class='h6 subt-h blod-600']")
    private WebElement cuentaCorriente;

    public String obtenerNumeroCuenta(){
//        System.out.println(cuentaCorriente.getText());
        return getText(cuentaCorriente);
    }

    public void validarLoginScreen() {
        assertElementsDisplayed(titlePortalExpress);
    }

    public void iniciarSesion(String txtUserName, String pass) {
        write(inputUserName, txtUserName);
        write(inputPassword, pass);
        click(btnLogin);
    }

    public void validarHomeBanking() {
        assertElementsDisplayed(btnInicio);
    }

    public void validarMsjErrorLogin(String msjError) {
        assertAnyElementTextEquals(msjError, errorRut, errorClave);
    }

    public void cerrarSesion() {
        assertElementsDisplayed(btnInicio);
        click(btnCerrarSesion);
    }

    public void validarMsjUsuarioLogueado(String args0) {
        assertElementTextNormalizeEquals(mensajeBloquiado, args0);
    }

    public void crearNuevaClaveInternet(String nuevaPassword) {
        write(inputNuevaPassword, nuevaPassword);
        write(inputConfirmarPassword, nuevaPassword);
        click(btnCrearClave);
    }

    public void validarNumeroCuenta(String numeroProducto) {

        String esperado = formatAccountNumber(numeroProducto);
        String actual = getText(cuentaCorriente);

        Assertions.assertEquals(
                esperado,
                actual,
                "El número de cuenta visualizado no coincide"
        );
    }

    public void modificoLosIntentosDeRut(String accion, String rut) {
        updateRutAttempts(accion, rut);
    }
}
