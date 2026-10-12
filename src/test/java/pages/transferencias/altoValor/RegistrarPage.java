package pages.transferencias.altoValor;

import core.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.time.Duration;
import java.util.List;


public class RegistrarPage extends BasePage {

    @FindBy(xpath = "//lib-steper")
    private WebElement seccionPasos;

    @FindBy(xpath = "//div[@class='pading-list-item']")
    private List<WebElement> listaBeneficiariosGuardados;

    @FindBy(xpath = "//ul[contains(@class,'options')]//li[contains(@class,'li-filter')]")
    private List<WebElement> listaBeneficiariosMultiplesGuardados;

    @FindBy(xpath = "//input[@placeholder='Busca por nombre o RUT']")
    private WebElement txtBuscaPorNombreRUT;

    @FindBy(id = "Simple")
    private WebElement radioSimple;

    @FindBy(id = "DVP")
    private WebElement radioDVP;

    @FindBy(id = "email-ordenante")
    private WebElement txtEmailOrdenante;

    @FindBy(id = "monto")
    private WebElement txtMontoTransferir;

    @FindBy(id = "detalle")
    private WebElement txtDetalle;

    @FindBy(xpath = "//span[contains(text(),'Continuar')]")
    private WebElement btnContinuar;

    @FindBy(xpath = "//td[contains(text(),'Monto a transferir')]/following-sibling::td")
    private WebElement lblMontoResumen;

    @FindBy(id = "tableBeneficiario")
    private WebElement lblDatosBeneficiario;

    @FindBy(id = "tableBeneficiario")
    private WebElement tblResumenTransferencia;

    @FindBy(xpath = "//span[contains(text(),'Registrar')]")
    private WebElement btnRegistrar;

    @FindBy(xpath = "//p[contains(text(),'quedo registrada y pendiente de firmas')]")
    private WebElement lblMensajeExito;

    @FindBy(css = "button.ver-transferencias")
    private WebElement btnRevisarFirmas;

    @FindBy(css = "button.new-register")
    private WebElement btnRegistrarOtra;

    @FindBy(xpath = "//input[@placeholder='Cuenta de cargo' and @type='text']")
    private WebElement inputCuentaCargoPlantillaBeneficiario;

    @FindBy(xpath = "//ul[contains(@class,'options')]")
    private WebElement listaCuentaCargo;

    @FindBy(xpath = "//ul[contains(@class,'options')]//li//div")
    private List<WebElement> opcionesCuentaCargoPlantillaBeneficiario;

    @FindBy(xpath = "//div[@tooltip='Puedes copiar y pegar el monto desde otro documento.']")
    private WebElement tooltipMontoATransferir;

    @FindBy(xpath = "//span[contains(text(),'copiar y pegar el monto')]")
    private WebElement spanInformativoMonto;

    @FindBy(xpath = "//div[contains(@class,'ds-selector')]//span[normalize-space()='Cuenta de cargo']")
    private WebElement selectorCuentaCargo;

    @FindBy(xpath = "//div[contains(@class,'cdk-overlay')]//div[contains(@class,'option')]")
    private List<WebElement> opcionesCuentaCargo;

    @FindBy(xpath = "//div[contains(@class,'filter-container')]//div[contains(@class,'top-label') and normalize-space()='Elige un beneficiario']/ancestor::div[contains(@class,'filter-container')]")
    private WebElement inputEligeUnBeneficiario;

    @FindBy(id = "input-text")
    private WebElement inputRegistraBeneficiario;

    @FindBy(xpath = "//button[.//span[normalize-space()='Firmar']]")
    private WebElement selecBtnFirmaAltoValor;

    @FindBy(xpath = "//div[contains(@class,'arrow-container')]")
    private WebElement btnDesplegarInformacion;

    @FindBy(xpath = "//div[normalize-space()='Email de aviso']" + "/following-sibling::div[contains(@class,'detail')]")
    private WebElement lblEmailAviso;

    @FindBy(xpath = "//input[@type='file']")
    private WebElement inputArchivo;

    @FindBy(css = "img.flip[src*='chevron-left.svg']")
    private WebElement iconoCerrarMenuLateral;

    @FindBy(xpath = "(//input[@type='checkbox' and contains(@class,'checkbox')])[1]")
    private WebElement checkBoxTodos;

    @FindBy(xpath = "//ul[contains(@class,'long-list')]/li[last()]")
    private WebElement ultimoElemento;

    @FindBy(xpath = "//input[@id='emailClienteOrdenante']")
    private WebElement emailOrdenanteMultiple;

    @FindBy(xpath = "//p[normalize-space()='Las transferencias quedaron registradas y pendientes de firmas']")
    private WebElement lblTransferenciasQuedaronRegistradas;

