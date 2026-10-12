package pages.pagosMasivos.nominasEnLinea;

import core.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.time.Duration;
import java.util.List;

public class FirmarPage extends BasePage {

    @FindBy(xpath = "//div[contains(@style,\"--active-width\")]//span[@title=\"Firmar\"]")
    private WebElement tabActivado;

    @FindBy(xpath = "//h5[text()='No tienes nóminas pendientes para firmar']")
    private WebElement msjSinNominasPendientes;

    @FindBy(xpath = "//tbody//tr[contains(@class,'table-content')]//td[contains(text(),\"-\")]")
    private List<WebElement> listaFecha;

    @FindBy(xpath = "//span[text()='Fecha']/..")
    private WebElement btnOrdenFecha;

    @FindBy(xpath = " //div[contains(@class,'tab-name') and contains(@class,'active')]   //ds-badge   //div[contains(@class,'badge-component') and contains(@class,'badge-md')]")
    private WebElement numerosDeNominasAFirmar;

    @FindBy(xpath = "(//td//child::button)[3]")
    private WebElement tblbtnExpandirInfo;

    @FindBy(xpath = " (//h6[contains(text(),'Datos de la nómina')])[1]")
    private WebElement tblDatosNomina;

    @FindBy(xpath = "//div[contains(@class,'bulk-selection-container')]//svg-icon")
    private WebElement iconoTotalizador;

    @FindBy(xpath = "//div[contains(@class,'bulk-selection-container')]//div[contains(.,'Selecciona las nóminas')]")
    private WebElement txtTotalizador;

    @FindBy(xpath = "//div[contains(@class,'bulk-selection-container')]//button")
    private WebElement btnTotalizador;

    @FindBy(xpath = "(//ds-response-message[contains(.,'No tienes nóminas')])[1]")
    private WebElement msgNoTienesNominas;

    @FindBy(xpath = "(//ds-response-message)[1]/..")
    private WebElement contenedorMsgNoTienesNominas;

    @FindBy(xpath = "//span[text()='Liberar']/../..")
    private WebElement tabLiberar;

    @FindBy(xpath = "//span[text()='Firmar']/../..")
    private WebElement tabFirmar;

    @FindBy(xpath = "(//span[@class='customCheck'])[1]")
    private WebElement primerCheckbox;

    @FindBy(xpath = "(//span[@class='customCheck'])[2]")
    private WebElement segundoCheckbox;

    @FindBy(xpath = "//button[contains(.,'Firmar') and not(contains(@class,'disabled'))]")
    private WebElement btnFirmar;

    @FindBy(xpath = "(//ds-timeline//p[contains(text(),' 202')])[1]")
    private WebElement fechaRegistro;

    @FindBy(xpath = "//h5[contains(text(),'Las nóminas quedaron firmadas')]")
    private WebElement ttlNominaFirmada;

    @FindBy(xpath = "//button[contains(.,'Liberar en otro momento')]")
    private WebElement btnLiberarOtroMoment;

    @FindBy(xpath = "(//button[contains(.,'Liberar')])[2]")
    private WebElement btnLiberar;

    @FindBy(xpath = "//strong[contains(text(),'CLP')]")
    private WebElement montoTotalizador;

    @FindBy(xpath = "//div[normalize-space()='Monto total']/following-sibling::div")
    private WebElement montoTotalComprobante;

    @FindBy(xpath = "(//div[@class='ds-signature-summary__value']//span)[1]")
    private WebElement totalNominasComprobante;

    @FindBy(xpath = "//strong[contains(text(),'nóminas')]")
    private WebElement cantidadNominasFirmar;

    @FindBy(xpath = "//button[contains(.,'Descargar resúmenes')]")
    private WebElement btnDescargarResumenes;

    @FindBy(xpath = "//h5[text()='Recibimos tu firma, pero aún quedan firmas pendientes']")
    private WebElement ttlFirmadoFirmasPend;

    @FindBy(xpath = "//button[contains(.,'Ir a Nóminas en línea')]")
    private WebElement btnIrNominasLinea;

    @FindBy(xpath = "//span[text()='Firmada parcialmente']")
    private WebElement estadoFirmadaParcialmente;

    @FindBy(xpath = "(//div[contains(@class,'bar-container yellow')])[1]")
    private WebElement timelineFirmaPendiente;

