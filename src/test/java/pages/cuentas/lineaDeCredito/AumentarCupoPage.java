package pages.cuentas.lineaDeCredito;

import core.BasePage;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;
import java.util.regex.Pattern;

public class AumentarCupoPage extends BasePage {

    @FindBy(xpath = "//h5[@class='semibold main-title']")
    private WebElement lblTituloSeccion;

    @FindBy(xpath = "//ds-dropdown[@label='Seleccione una línea de crédito']")
    private WebElement slcLineaCredito;

    @FindBy(xpath = "//div[@class='ellipsis-container directionRow']//span")
    private List<WebElement> itemsLineaCredito;

    @FindBy(xpath = "//input[@name='Ingresa un monto-field']")
    private WebElement inputMonto;

    @FindBy(xpath = "//button[@class='ng-star-inserted btn btn-primary']//span[text()='Solicitar']")
    private WebElement btnSolicitarHabilitado;

    @FindBy(xpath = "//button[contains(@class,'is-disabled')]//span[text()='Solicitar']")
    private WebElement btnSolicitarDeshabilitado;

    @FindBy(xpath = "//p[text()='Monto autorizado']//following-sibling::p")
    private WebElement lblMontoAutorizado;

    @FindBy(xpath = "//p[text()='Monto disponible']//following-sibling::p")
    private WebElement lblMontoDisponible;

    @FindBy(xpath = "//p[text()='Monto utilizado']//following-sibling::p")
    private WebElement lblMontoUtilizado;

    @FindBy(xpath = "//div[@class='input__helper-text input__helper-text--error']//div[@class='ng-star-inserted']")
    private WebElement msjErrorMonto;

    public void seleccionarLineaCredito(String lineaCredito) throws Exception {
        click(slcLineaCredito);
        clickElementInListByText(itemsLineaCredito,lineaCredito);
    }

    public void validarMontosLineaCredito() throws Exception {
        Pattern montoPattern = Pattern.compile("^CLP\\s-?\\d{1,3}(?:\\.\\d{3})*$");
        assertElementDisplayed(lblMontoAutorizado);
        assertElementDisplayed(lblMontoDisponible);
        assertElementDisplayed(lblMontoUtilizado);
        assertTrue(montoPattern.matcher(getText(lblMontoAutorizado)).matches(),"El formato moneda monto autorizado no es correcto");
        assertTrue(montoPattern.matcher(getText(lblMontoDisponible)).matches(),"El formato moneda monto disponible no es correcto");
        assertTrue(montoPattern.matcher(getText(lblMontoUtilizado)).matches(),"El formato moneda monto utilizado no es correcto");
    }

    public void validarTituloAumentarCupo() throws Exception {
        assertElementDisplayed(lblTituloSeccion);
        assertElementTextEquals(lblTituloSeccion,"Aumentar cupo de línea de crédito");
    }

    public void ingresarMontoAumentar(String monto) throws Exception {
        clearInputJs(inputMonto);
        write(inputMonto,monto);
    }

    public void validarBtnSolicitarHabilitado() throws Exception {
        assertElementDisplayed(btnSolicitarHabilitado);
    }

    public void validarBtnSolicitarDeshabilitado() throws Exception {
        assertElementDisplayed(btnSolicitarDeshabilitado);
    }

    public void validarMensajeErrorMonto(String mensajeError) throws Exception {
        assertElementTextEquals(msjErrorMonto,mensajeError,"El mensaje de error no es el esperado");
    }

    public void validarCambioLineas(String primerLinea, String segundaLinea) throws Exception {
        seleccionarLineaCredito(primerLinea);
        String primerMontoUtilizado = getText(lblMontoUtilizado);
        seleccionarLineaCredito(segundaLinea);
        String segundaMontoUtilizado = getText(lblMontoUtilizado);
        assertFalse(primerMontoUtilizado.equals(segundaMontoUtilizado),"El cambio de cuenta no se hizo correctamente.");
    }

}