    public void seleccionarRadioButtonRegistro(String opcion) {
        clickJs(iconoCerrarMenuLateral);
        assertElementDisplayed(seccionPasos);
        String idRadio = switch (opcion.toLowerCase()) {
            case "plantilla" -> "plantilla";
            case "manual" -> "manual";
            case "multiple" -> "multiple";
            case "importar" -> "importar";
            default -> throw new IllegalArgumentException("Opción no soportada: " + opcion);
        };
        clickById(idRadio);
    }

    public void seleccionarCuentaDestinoTF(String cuentaDestino) {
        type(txtBuscaPorNombreRUT, cuentaDestino);
        clickSpecificDestinationAccount(cuentaDestino);
    }

    public void seleccionarMetodoPago(String opcion) {
        scrollCenterElement(radioSimple);
        String idRadio = switch (opcion.toLowerCase()) {
            case "simple" -> "Simple";
            case "dvp" -> "DVP";
            default -> "";
        };
        clickById(idRadio);
    }

    public void seleccionarCuentaDeCargoPlanillaBeneficiario(String index) {
        assertElementDisplayed(inputCuentaCargoPlantillaBeneficiario);
        String valorActual = inputCuentaCargoPlantillaBeneficiario.getAttribute("value");
        if (valorActual != null && !valorActual.trim().isEmpty()) {
            return;
        }
        clickJs(inputCuentaCargoPlantillaBeneficiario);
        int veces = Integer.parseInt(index);
        for (int i = 0; i < veces; i++) {
            inputCuentaCargoPlantillaBeneficiario.sendKeys(Keys.ARROW_DOWN);
        }
        inputCuentaCargoPlantillaBeneficiario.sendKeys(Keys.ENTER);
    }


    public void seleccionarCuentaDeCargoMultipleBeneficiario(String cuenta) {
        clickJs(selectorCuentaCargo);
        clickTagContainsOwnText("span", cuenta);
    }

    public void realizoScrollalFinalDeLaPlantilla() {
        clickJs(txtBuscaPorNombreRUT);
        scrollCenterElement(ultimoElemento);
    }

    public void validoListadoCompletoDePlantillas() {
        assertListNotEmpty(listaBeneficiariosGuardados, "No se visualizan plantillas en el listado");
    }

    public void realizoScrollalFinalDeLaPlantillaEnRegistroMultiple() {
        scrollCenterElement(inputEligeUnBeneficiario);
        clickJs(inputEligeUnBeneficiario);
        String ultimoTexto = "";
        for (int i = 0; i < 999; i++) {
            String textoActual = driver.findElement(By.xpath("(//ul[contains(@class,'options')]//li[contains(@class,'li-filter')])[last()]")).getText();
            if (textoActual.equals(ultimoTexto)) {
                break;
            }
            ultimoTexto = textoActual;
            scrollDownElement(driver.findElement(By.xpath(
                    "(//ul[contains(@class,'options')]//li[contains(@class,'li-filter')])[last()]"
            )));
        }
    }


    public void realizoScrollalFinalDeLaPlantillaTFAltoValor() {
        scrollCenterElement(inputRegistraBeneficiario);
        clickJs(inputRegistraBeneficiario);
        espera(Duration.ofMillis(500));
        for (int i = 0; i < 8; i++) {
            scrollDownElement(driver.findElement(By.xpath(
                    "(//ul[contains(@class,'dropdown') and contains(@class,'long-list')]//div[contains(@class,'pading-list-item') and @data-index])[last()]"
            )));
        }
    }

    public void validoListadoCompletoDePlantillasEnRegistroMultiple() {
        assertListNotEmpty(listaBeneficiariosMultiplesGuardados,"No se visualizan plantillas en el listado");
    }

    public void validoListadoCompletoDePlantillasTFAltoValor() {
        assertTrue(countElement("//ul[contains(@class,'dropdown') and contains(@class,'long-list')]//div[contains(@class,'pading-list-item') and @data-index]") > 0, "No se visualizan plantillas en el listado");
    }

    public void validoMensajeIngresoMontoTFAltoValor() {
        hoverToElement(tooltipMontoATransferir);
        assertTrue(waitElementIsVisible(spanInformativoMonto), "Puedes copiar y pegar el monto desde otro documento.'");
    }

    public void ingresarMontoTransferir(String monto) {
        txtMontoTransferir.clear();
        txtMontoTransferir.click();
        txtMontoTransferir.sendKeys(monto);
        txtMontoTransferir.sendKeys(Keys.TAB);
        scrollCenterElement(txtMontoTransferir);
    }

