package pages.transferencias.monedaExtranjera;

import core.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.time.Duration;

public class RegistrarPage extends BasePage {

    @FindBy(xpath = "//div[contains(@class,'step-container')]")
    private WebElement contenedorPasos;

    @FindBy(xpath = "//div[contains(@class,'stepper')]")
    private WebElement indicadorPasos;

    @FindBy(xpath = "//h2[normalize-space()='Registro de transferencia en moneda extranjera']")
    private WebElement ttlRegistroMonedaExtranjera;

    @FindBy(id = "addressInputID")
    private WebElement addressInput;

    @FindBy(xpath = "//input[@placeholder='País']")
    private WebElement inputPais;

    @FindBy(id = "nameInputId")
    private WebElement nombreRazonSocial;

    @FindBy(id = "emailInputID")
    private WebElement emailInputBeneficiario;

    @FindBy(xpath = "//input[@placeholder='Código SWIFT']")
    private WebElement inputSwift;

    @FindBy(xpath = "//label[normalize-space()='Número de cuenta o IBAN']/following::input[1]")
    private WebElement inputCuentaIban;

    @FindBy(xpath = "//input[@id='input-amount']")
    private WebElement inputMonto;

    @FindBy(xpath = "//input[@placeholder='Concepto']")
    private WebElement inputConcepto;

    @FindBy(xpath = "//input[@id='referenceId']")
    private WebElement inputReferenciaInterna;

    @FindBy(xpath = "//textarea[@placeholder='Detalle del pago']")
    private WebElement txtDetallePago;

    @FindBy(xpath = "//h2[contains(text(),'¿Desde que cuenta?')]/following::input[@placeholder='Cuenta de cargo']")
    private WebElement inputCuentaCargo;

    @FindBy(xpath = "//h2[contains(text(),'Gastos y comisiones')]/following::input[@placeholder='Cuenta de cargo']")
    private WebElement inputCuentaGastoComision;

    @FindBy(xpath = "//input[@placeholder='Moneda']/preceding-sibling::img")
    private WebElement btnMoneda;

    @FindBy(xpath = "//h2[normalize-space()='¿Desde qué cuenta?']/following-sibling::bice-dropdown//img[contains(@src,'arrow_drop_down.svg')]")
    private WebElement selectorCuentaDeCargo;

    @FindBy(xpath = "(//p[@class=\"dropdown__item-text\"])[1]")
    private WebElement primeraCtaDropdown;

    @FindBy(xpath = "//h2[normalize-space()='Gastos y comisiones']/ancestor::mat-card[1]//img[contains(@src,'arrow_drop')]")
    private WebElement selectorCuentaGastoComisiones;

    @FindBy(xpath = "//h1[normalize-space(.)='Tu transferencia está pendiente de firmas']")
    private WebElement ttlTransferenciaPendiente;


    public void validarIngresoPagina() {
        assertElementsDisplayed(contenedorPasos, indicadorPasos, ttlRegistroMonedaExtranjera);
    }

    public void seleccionarAQuienTransferir(String transferir) {
        clickTagNormalizeSpace("span", transferir);
    }

    public void ingresarDireccionBeneficiario(String direccion) {
        click(addressInput);
        write(addressInput, direccion);
    }

    public void seleccionarPais(String pais) {
        click(inputPais);
        write(inputPais, pais);
        espera(Duration.ofSeconds(1));
        pressEnter(inputPais);
    }

    public void ingresarRazonSocialONombre(String razonSocialNombre) {
        click(nombreRazonSocial);
        write(nombreRazonSocial, razonSocialNombre);
    }

    public void ingresarEmailDelBeneficiario(String email) {
        write(emailInputBeneficiario, email);
    }

    public void ingresarBancoIntermediario(String opcion) {
        clickTagNormalizeSpace("button", opcion);
    }

    public void seleccionarCodigoBancario(String codigoBancario) {
        clickTagNormalizeSpace("span", codigoBancario);
    }

    public void seleccionarGastoCorresponsal(String gastoCorresponsal) {
        clickTagNormalizeSpace("span", gastoCorresponsal);
    }

    public void ingresarCodigoSwift(String codigo) {
        click(inputSwift);
        write(inputSwift, codigo);
        espera(Duration.ofSeconds(1));
        pressEnter(inputSwift);
    }

    public void ingresarNumeroCuentaoIBAN(String cuentaIBAN) {
        write(inputCuentaIban, cuentaIBAN);
        pressEnter(inputCuentaIban);
    }

    public void seleccionoElTipoDeMoneda(String tipoDivisa) {
        click(btnMoneda);
        clickTagNormalizeSpace("p", tipoDivisa);
    }

    public void ingresarMontoATransferir(String monto) {
        write(inputMonto, monto);
    }

    public void seleccionarConcepto(String concepto) {
        click(inputConcepto);
        clickTagNormalizeSpace("div", concepto);
        espera(Duration.ofSeconds(1));
    }

    public void ingresarReferenciaInterna(String referencia) {
        write(inputReferenciaInterna, referencia);
    }

    public void ingresarDetalleDelPago(String detalle) {
        write(txtDetallePago, detalle);
    }

    public void seleccionarCuentaDeCargo(String cuenta) {
        click(selectorCuentaDeCargo);
        clickTagNormalizeSpace("p", cuenta);
    }

    public void seleccionarPrimeraCuentaDeCargo() {
        click(selectorCuentaDeCargo);
        click(primeraCtaDropdown);
    }

    public void seleccionarCuentaDeGastoYComisiones(String cuenta) {
        click(selectorCuentaGastoComisiones);
        espera(Duration.ofSeconds(1));
        clickTagNormalizeSpace("p", cuenta);
        espera(Duration.ofSeconds(1));
    }

    public void seleccionarPrimeraCuentaDeGastoYComisiones() {
        click(selectorCuentaGastoComisiones);
        espera(Duration.ofSeconds(1));
        click(primeraCtaDropdown);
        espera(Duration.ofSeconds(1));
    }

    public void seleccionarboton(String boton) {
        clickTagNormalizeSpace("button",boton);
    }

    public void validarRegistroPendienteTef() {
        assertElementDisplayed(ttlTransferenciaPendiente);
    }

}