    @FindBy(xpath = "(//div[@class='icon grey']//span[text()='3'])[1]")
    private WebElement estadoLiberacionGris;

    @FindBy(xpath = "//h6[contains(@class,'header-title')]")
    private WebElement ttlDetalleNomina;

    @FindBy(xpath = "//span[contains(@class,'header-subtitle')]")
    private WebElement subTtlDetalleNomina;

    @FindBy(xpath = "//div[contains(@class,'detail-item')]//span[text()='Monto']//following-sibling::span")
    private WebElement detalleMontoNomina;

    @FindBy(xpath = "//div[contains(@class,'detail-item')]//span[text()='Cuenta Cargo']//following-sibling::span")
    private WebElement detalleCuentaCargoNomina;

    @FindBy(xpath = "//div[contains(@class,'detail-item')]//span[text()='Cantidad de registros']//following-sibling::span")
    private WebElement detalleCuentaRegistrosNomina;

    @FindBy(xpath = "//ds-dropdown[@type=\"single-list\"]")
    private WebElement dsPaginador;

    @FindBy(xpath = "//ul[contains(@class,'options')]//li[last()]")
    private WebElement numMaxOpcionPaginador;

    @FindBy(xpath = "//span[@title=\"Firmar\"]/../..//ds-badge//p")
    private WebElement numContadorFirmar;

    @FindBy(xpath = "//div[@class=\"input__container\"]//input")
    private List<WebElement> listaNumCodigoAutorizacion;

    @FindBy(xpath = "//div[text()='El código que ingresaste es incorrecto.']")
    private WebElement msjCodigoIncorrecto;

    public void validarPantallaFirmarNominas() {
        assertElementDisplayed(tabActivado);
    }

    public void validarMensajeSinNominasPendientes() {
        assertElementDisplayed(msjSinNominasPendientes);
    }

    public void noVisualizarPestanaFirmarNominas() {
        assertTrue(isElementNotDisplayed(tabActivado, 6));
    }

    public void validarOrdenFechasDescendente() {
        click(btnOrdenFecha);
        assertDateListSorted(false,listaFecha);
    }

    public void validarTotalizadorFirma() {
        assertElementsDisplayed(iconoTotalizador,txtTotalizador,btnTotalizador);
    }

    public void validarPaddingContenedorMsgNoNominas() {
        assertElementDisplayed(msgNoTienesNominas);
        assertElementCssValueContains(contenedorMsgNoTienesNominas, "padding-top", "24px");
        assertElementCssValueContains(contenedorMsgNoTienesNominas, "padding-bottom", "24px");
        assertElementCssValueContains(contenedorMsgNoTienesNominas, "padding-left", "24px");
        assertElementCssValueContains(contenedorMsgNoTienesNominas, "padding-top", "24px");
    }

    public void ingresarTab(String tab) {
        switch (tab.toLowerCase()) {
            case "liberar" -> clickJs(tabLiberar);
            case "firmar" -> clickJs(tabFirmar);
            default -> failTest(
                    "La pestaña '" + tab + "' no es válida."
            );
        }
    }

    public void obtenerFechaPrimerRegistro() {
        clickJs(tblbtnExpandirInfo);
        storedString = getText(fechaRegistro);
    }

    public void firmarPrimeraNomina() {
        obtenerFechaPrimerRegistro();
        clickJs(primerCheckbox);
        clickJs(btnFirmar);
    }

    public void validarTtlComprobante() {
        assertTrue(waitElementIsVisible(ttlNominaFirmada)
                , "No se encontro titulo 'Las nóminas quedaron firmadas y pendientes de liberación'");
    }

    public void validarNominaFirmadaDesaparece() {
        clickJs(tblbtnExpandirInfo);
        assertFalse(storedString.equalsIgnoreCase(getText(fechaRegistro)),
                "Se encontro nomina que ya se habia firmado con fecha de registro " + storedString);
    }

    public void retornarTabDesdeComprobt(String tab) {
        clickJs(btnLiberarOtroMoment);
        ingresarTab(tab);
    }

    public void validarBtnsLiberarComprobante() {
        assertTrue(waitElementIsVisible(btnLiberarOtroMoment), "No se encontro boton Liberar en otro momento");
        assertTrue(waitElementIsVisible(btnLiberar), "No se encontro boton Liberar en otro momento");
    }

