package pages.transferencias.entreCuentasPropiasBice;

import core.BasePage;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

public class FirmasPendientesPage extends BasePage {

    @FindBy(xpath = "//ds-dropdown[contains(.,'Entre cuentas propias BICE')]")
    private WebElement dropdownPreseleccionado;

    @FindBy(xpath = "//h5[text()='Firma de operaciones']")
    private WebElement ttlFirmaOperaciones;

    @FindBy(xpath = "//th//child::span[text()='Nº operación']")
    private WebElement columnaNOperacion;

    @FindBy(xpath = "//th//child::span[text()='Registro']")
    private WebElement columnaRegistro;

    @FindBy(xpath = "//th//child::span[text()='Cuenta cargo']")
    private WebElement columnaCuentaCargo;

    @FindBy(xpath = "//th//child::span[text()='Cuenta abono']")
    private WebElement columnaCuentaAbono;

    @FindBy(xpath = "//th//child::span[text()='Monto']")
    private WebElement columnaMonto;

    @FindBy(xpath = "//th//child::span[text()='Estado']")
    private WebElement columnaEstado;

    @FindBy(xpath = "//td[contains(text(),'/202')]/preceding-sibling::td")
    private List<WebElement> nrosOperacion;

    @FindBy(xpath = "//td[contains(text(),'/20')]")
    private WebElement fechaRegistro;

    @FindBy(xpath = "//td[contains(text(),'CLP')]/preceding-sibling::td[contains(text(),'-')][last()]")
    private WebElement cuentaCargo;

    @FindBy(xpath = "//td[contains(text(),'/20')]/following-sibling::td[contains(text(),'-')][last()]")
    private WebElement cuentaAbono;

    @FindBy(xpath = "//td[contains(text(),'CLP')]")
    private WebElement montoOperacion;

    @FindBy(xpath = "//td//ds-status")
    private WebElement estadoOperacion;

    @FindBy(xpath = "//tbody//tr")
    private List<WebElement> operacionesDesplegadas;

    @FindBy(xpath = "//h5[text()='Aún no hay operaciones pendientes de firma por apoderados']")
    private WebElement msjNoHayOperaciones;

    @FindBy(xpath = "(//td//div/child::svg-icon)[1]")
    private WebElement primerBtnDesplegarDetalle;

    @FindBy(xpath = "(//td//div/child::svg-icon)[2]")
    private WebElement segundoBtnDesplegarDetalle;

    @FindBy(xpath = "(//span[text()='Tipo de cuenta']/../following-sibling::span[contains(.,' ')])[1]")
    private WebElement cuentaOrigenDetalle;

    @FindBy(xpath = "(//span[text()='Número de cuenta']/../following-sibling::span[contains(.,' ')])[1]")
    private WebElement nroCuentaOrigenDetalle;

    @FindBy(xpath = "(//span[text()='Tipo de cuenta']/../following-sibling::span[contains(.,' ')])[2]")
    private WebElement cuentaDestinoDetalle;

    @FindBy(xpath = "(//span[text()='Número de cuenta']/../following-sibling::span[contains(.,' ')])[2]")
    private WebElement nroCuentaDestinoDetalle;

    @FindBy(xpath = "(//span[text()='Monto']/../following-sibling::span[contains(.,'CLP')])[1]")
    private WebElement montoDetalle;

    @FindBy(xpath = "//span[normalize-space()='Estado:']/following-sibling::ds-status")
    private WebElement estadoDetalle;

    @FindBy(xpath = "//div[contains(text(),' 202')]")
    private WebElement fechaSeguimientoDetalle;

    @FindBy(xpath = "//h6[text()='Datos de la transferencia']")
    private List<WebElement> ttlsDatosTransferencia;

    @FindBy(xpath = "(//ds-sign-status//h6)[1]")
    private WebElement autorDetalle;

    @FindBy(xpath = "(//button[contains(.,'Firmar')])[1]")
    private WebElement primerBtnFirmar;

    @FindBy(xpath = "//div[contains(text(),'Autoriza la transferencia')]")
    private WebElement msjAutorizaBicePass;

    @FindBy(xpath = "(//ds-button[@tooltip='Anular transferencia']//button)[1]")
    private WebElement primerBtnAnular;

    @FindBy(xpath = "(//button[contains(.,'Sí, la quiero anular')])[1]")
    private WebElement btnSiAnular;

    @FindBy(xpath = "(//h2[contains(text(),'Comprobante de')])[1]")
    private WebElement ttlComprobanteOperacion;

    @FindBy(xpath = "(//span[contains(.,'Número de operación')]/following-sibling::span//span)[1]")
    private WebElement nroOperacionComprobante;

    @FindBy(xpath = "//button[contains(.,'Ir al Panel')]")
    private WebElement btnIrAlPanel;

