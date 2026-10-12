package pages.cuentas.lineaDeCredito;

import core.BasePage;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

public class PagarPage extends BasePage {

    @FindBy(xpath = "//div[contains(text(),'Línea de crédito')]//ancestor::div[@class='ds-selector']")
    private WebElement slcLineaCredito;

    @FindBy(xpath = "//div[contains(text(),'Cuenta de cargo')]//ancestor::div[contains(@class,'ds-selector')]")
    private WebElement slcCuentaCargo;

    @FindBy(xpath = "//li[contains(@class,'li-single')]//span")
    private List<WebElement> optionsList;

    @FindBy(xpath = "//span[text()='Otro monto']//preceding-sibling::span")
    private WebElement radioOtroMonto;

    @FindBy(xpath = "//span[contains(text(),'Monto total')]//preceding-sibling::span")
    private WebElement radioMontoTotal;

    @FindBy(id = "Monto-field")
    private WebElement inputMonto;

    @FindBy(xpath = "//div[@class='input__helper-text input__helper-text--error']//div[@class='ng-star-inserted']")
    private WebElement msjErrorMonto;

    @FindBy(xpath = "//button[@class='ng-star-inserted btn btn-primary']//span[text()='Pagar']")
    private WebElement btnPagarHabilitado;

    @FindBy(xpath = "//button[contains(@class,'is-disabled')]//span[text()='Pagar']")
    private WebElement btnPagarDeshabilitado;

    @FindBy(xpath = "//lib-loc-payment-step-one//h6[text()='Elige la cuenta de cargo']")
    private WebElement seccionCuentaCargo;

    @FindBy(xpath = "//lib-loc-payment-step-two//h6[text()='Elige la línea de crédito']")
    private WebElement seccionLineaCredito;

    @FindBy(xpath = "//lib-loc-payment-step-three//h6[text()='Ingresa el monto a pagar']")
    private WebElement seccionPago;

    @FindBy(xpath = "//lib-payment-resume//h6[text()='Monto']")
    private WebElement seccionMonto;

    @FindBy(xpath = "//h5[text()='¡Listo! Pagaste la línea de crédito']")
    private WebElement msjPagoExitoso;

    @FindBy(xpath = "//span[@class='helper error']")
    private WebElement msjErrorCampo;

    @FindBy(xpath = "//div[contains(text(),'Cuenta de cargo')]//ancestor::ds-single-list")
    private WebElement slcCuentaCargoAbierto;

    @FindBy(xpath = "//div[contains(text(),'Línea de crédito')]//ancestor::ds-single-list")
    private WebElement slcLineaCreditoAbierto;

    @FindBy(xpath = "//div[contains(@class,'loc-payment-step-1-amount')]//p[text()='Total disponible']//following-sibling::p")
    private WebElement montoTotalDisponibleCuentaCargo;

    @FindBy(xpath = "//div[contains(text(),'Línea de crédito')]//ancestor::lib-loc-payment-step-two//div[@class='ds-selector disabled']")
    private WebElement slcLineaCreditoDeshabilitado;

    @FindBy(xpath = "//p[text()='Monto utilizado']//following-sibling::p")
    private WebElement lblMontoUtilizado;

    @FindBy(xpath = "//h6[text()='Monto']//following-sibling::h6")
    private WebElement lblMontoTotal;

    @FindBy(xpath = "//h6[contains(@class,'paragraph')]")
    private WebElement lblParagraph;

    public void seleccionarLineaCredito(String lineaCredito) throws Exception {
        click(slcLineaCredito);
        clickElementInListByText(optionsList,lineaCredito);
    }

    public void seleccionarCuentaCargo(String cuentaCargo) throws Exception {
        click(slcCuentaCargo);
        clickElementInListByText(optionsList,cuentaCargo);
    }

    public void ingresarMonto(String monto) throws Exception {
        write(inputMonto,monto);
    }

    public void validarMensajeErrorMonto(String mensajeError) throws Exception {
        assertElementTextEquals(msjErrorMonto,mensajeError,"El mensaje de error no es el esperado");
    }

    public void validarBtnPagarHabilitado() throws Exception {
        assertElementDisplayed(btnPagarHabilitado);
    }

    public void validarBtnPagarDeshabilitado() throws Exception {
        assertElementDisplayed(btnPagarDeshabilitado);
    }

    public void seleccionoOtroMonto() throws Exception {
        waitElementDisplayed(lblParagraph);
        clickJs(radioOtroMonto);
    }

    public void seleccionoMontoTotal() throws Exception {
        clickJs(radioMontoTotal);
    }

    public void validoSeccionesPago() throws Exception {
        assertElementDisplayed(seccionCuentaCargo);
        assertElementDisplayed(seccionLineaCredito);
        assertElementDisplayed(seccionPago);
        assertElementDisplayed(seccionMonto);
    }

    public void validoMensajePagoExitoso() throws Exception {
        assertElementDisplayed(msjPagoExitoso);
    }

    public void seleccionoOpcionVacioLinea() throws Exception {
        click(slcLineaCredito);
        click(slcLineaCreditoAbierto);
    }

    public void seleccionoOpcionVacioCuenta() throws Exception {
        click(slcCuentaCargo);
        click(slcCuentaCargoAbierto);
    }

    public void validoMensajeErrorCampoObligatorio(String mensaje) throws Exception {
        assertElementTextEquals(msjErrorCampo,mensaje,"El mensaje de error de campo no es el correspondiente");
    }

    public void validoMultiplesCuentaCargo() throws Exception {
        assertListElementsSizeGreaterOrEqual(optionsList,2,"No posee multiples cuentas cargo");
        click(slcCuentaCargoAbierto);
    }

    public void validoMultiplesLineasCredito() throws Exception {
        assertListElementsSizeGreaterOrEqual(optionsList,2,"No posee multiples lineas de credito");
        click(slcLineaCreditoAbierto);
    }

    public void desplegarCuentaCargo() throws Exception {
        click(slcCuentaCargo);
    }

    public void desplegarLineaCredito() throws Exception {
        click(slcLineaCredito);
    }

    public void validoMontoTotalDisponibleCuentaCargo() throws Exception {
        assertElementDisplayed(montoTotalDisponibleCuentaCargo);
        assertTrue(getText(montoTotalDisponibleCuentaCargo).contains("CLP"),"El monto total disponible no posee el formato correcto");
    }

    public void validoLineaCreditoDeshabilitado() throws Exception {
        assertElementDisplayed(slcCuentaCargo);
        assertElementDisplayed(slcLineaCreditoDeshabilitado);
    }

    public void validoMontoTotalPago() throws Exception {
        assertTextEquals(getText(lblMontoUtilizado),getText(lblMontoTotal),"El monto utilizado no es igual al monto total");
    }

    public void seleccionoBoton(String boton) throws Exception {
        clickByTextContains(boton);
    }
}
