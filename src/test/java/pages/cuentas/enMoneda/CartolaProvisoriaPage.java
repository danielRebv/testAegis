package pages.cuentas.enMoneda;

import core.BasePage;
import org.apache.poi.ss.usermodel.*;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.io.File;
import java.io.FileInputStream;
import java.math.BigDecimal;
import java.nio.file.Path;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class CartolaProvisoriaPage extends BasePage {

    @FindBy(xpath = "//h3[contains(text(),'Resumen del periodo')]")
    private WebElement titleResumenDelPeriodo;

    @FindBy(xpath = "//h5[contains(text(),'Cartola provisoria')]")
    private WebElement titleCartolaProvisoria;

    @FindBy(xpath = "//div[normalize-space(text())='Agendar una hora']/ancestor::button")
    private WebElement btnAgendarUnaHora;

    @FindBy(xpath = "//span[normalize-space(text())='Opciones de descarga']/parent::button")
    private WebElement btnOpcionesDeDescarga;

    @FindBy(xpath = "//p[normalize-space(text())='Hasta el']/span")
    private WebElement spanFechaHastaEl;

    @FindBy(xpath = "//div[contains(@class,'row')]//p[contains(text(),'Moneda')]")
    private WebElement pFilaMoneda;

    @FindBy(xpath = "//div[contains(@class,'row')]//p[contains(text(),'Saldo disponible')]")
    private WebElement pFilaSaldoDisponible;

    @FindBy(xpath = "//div[contains(@class,'row')]//p[contains(text(),'Saldo final')]")
    private WebElement pFilaSaldoFinal;

    @FindBy(xpath = "//div[contains(@class,'row')]//p[contains(text(),'Total cargos')]")
    private WebElement pFilaTotalCargo;

    @FindBy(xpath = "//div[contains(@class,'row')]//p[contains(text(),'Total abonos')]")
    private WebElement pFilaTotalAbonos;

    @FindBy(xpath = "//div[contains(@class,'row')]//p[contains(text(),'Saldo inicial')]")
    private WebElement pFilaSaldoInicial;

    @FindBy(xpath = "//div[contains(@class,'row')]//p[contains(text(),'Sobregiro disponible')]")
    private WebElement pFilaSobregiroDisponible;

    @FindBy(xpath = "//div[contains(@class,'row')]//p[contains(text(),'Retenciones último día')]")
    private WebElement pFilaRetencionesUltimoDia;

    @FindBy(xpath = "//div[contains(@class,'row')]//p[contains(text(),'Retenciones anteriores')]")
    private WebElement pFilaRetencionesAnteriores;

    @FindBy(xpath = "//div[contains(@class,'row')]//p[contains(text(),'Saldo contable')]")
    private WebElement pFilaSaldoContable;

    @FindBy(xpath = "//svg-icon[@tooltipposition]")
    List<WebElement> tooltipsSaldos;

    @FindBy(xpath = "//span[@class='ds-tooltip']")
    WebElement txtToolTip;

    @FindBy(xpath = "//div/h1")
    WebElement titleAgendamiento;

    @FindBy(xpath = "//*[contains(text(),'Reunión Inicial')]")
    WebElement reunionInicial;

    @FindBy(xpath = "//div[@aria-label='Selector de fecha.']")
    WebElement itemCalendario;

    @FindBy(xpath = "//button[@aria-label='Reservar']")
    WebElement btnReservar;

    @FindBy(xpath = "//span[normalize-space(text())='Buscar']/ancestor::button")
    private WebElement btnBuscar;

    @FindBy(xpath = "//div[normalize-space()='Elige una cuenta']/ancestor::div[contains(@class,'label-container')]/parent::div[contains(@class,'single-container')]")
    WebElement lblCuenta;

    @FindBy(xpath = "//span[contains(normalize-space(),'Cuenta')]/ancestor::div[contains(@class,'ellipsis-container')]")
    List<WebElement> listCuentas;

    @FindBy(xpath = " //div[normalize-space()='Elige un periodo']/ancestor::div[contains(@class,'label-container')]/parent::div[contains(@class,'single-container')]")
    WebElement lblPeriodo;

    @FindBy(xpath = "//p[normalize-space()='Filas por página']//following-sibling::ds-dropdown/div")
    WebElement ddlPaginacion;

    @FindBy(xpath = " //tbody[@class='table-body']//tr[not(contains(@style,'display: none'))]")
    List<WebElement> listaMovimientos;

    @FindBy(xpath = "//td[@class='text-end']")
    List<WebElement> listaMovimientosSaldoContable;

    @FindBy(xpath = "//p[normalize-space()='Saldo final' or normalize-space()='Saldo disponible']//following-sibling::p")
    WebElement txtSaldoFinal;

    @FindBy(xpath = "//p[normalize-space()='Saldo inicial']//following-sibling::p")
    WebElement txtSaldoInicial;

    @FindBy(xpath = "//ds-snackbar")
    WebElement popupExito;

    @FindBy(xpath = "//ds-snackbar//span")
    WebElement descriptionPopup;

    @FindBy(xpath = "//span[@class='ds-tooltip']")
    WebElement tooltipMovimientos;

    @FindBy(xpath = "//span[@class='description-text']")
    WebElement spanDescripcionMovimiento;

    @FindBy(xpath = "//*[text()='Aún no hay movimientos registrados en este periodo']")
    WebElement titleCartolaProvSinMovimiento;

    @FindBy(xpath = "//*[text()='Cuando tengas movimientos registrados, aparecerán en esta sección']")
    WebElement mensajeCartolaProvSinMovimiento;

    @FindBy(xpath = "//ds-button[contains(@class,'page-number')]//span")
    List<WebElement> listaNrosPaginas;


    public void validoContenidoPantallaCartolaProvisoria() {
        assertElementsDisplayed(pFilaMoneda, pFilaSaldoDisponible, pFilaTotalCargo, pFilaTotalAbonos, pFilaSaldoInicial, pFilaSobregiroDisponible, pFilaRetencionesUltimoDia, pFilaRetencionesAnteriores, pFilaSaldoContable);
        assertElementsDisplayed(titleCartolaProvisoria, titleResumenDelPeriodo, btnOpcionesDeDescarga, spanFechaHastaEl);
    }


    public void validoDespliegueTooltipsSaldos() {
        verifyElementsDisplayedOnHover(tooltipsSaldos, txtToolTip);
    }

    public void seleccionoBotonAgendarHora() {
        clickAndSwitchToNewWindow(btnAgendarUnaHora);
    }

    public void validarRedireccionAgendamient() {
        waitElementIsVisible(titleAgendamiento);
        assertElementsDisplayed(titleAgendamiento, reunionInicial, itemCalendario, btnReservar);
    }

    public void seleccionoDropdownPeriodo()  {
        waitElementIsVisible(lblPeriodo);
        click(lblPeriodo);
    }

    public void seleccionoPeriodo(String periodo)  {
        WebElement element = getElementPeriodSearch(periodo);
        assertElementDisplayed(element);
        click(element);
    }

    public void seleccionoBotonBuscar()  {
        waitElementDisplayed(btnBuscar);
        click(btnBuscar);
    }

    public void cambiarVisualizacionRegistros(String cantidad)  {
        waitElementIsVisible(ddlPaginacion);
        click(ddlPaginacion);
        WebElement element = getElementPeriodSearch(cantidad);
        assertElementDisplayed(element);
        scrollDownActions(Integer.parseInt(cantidad) / 2);
        click(element);
        scrollDownActions(Integer.parseInt(cantidad) / 2);
        waitElementIsVisible(ddlPaginacion);
    }

    public void validarCantidadRegistros(String cantidadEsperada) {
        int cantidad = Integer.parseInt(cantidadEsperada.trim());
        int cantidadActual = listaMovimientos.size();
        assertCuantityEquals(cantidad, cantidadActual, "Cantidad de registros incorrecta. " + " se esperaba: " + cantidad + ", cantidad actual: " + cantidadActual);
        scrollDownActions(5);
    }

    public void seleccionoOpionesDeDescarga() {
        waitElementIsEnabled(btnOpcionesDeDescarga);
        click(btnOpcionesDeDescarga);
    }

    public void seleccionoOpcionDeDescarga(String opcion) {
        assertElementDisplayedByTextNormalizeTag("p", opcion);
        if (opcion.equals("Imprimir pantalla")) {
            setupPrintListener();
            clickTagNormalizeSpace("p", opcion);
        } else {
            clickTagNormalizeSpace("p", opcion);
            espera(Duration.ofSeconds(10));
            assertElementsDisplayed(popupExito, descriptionPopup);
        }
    }

    public void visualizoImpresionDocumento() {
        verifyPrintWasTriggered();
    }

    public void seleccionoSelectorDeCuentas()  {
        espera(Duration.ofSeconds(10));
        assertElementsDisplayed(pFilaMoneda, lblCuenta);
        click(lblCuenta);
    }

    public void validoVisualizacionDeCuentas()  {
        assertListNotEmpty(listCuentas);
    }

    public void registroPrimerosRegistros()  {
        storedListString = getTexts(listaMovimientosSaldoContable);
    }

    public void registroPaginaActualRegistros() {
        storedListString2 = getTexts(listaMovimientosSaldoContable);
    }

    public void cambiarPaginaCartolas(String opcion) {
        assertElementDisplayedByTextNormalizeTag("*",opcion);
        clickTagNormalizeSpace("*",opcion);
    }

    public void validarRegistrosIniciales() {
        assertListElementTextsEquals(
                listaMovimientosSaldoContable,
                storedListString
        );
    }

    public void validoSaldosExcel(String nombreArchivo, String formato, String cuenta) {
        File archivo = getDownloadedFile(nombreArchivo);

        String saldoInicial =normalizeCurrencyAmount(txtSaldoInicial.getText());
        String saldoFinal = normalizeCurrencyAmount(txtSaldoFinal.getText());
        boolean esCartolaHistorica = "CartolaHistorica".equals(nombreArchivo);

        int columnaSaldoInicial = esCartolaHistorica ? 2 : 4;
        int columnaSaldoFinal = 5;
        int columnaCuenta = esCartolaHistorica ? 5 : 4;
        if (esCartolaHistorica) cuenta = cuenta.replace("-", "");

        assertDownloadedFile(archivo, nombreArchivo, formato);
        assertTrue(existsTextInExcelColumn(archivo, saldoInicial, columnaSaldoInicial), "Saldo inicial incorrecto");
        assertTrue(existsTextInExcelColumn(archivo,saldoFinal,columnaSaldoFinal),"Saldo final incorrecto");
        assertTrue(existsTextInExcelColumn(archivo,cuenta,columnaCuenta),"La cuenta no coincide");
    }

    public void comprobarDescargaArchivo(String formato, String nombre) {
        File archivo = getDownloadedFile(nombre);
        assertDownloadedFile(archivo, nombre, formato);
    }

    public void validoDespliegueTooltipsMovimientos()  {
        scrollMoveToElement(spanDescripcionMovimiento);
        assertElementDisplayed(tooltipMovimientos);
    }

    public void seleccionarCuenta(String cuenta)  {
        WebElement element = getElementAccount(cuenta);
        click(element);
    }

    public void validarRegistrosPaginaDos() {
        assertListElementTextsEquals(
                listaMovimientosSaldoContable,
                storedListString2
        );
    }

    public void validoContenidoPantallaCartolaHistorica() {
        assertElementsDisplayed(pFilaMoneda, pFilaSaldoFinal, pFilaTotalCargo, pFilaTotalAbonos, pFilaSaldoInicial, pFilaSobregiroDisponible, pFilaRetencionesUltimoDia, pFilaRetencionesAnteriores, pFilaSaldoContable);
        assertElementsDisplayed(titleResumenDelPeriodo, btnOpcionesDeDescarga, lblPeriodo, btnBuscar);
    }

    public void visualizoPopUpDescarga(String txt) {
        assertElementsDisplayed(popupExito, descriptionPopup);
        assertElementTextEquals(descriptionPopup, txt);
    }

    public void visualizoPantallaCartolaProvisoriaSinMovimientos() {
        assertElementsDisplayed(titleCartolaProvSinMovimiento, mensajeCartolaProvSinMovimiento);
    }

    public void comprobarPaginaActual(int nroPagina) {
        waitElementDisplayed(listaMovimientosSaldoContable.get(0));
        WebElement paginaActual = listaNrosPaginas.get(nroPagina - 1);
        scrollDownActions(3);
        assertElementTextEquals(listaNrosPaginas.get(nroPagina - 1),String.valueOf(nroPagina), "No se ve la pagina esperada. Esperada: " + nroPagina + ". Actual: " + paginaActual.getText());
    }

}