    public void validoMontoEsperadoTFAltoValor(String montoEsperado) {
        assertElementAttributeContains(txtMontoTransferir, "value", montoEsperado);
    }

    public void ingresarEmailOrdenante(String email) {
        waitElementDisplayed(txtEmailOrdenante);
        clearTextJs(txtEmailOrdenante);
        write(txtEmailOrdenante, email);
        txtEmailOrdenante.sendKeys(Keys.TAB);
    }

    public void ingresarDetalle(String detalle) {
        waitElementDisplayed(txtDetalle);
        write(txtDetalle, detalle);
        txtDetalle.sendKeys(Keys.TAB);
        scrollCenterElement(txtDetalle);
    }

    public void clickContinuar() {
        waitElementDisplayed(btnContinuar);
        clickJs(btnContinuar);
    }


    public void validarDatosBeneficiario(String nombreORut) {
        waitElementDisplayed(lblDatosBeneficiario);
        String detalleBeneficiario = normalizeText(getSafeText(lblDatosBeneficiario));
        String datoEsperado = normalizeText(nombreORut);
        assertTrue(detalleBeneficiario.contains(datoEsperado), "No se encontro el dato esperado del beneficiario: " + nombreORut);
    }

    public void validarMontoLBTR(String monto) {
        waitElementDisplayed(lblMontoResumen);
        String montoPantalla = lblMontoResumen.getText().replaceAll("[^\\d]", "");
        assertTextNormalizeEquals(montoPantalla, monto);
    }

    public void validarTablaTransferencia(String monto, String detalle) {
        waitElementIsVisible(tblResumenTransferencia);
        WebElement body = driver.findElement(By.tagName("body"));
        String textoBody = body.getText().replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
        String detalleLimpio = detalle.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
        assertTrue(textoBody.contains(monto), "Monto no encontrado");
        assertTrue(textoBody.contains(detalleLimpio), "Detalle no encontrado");
    }


    public void clicBotonRegistrar() {
        waitElementDisplayed(btnRegistrar);
        scrollCenterElement(btnRegistrar);
        clickJs(btnRegistrar);
    }

    public void validarRegistroPendienteFirma() {
        assertElementDisplayed(lblMensajeExito);
        printSuccess("validación registro firma: " + lblMensajeExito.getText());
    }

    public void clickRevisarFirmasPendientes() {
        waitElementIsVisible(btnRevisarFirmas);
        scrollCenterElement(btnRevisarFirmas);
        clickJs(btnRevisarFirmas);
    }

    public void clickRegistrarOtraTransferencia() {
        waitElementIsVisible(btnRegistrarOtra);
        scrollCenterElement(btnRegistrarOtra);
        clickJs(btnRegistrarOtra);
    }

    public void seleccionarRegistroPorBeneficiario(String beneficiario, String indice) {
        WebElement checkbox = driver.findElement(
                By.xpath(
                        String.format(
                                "((//input[@type='checkbox' and contains(@class,'checkbox')])[position()>1][ancestor::*[contains(normalize-space(.),'%s')]])[%s]"
                                , beneficiario, indice)));
        assertElementDisplayed(checkbox);
        clickJs(checkbox);
        assertCheckboxSelected(checkbox);
        assertCheckboxNotSelected(checkBoxTodos);
    }

    public void seleccionarBtnFirmarTFAltoValor() {
        scrollCenterElement(selecBtnFirmaAltoValor);
        waitElementDisplayed(selecBtnFirmaAltoValor);
        clickJs(selecBtnFirmaAltoValor);
    }

    public void seleccionarBotonDesplegarInformacion() {
        waitElementIsVisible(btnDesplegarInformacion);
        clickJs(btnDesplegarInformacion);
        scrollCenterElement(btnDesplegarInformacion);
    }

    public void validarEmailAvisoBeneficiario(String emailEsperado) {
        waitElementIsVisible(lblEmailAviso);
        String emailActual = lblEmailAviso.getText().trim();
        assertTextEquals(emailActual, emailEsperado);
    }


    public void subirArchivoPlano(String nombreArchivo) {
        uploadResourceDocument(inputArchivo, nombreArchivo);
        espera(Duration.ofSeconds(2));
    }

    public void ingresarEmailOrdenanteMultiple(String email) {
        clearTextJs(emailOrdenanteMultiple);
        write(emailOrdenanteMultiple, email);
    }

    public void clickBotonConfirmarOCancelar(String textoBoton) {
        clickTagNormalizeSpace("span", textoBoton);
    }

    public void validarMensajeTransferenciaPendienteFirma() {
        assertElementDisplayed(lblTransferenciasQuedaronRegistradas);
    }

}


