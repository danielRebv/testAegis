package pages.tarjetas_credito.cupo_nacional;

import core.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

public class PagarPage extends BasePage {

    @FindBy(xpath = "//h5[normalize-space()='Pagar tarjeta de crédito']")
    private WebElement tituloPagar;

    @FindBy(xpath = "//lib-credit-card-selector[contains(.,'Elige la tarjeta a pagar')]//ds-skeleton")
    private WebElement skeletonEligeTarj;

    @FindBy(xpath = "//lib-checking-account-selector[contains(.,'Elige un medio de pago')]//ds-skeleton")
    private WebElement skeletonEligeMedioPago;

    @FindBy(xpath = "//lib-amount-selector[contains(.,'Elige cuánto vas a pagar')]//ds-skeleton")
    private WebElement skeletonEligeCuanto;

    @FindBy(xpath = "(//div[@class='ds-dropdown']//div)[1]")
    private WebElement dropdownEligeTarjeta;

    @FindBy(xpath = "//lib-credit-card-selector//div[@class='ds-selector no-hover single-option selected']")
    private WebElement tarjetaCreditoNoDesplegable;

    @FindBy(xpath = "//lib-credit-card-selector//div[@class='ds-selector no-hover single-option selected']//span[contains(.,'•••')]")
    private WebElement nroTarjetaPreseleccionada;

    @FindBy(xpath = "//li[contains(@class,'li-card')]//p")
    private List<WebElement> nombreTarjetas;

    @FindBy(xpath = "//li[contains(@class,'li-card')]//span")
    private List<WebElement> numerosTarjetas;

    @FindBy(xpath = "//span[normalize-space()='Total disponible']/following-sibling::span[contains(.,' ')]")
    private WebElement montoTotalDisponible;

    @FindBy(xpath = "//p[normalize-space()='Vencimiento:']")
    private WebElement txtVencimiento;

    @FindBy(xpath = "//div[@class='top-label']/..//following-sibling::div//span")
    private WebElement nroCuentaCorriente;

    @FindBy(xpath = "//ds-dropdown//li")
    private List<WebElement> listaTarjeta;

    @FindBy(xpath = "//p[normalize-space()='Facturación:']/following-sibling::span[contains(.,' ')]")
    private WebElement valorFacturacion;

    @FindBy(xpath = "//p[normalize-space()='Vencimiento:']/following-sibling::span[contains(.,' ')]")
    private WebElement valorVencimiento;

    @FindBy(xpath = "//p[normalize-space()='Pago automático:']/following-sibling::span[contains(.,'No') or contains(.,'Si')]")
    private WebElement valorPagoAut;

    @FindBy(xpath = "//span[text()='Monto total facturado']/../following-sibling::span/child::span[contains(.,'CLP')]")
    private WebElement valorMontoFacturado;

    @FindBy(xpath = "//span[text()='Monto mínimo']/../following-sibling::span/child::span[contains(.,'CLP')]")
    private WebElement valorMontoMinimo;

    @FindBy(xpath = "//span[text()='Cupo utilizado']/following-sibling::span[contains(.,'.')]")
    private WebElement valorCupoUtilizado;

    @FindBy(xpath = "//span[text()='Cupo disponible']/following-sibling::span[contains(.,'.')]")
    private WebElement valorCupoDisponible;

    @FindBy(xpath = "//span[text()='Cupo total:']/following-sibling::span[contains(.,'.')]")
    private WebElement valorCupoTotal;

    @FindBy(xpath = "//button//ds-spinner")
    private WebElement btnSpinner;

    @FindBy(xpath = "//div[@class='flow-title']//strong[normalize-space()='BICE Pass']")
    private WebElement ttlAutorizaPago;

    @FindBy(xpath = "//input[@name='Ingresa otro monto-field']")
    private WebElement inputOtroMonto;

    @FindBy(xpath = "//button[contains(@class,'is-disabled')]")
    private WebElement btnPagarDeshabilitado;

    @FindBy(xpath = "//button[contains(.,'Pagar') and not(contains(@class,'is-disabled'))]")
    private WebElement btnPagarHabilitado;

    @FindBy(xpath = "//ds-callout[contains(.,'Aún no pagas tu tarjeta')]")
    private WebElement msgAlertNoPagasTarj;

    @FindBy(xpath = "//div[text()='Ingresa un monto que no exceda el cupo utilizado.']")
    private WebElement msgExcedeCupo;

    @FindBy(xpath = "//h6[text()='Evita pagos duplicados']")
    private List<WebElement> msgSuperiorPac;

    @FindBy(xpath = "//h5[text()='Aún no hay contratada una tarjeta de crédito']")
    private WebElement txtNoContratadaTC;

    public void validarSkeletonVisibles() {
        refreshPage();
        assertTrue(waitElementIsVisible(skeletonEligeTarj),
                "Skeleton de 'Elige cuánto vas a pagar' no se visualizó");
        refreshPage();
        assertTrue(waitElementIsVisible(skeletonEligeTarj),
                "Skeleton de 'Elige la tarjeta a pagar' no se visualizó");
        assertTrue(waitElementIsVisible(skeletonEligeMedioPago),
                "Skeleton de 'Elige un medio de pago' no se visualizó");
    }