    public void obtenerInformacionFirmas() {
        storedString2 = extractDigit(getText(montoTotalizador));
        storedString3 = extractDigit(getText(cantidadNominasFirmar));
    }

    public void firmarDosNominas() {
        clickJs(primerCheckbox);
        clickJs(segundoCheckbox);
        obtenerInformacionFirmas();
        clickJs(btnFirmar);
    }

    public void validarSumaOpeComprobante() {
        validarTtlComprobante();
        assertTextEquals(getStringNumber(getText(montoTotalComprobante)), storedString2);
        assertTextEquals(getStringNumber(getText(totalNominasComprobante)), storedString3);
    }

    public void descargarResumenesObteniendoDatos() {
        storedString2 = getStringNumber(getText(totalNominasComprobante));
        storedInt = countFilesByExtension(".pdf");
        clickJs(btnDescargarResumenes);
        espera(Duration.ofSeconds(4));
    }

    public void validarDescargaResumenes() {
        int nroNominas = Integer.parseInt(storedString2);
        assertIntEquals(storedInt + nroNominas, countFilesByExtension(".pdf"));
    }

    public void validarValorEnRegistroFirma(String valor) {
        assertElementDisplayed(driver.findElement(By.xpath(String.format("//td[contains(.,'%s')]", valor))));
    }

    public void validarTtlFirmaConFirmaPend() {
        assertTrue(waitElementIsVisible(ttlFirmadoFirmasPend), "No se visualiza titulo de comprobante 'Recibimos tu firma, pero aún quedan firmas pendientes'");
    }

    public void expandirDetalleNomina(String valor) {
        click(driver.findElement(By.xpath(String.format("(//td[contains(.,'%s')]/following-sibling::td//button)[3]", valor))));
    }

    public void validarTimelineFimaParcial() {
        assertTrue(waitElementIsVisible(estadoFirmadaParcialmente), "Se esperaba 'Estado: Firmada parcialmente'");
        assertTrue(waitElementIsVisible(timelineFirmaPendiente), "Se esperaba timeline de firma se encuentre habilitado en amarillo");
        assertTrue(waitElementIsVisible(estadoLiberacionGris), "Se esperaba que etapa de liberacion se encuentre deshabilitada'");
    }

    public void validarContadorNominas() {
        click(dsPaginador);
        click(numMaxOpcionPaginador);
        espera(Duration.ofSeconds(1));
        int contadorInt = Integer.parseInt(numContadorFirmar.getText());
        int numListaNominas = driver.findElements(
                        By.xpath("//table//tbody//tr[contains(@class,'table-content')]"))
                .size();
        if (contadorInt == numListaNominas) {
            System.out.println("Lista de nominas a firmar es igual al contador de nominas");
        } else {
            failTest("Lista de nominas a firmas es diferente al contador de nominas, revisar." +
                    "\nContador Nominas: " + contadorInt + "\nLista Nominas: " + numListaNominas);
        }
    }

    public void validarDetallePantallaAutorizacion() {
        assertTrue(waitElementIsVisible(ttlDetalleNomina), "No se visualiza titulo del detalle de nomina");
        printSuccess("Titulo Detalle de nomina: " + ttlDetalleNomina.getText());
        assertTrue(waitElementIsVisible(subTtlDetalleNomina), "No se visualiza subtitulo CLP monto de la nomina");
        printSuccess("Monto Detalle de nomina: " + subTtlDetalleNomina.getText());
        if (detalleMontoNomina.isDisplayed()
                && detalleCuentaCargoNomina.isDisplayed()
                && detalleCuentaRegistrosNomina.isDisplayed()) {
            printSuccess("Se visualiza detalle de nomina para autorizar");
        } else {
            failTest("No se vizualiza detalle de nomina para autorizar correctamente, revisar");
        }
    }

    public void validarMensajeCodigoIncorrecto() {
        for (WebElement numCodigo : listaNumCodigoAutorizacion) {
            numCodigo.sendKeys("1");
        }
        assertTrue(waitElementIsVisible(msjCodigoIncorrecto), "No se visualiza mensaje de codigo incorrecto");
    }
}