    @FindBy(xpath = "//button[contains(.,'Registrar otra transferencia')]")
    private WebElement btnRegistrarOtraTef;

    @FindBy(xpath = "//h5[text()='No pudimos anular la transferencia']")
    private WebElement ttlNoSePudoAnular;

    @FindBy(xpath = "//h5[text()='No pudimos firmar la transferencia']")
    private WebElement ttlNoSePudoFirmar;

    @FindBy(xpath = "(//h5[text()='¡Listo! Hicimos la transferencia entre cuentas propias BICE'])[1]")
    private WebElement ttlTransferenciaFirmada;

    @FindBy(xpath = "(//h5[text()='Recibimos tu firma, pero aún quedan firmas pendientes'])[1]")
    private WebElement ttlFirmaConFirmaPendiente;

    @FindBy(xpath = "(//h5[text()='Transferir entre cuentas propias BICE'])[1]")
    private WebElement ttlTefCuentasPropias;

    public void validarPantallaCargada() {
        assertElementsDisplayed(ttlFirmaOperaciones, columnaNOperacion, columnaRegistro, columnaCuentaCargo,
                columnaCuentaAbono, columnaMonto, columnaEstado, dropdownPreseleccionado);
    }

    public void validarColumnaOperaciones() {
        assertListNotEmpty(operacionesDesplegadas, "No existen operaciones visibles");
        assertElementsDisplayed(nrosOperacion.getFirst(), fechaRegistro, cuentaCargo,
                cuentaAbono, montoOperacion, estadoOperacion);
    }

    public void validarMsjNoOperaciones() {
        assertElementDisplayed(msjNoHayOperaciones);
    }

    public void desplegarDetallesOperacion(String cantidad) {
        if (cantidad.equals("dos")) {
            clickJs(primerBtnDesplegarDetalle);
        } else {
            clickJs(segundoBtnDesplegarDetalle);
        }
    }

    public void validarDespliegueDetalle() {
        desplegarDetallesOperacion("");
        assertElementsDisplayed(cuentaOrigenDetalle, nroCuentaOrigenDetalle, cuentaDestinoDetalle,
                nroCuentaDestinoDetalle, montoDetalle, estadoDetalle, fechaSeguimientoDetalle, autorDetalle);
    }

    public void validarDosDetallesDesplegados() {
        assertElementCountGreaterThan(ttlsDatosTransferencia,1,
                "No se encontraron dos detalles abiertos en simultaneo");
    }

    public void firmarOperacion() {
        assertListNotEmpty(operacionesDesplegadas, "No existen operaciones visibles");
        clickJs(primerBtnFirmar);
    }

    public void validarDespliegueBicePass() {
        assertElementDisplayed(msjAutorizaBicePass);
    }

    public void anularOperacion() {
        assertListNotEmpty(operacionesDesplegadas, "No existen operaciones visibles");
        clickJs(primerBtnAnular);
        clickJs(btnSiAnular);
    }

    public void irAlPanelDesdeComprobante() {
        scrollCenterElement(btnIrAlPanel);
        clickJs(btnIrAlPanel);
    }

    public void registrarOtraTefDesdeComprbnt() {
        scrollCenterElement(btnRegistrarOtraTef);
        clickJs(btnRegistrarOtraTef);
    }

    public void presionarBtnDesdeComprbnte(String btn) {
        if (btn.contains("Ir al panel")) {
            irAlPanelDesdeComprobante();
        } else {
            registrarOtraTefDesdeComprbnt();
        }
    }

    public void validarRedireccionamiento(String vista) {
        if (vista.contains("Firma de operaciones")) {
            validarPantallaCargada();
        } else {
            assertElementDisplayed(ttlTefCuentasPropias);
        }
    }

    public void validarDespliegueComprobante() {
        assertElementDisplayed(ttlComprobanteOperacion);
        storedString = getText(nroOperacionComprobante);
    }

    public void validarOperacionNoExiste() {
        assertSearchValueOnElementList(nrosOperacion, storedString);
    }

    public void validarMsjNoPudimos(String accion) {
        WebElement msjNoPudimos = accion.equalsIgnoreCase("anular") ? ttlNoSePudoAnular : ttlNoSePudoFirmar;
        assertElementDisplayed(msjNoPudimos);
    }

    public void retornarPrimeraVentana() {
        switchToFirstWindow();
    }

    public void completarAccionOperacion(String accion) {
        if (accion.equals("anular")) {
            anularOperacion();
        } else if (accion.equals("firmar")) {
            firmarOperacion();
        }
    }

    public void validarComprobanteFirma() {
        assertElementDisplayed(ttlTransferenciaFirmada);
        assertElementDisplayed(ttlComprobanteOperacion);
    }

    public void validarComprobanteFirmaPendiente() {
        assertElementDisplayed(ttlFirmaConFirmaPendiente);
    }
}
