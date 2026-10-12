package pages.pagosMasivos.nominasEnLinea;

import core.BasePage;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

public class LiberarPage extends BasePage {

    @FindBy(xpath = "//div[contains(@style,\"--active-width\")]//span[@title=\"Liberar\"]")
    private WebElement tabActivado;

    @FindBy(xpath = "//h5[text()='No tienes nóminas pendientes para liberar']")
    private WebElement msjSinNominasPendientes;

    @FindBy(xpath = "//div[contains(@class,'bulk-selection-container')]//svg-icon")
    private WebElement iconoTotalizador;

    @FindBy(xpath = "//div[contains(@class,'bulk-selection-container')]//div[contains(.,'Selecciona las nóminas')]")
    private WebElement txtTotalizador;

    @FindBy(xpath = "//div[contains(@class,'bulk-selection-container')]//button")
    private WebElement btnTotalizador;

    @FindBy(xpath = "//td[contains(text(),'-202')]")
    private List<WebElement> valoresFecha;

    @FindBy(xpath = "//td/child::div[contains(@class,'status')]")
    private List<WebElement> valoresEstado;

    @FindBy(xpath = "//h5[text()='¡Listo! Las nóminas en línea están liberadas']")
    private WebElement ttlNominaLiberada;

    @FindBy(xpath = "//button[contains(.,'Ir a Nóminas en línea')]")
    private WebElement btnIrNominasLinea;

    @FindBy(xpath = "//span[text()='Liberar']/../..")
    private WebElement tabLiberar;

    @FindBy(xpath = "//span[text()='Firmar']/../..")
    private WebElement tabFirmar;

    @FindBy(xpath = "//span[text()='Consultar']/../..")
    private WebElement tabConsultar;

    @FindBy(xpath = "(//button[@class='btn btn-iconButton ng-star-inserted'])[1]")
    private WebElement tblbtnExpandirInfo;

    @FindBy(xpath = "(//span[@class='customCheck'])[1]")
    private WebElement primerCheckbox;

    @FindBy(xpath = "//tbody//span[contains(@class,'customCheck')]")
    private List<WebElement> checkboxesNominas;

    @FindBy(xpath = "//button[contains(.,'Liberar') and not(contains(@class,'disabled'))]")
    private WebElement btnLiberar;

    @FindBy(xpath = "(//ds-timeline//p[contains(text(),' 202')])[1]")
    private WebElement fechaRegistro;

    public void validarPantallaLiberarNominas() {
        assertElementDisplayed(tabActivado);
    }

    public void validarMensajeSinNominasPendientes() {
        assertElementDisplayed(msjSinNominasPendientes);
    }

    public void validarTotalizador() {
        assertElementsDisplayed(iconoTotalizador, txtTotalizador, btnTotalizador);
    }

    public void ingresaTab(String tab) {
        switch (tab.toLowerCase()) {
            case "liberar" -> clickJs(tabLiberar);
            case "firmar" -> clickJs(tabFirmar);
            case "consultar" -> clickJs(tabConsultar);
            default -> failTest(
                    "La pestaña '" + tab + "' no es válida."
            );
        }
    }

    public void obtenerFechaPrimerRegistro() {
        clickJs(tblbtnExpandirInfo);
        storedString = getText(fechaRegistro);
    }

    public void liberarPrimeraNomina() {
        obtenerFechaPrimerRegistro();
        clickJs(primerCheckbox);
        clickJs(btnLiberar);
    }

    public void validarTtlComprobante() {
        assertTrue(waitElementIsVisible(ttlNominaLiberada)
                , "No se encontro titulo '¡Listo! Las nóminas en línea están liberadas'");
    }

    public void validarNominaLiberadaDesaparece() {
        clickJs(tblbtnExpandirInfo);
        assertElementTextEqualsIgnoreCase(fechaRegistro, storedString);
    }

    public void retornarATabDesdeComprbt(String tab) {
        clickJs(btnIrNominasLinea);
        ingresaTab(tab);
    }

    public void validarEstado(String estado) {
        assertListNotEmpty(valoresEstado, "No hay nóminas disponibles para liberar");
        assertSearchValueOnElementList(valoresEstado, estado);
    }

    public void validarOrdenFechasDescendente() {
        assertDateListSorted(false,valoresFecha);
    }

    public void validarUrl(String url) {
        assertUrl(url);;
    }

    public void liberarNominas(int cantidad) {
        assertTrue(cantidad > 0, "La cantidad de nóminas a liberar debe ser mayor a cero");
        assertListElementsSizeGreaterOrEqual(checkboxesNominas, cantidad,
                "No hay suficientes nóminas disponibles para liberar");

        for (int indice = 0; indice < cantidad; indice++) {
            clickJs(checkboxesNominas.get(indice));
        }
        clickJs(btnLiberar);
    }

    public void validarComprobanteLiberacion(String mensaje) {
        assertElementDisplayedByTextContainsTag("h5", mensaje);
    }
}