    public void desplegarDropdownEligeTc() {
        clickJs(dropdownEligeTarjeta);
    }

    public void validarOrdenTarjetas() {
        assertTextListSorted(true,nombreTarjetas);
    }

    public void validarNumerosVisiblesTc() {
        for (WebElement numeroTarjeta : numerosTarjetas) {
            String nroTarjeta = extractDigit(getText(numeroTarjeta));
            assertCuantityEquals(nroTarjeta.length(), 4,
                    "Numeros visibles de tarjeta no son 4");
        }
    }

    public void validarCargaVista() {
        assertTrue(waitElementIsVisible(dropdownEligeTarjeta));
        assertTrue(waitElementIsVisible(montoTotalDisponible),
                "Aun no se termina de cargar inf. en card Elige un medio de pago");
        assertTrue(waitElementIsVisible(txtVencimiento),
                "Aun no se termina de cargar inf. en card Elige cuánto vas a pagar");
    }

    public void obtenerNroCuentaCorriente() {
        this.storedString = extractDigit(getText(nroCuentaCorriente));
    }

    public void clickCuentaDesplegada(String nrTarjeta) {
        click(driver.findElement(By.xpath(String.format("//ds-dropdown//li[contains(.,'%s')]", nrTarjeta))));
    }

    public void validarNoCambioNroCuenta() {
        this.storedString2 = extractDigit(getText(nroCuentaCorriente));
        assertTextEquals(storedString, storedString2,
                "Numero de cuenta corriente cambio al seleccionar TC");
    }

    public void seleccionarTarjetaCredito(String nrTarjeta) {
        desplegarDropdownEligeTc();
        clickCuentaDesplegada(nrTarjeta);
        waitElementIsVisible(valorCupoDisponible);
    }

    public void validarDatosTc() {
        assertTrue(waitElementIsVisible(valorCupoUtilizado), "No se cargo valor de Cupo utilizado");
        assertTrue(waitElementIsVisible(valorCupoDisponible), "No se cargo valor de Cupo disponible");
        assertTrue(waitElementIsVisible(valorCupoTotal), "No se cargo valor de Cupo total");
    }

    public void validarCargaUltCard() {
        assertTrue(waitElementIsVisible(valorFacturacion), "No se cargo valor en Facturación");
        assertTrue(waitElementIsVisible(valorVencimiento), "No se cargo valor en Vencimiento");
        assertTrue(waitElementIsVisible(valorPagoAut), "No se cargo valor en Pago automático");
        assertTrue(waitElementIsVisible(valorMontoFacturado), "No se cargo valor en Monto total facturado");
        assertTrue(waitElementIsVisible(valorMontoMinimo), "No se cargo valor en Monto mínimo");
    }

    public void clickRadiobtnCuantoPagar(String opcion) {
        waitElementIsVisible(valorVencimiento);
        clickJs(driver.findElement(By.xpath(String.format(
                "//span[text()='%s']/preceding-sibling::ds-radiobutton//span", opcion))));
    }

    public void clickBtnPagar() {
        clickJs(btnPagarHabilitado);
    }

    public void ingresarOtroMonto(String monto) {
        write(inputOtroMonto, monto);
    }

    public void validarBtnPagarHabilitado() {
        assertTrue(waitElementIsVisible(btnPagarHabilitado));
    }

    public void validarBtnPagarDeshabilitado() {
        assertTrue(waitElementIsVisible(btnPagarDeshabilitado));
    }

    public void validarAvanceAutorizaBice() {
        assertTrue(waitElementIsVisible(ttlAutorizaPago));
    }

    public void validarSpinnerBtnPagar() {
        assertTrue(waitElementIsVisible(btnSpinner));
    }

    public void ingresarMontoMayorUtilizado() {
        ingresarOtroMonto(addToValue(getText(valorCupoUtilizado), 200));
    }

    public void validarMsgExcedeCupoUsado() {
        assertTrue(waitElementIsVisible(msgExcedeCupo),
                "Se ingresó mono que excede el útilizado, aún así no se levanta mensaje de alerta");
    }

    public void validarTarjPreseleccionada() {
        assertTrue(waitElementIsVisible(nroTarjetaPreseleccionada),
                "No se visualiza numero de tarjeta preseleccionada");
    }

    public void validarListaTcNoDesplegable() {
        assertTrue(waitElementIsVisible(tarjetaCreditoNoDesplegable),
                "Se visualiza lista no desplegable en Elige la tarjeta a pagar");
    }

    public void validarNoMsgPorNoPac() {
        assertTrue(msgSuperiorPac.isEmpty(),
                "Se esperaba que no aparezca mensaje superior no aparezca al no tener PAC activo");
    }

    public void validarMsjNoContratadaTc() {
        assertTrue(waitElementIsVisible(txtNoContratadaTC),
                "Se esperaba que no aparezca mensaje superior no aparezca al no tener PAC activo");

    }

    public void validarRespuestaAcceso(String encabezadoEsperado) {
        assertElementDisplayed(tituloPagar);
        assertElementTextEquals(tituloPagar, encabezadoEsperado);
    }

}
