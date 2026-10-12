package pages.biceInversiones.resumenInversiones;

import core.BasePage;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

public class MovimientosPage extends BasePage {

    @FindBy(xpath = "//p[.='Movimientos']")
    private WebElement btnMenuMovimientos;

    @FindBy(css = "app-investment-account-dropdown ds-dropdown")
    private WebElement dropCuentas;

    @FindBy(css = "app-period-selector ds-dropdown:nth-of-type(1)")
    private WebElement dropAnio;

    @FindBy(css = "app-period-selector ds-dropdown:nth-of-type(2)")
    private WebElement dropMes;

    @FindBy(xpath = "//ds-dropdown-item//li")
    private List<WebElement> listaOpciones;

    @FindBy(css = ".download-button button")
    private WebElement btnDescargar;

    @FindBy(xpath = "//ds-response-message/div")
    private WebElement txtMensajeSinMovimientos;

    @FindBy(css = "ds-list li:nth-of-type(1) ds-checkbox")
    private WebElement btnDesplegableInstrumento;

    @FindBy(css = ".filter-options.visible input[type='checkbox']")
    private List<WebElement> checkBoxes;

    @FindBy(css = ".filter-options z-button:nth-of-type(2) .content")
    private WebElement btnAplicarFiltros;

    @FindBy(xpath = "//th[contains(., 'Instrumento')]//svg-icon")
    private WebElement btnInstrumento;

    @FindBy(css = ".filter-options z-button:nth-of-type(1) .content")
    private WebElement btnLimpiar;

    @FindBy(tagName = "body")
    private WebElement body;

    @FindBy(css = ".pagination-previous")
    private WebElement btnAnterior;

    @FindBy(css = ".pagination-next")
    private WebElement btnSiguiente;

    @FindBy(css = "ds-pagination button.btn-naked")
    private List<WebElement> listaNumerosPagina;

    @FindBy(css = "ds-pagination")
    private WebElement contenedorPaginacion;

    @FindBy(css = ".pagination-item.active")
    private WebElement paginaActiva;

    @FindBy(css = ".content-per-page ds-dropdown")
    private WebElement dropFilasPorPagina;

    @FindBy(css = "ul.options li.li-single")
    private List<WebElement> listaOpcionesFilas;

    @FindBy(css = "span.tab-name-text[title='Movimientos de caja']")
    private WebElement tabMovimientosCaja;

    @FindBy(css = "app-pending-transaction span.active")
    private WebElement btnPesos;

    @FindBy(css = "span[_ngcontent-pni-c131].active")
    private WebElement tabDolaresActive;

    @FindBy(xpath = "//ds-segmented-control//span[text()='Dólares']")
    private WebElement btnDolares;

    @FindBy(xpath = "//h5[contains(normalize-space(), 'Aún no tienes habilitada la sección')]")
    private WebElement lblSeccionNoHabilitada;

    @FindBy(xpath = "//div[contains(@class, 'content') and normalize-space()='Ir a Inicio']")
    private WebElement btnIrAInicio;

    @FindBy(css = "div.filter-label-custom")
    private WebElement btnCategoria;

    @FindBy(css = "div.filter-label-custom")
    private WebElement dobleClickMonto;

    @FindBy(css = "ds-segmented-control .selection.active span")
    private WebElement pestañaActiva;

    // Todos los montos de la columna Monto en la tabla
    @FindBy(css = "table.ng-star-inserted tbody tr td:last-child")
    private List<WebElement> listaMontos;

    /*@FindBy(xpath = "//div[contains(@class, 'user-name-inicio')]//p[text()='Inicio']")
    private WebElement botonInicio;*/

    @FindBy(css = "div.user-name-inicio p.subheading")
    private WebElement botonInicio;

    @FindBy(xpath = "//span[@title='Cuenta de inversión']")
    private WebElement tabCuentaDeInversion;

    @FindBy(xpath = "//span[@title='Cuenta BIA']")
    private WebElement tabCuentaBIA;

    @FindBy(xpath = "//span[@title='Administración de activos']")
    private WebElement tabAdministraciondeactivos;

    @FindBy(xpath = "//span[@title='APV']")
    private WebElement tabAPV;

    @FindBy(xpath = "//h5[contains(text(),'No registramos movimientos de caja')]")
    private WebElement txtNoRegistramosMovimientos;

    @FindBy(xpath = "//h5[contains(text(),'No hay operaciones en proceso')]")
    private WebElement txtNoHayOperaciones;

    @FindBy(css = "span.tab-name-text[title='Operaciones en proceso']")
    private WebElement tabOperacionesProceso;

    @FindBy(xpath = "//app-investment-account-dropdown//ul/li/div")
    private List<WebElement> listaCuentas;

    @FindBy(css = "td.instrumento-col")
    private List<WebElement> celdasInstrumento;

    @FindBy(css = ".content-per-page ds-dropdown")
    private WebElement dropdownFilasPorPagina;

    @FindBy(css = "ds-pagination .active, ds-pagination .selected, .pagination-item.active")
    private WebElement paginaActivaSeleccionada;

    public void seleccionarCuentaInversion(String index) {
        waitElementDisplayed(dropCuentas);
        click(dropCuentas);
        int numero = Integer.parseInt(index);
        click(listaCuentas.get(numero - 1));
    }

    public void filtrarPeriodo(String anio, String mes) throws Exception {
        selectDropdownPeriod(dropAnio, anio, 1);
        selectDropdownPeriod(dropMes, mes, 2);
    }

    public void validarResultadoBusqueda(String txt) {
        validateMessageOrDownload(txtMensajeSinMovimientos,btnDescargar,txt);
    }

    public void selectBtnInstrumento() throws Exception {
        waitElementDisplayed(btnInstrumento);
        click(btnInstrumento);

    }

    public void seleccionarFiltro(String nombreFiltro) {
        assertElementCSSDisplayedByForTag("label", nombreFiltro);
    }


    public void clickAplicarFiltro() {
        click(btnAplicarFiltros);

    }

    public void validarResultados(String instrumento) {
        assertListElementsContainText(celdasInstrumento, instrumento);
    }


    public void btnLimpiarFiltros() {
        click(btnLimpiar);
        pressEscape(body);
    }

    public void irAPagina(String numero) {
        waitElementDisplayed(contenedorPaginacion);
        scrollCenterElement(contenedorPaginacion);
        WebElement botonPagina = getElementFromListByText(listaNumerosPagina,numero);
        clickJs(botonPagina);
    }

    public void cambiarFilasPorPagina(String cantidad) {
        waitElementDisplayed(dropdownFilasPorPagina);
        scrollCenterElement(dropdownFilasPorPagina);
        click(dropdownFilasPorPagina);
        WebElement opcion = getElementFromListByText(listaOpcionesFilas, cantidad);
        click(opcion);
    }


    public void validarPaginaActiva(String numeroEsperado) {
        waitElementDisplayed(paginaActivaSeleccionada);
        waitElementContainsText(paginaActivaSeleccionada, numeroEsperado);
        scrollCenterElement(paginaActivaSeleccionada);
    }

    public void irAMovimientosCaja() throws Exception {
        waitElementDisplayed(tabMovimientosCaja);
        click(tabMovimientosCaja);
    }

    public void seleccionarMoneda(String moneda) {
        WebElement boton = moneda.equalsIgnoreCase("Pesos")
                ? btnPesos
                : btnDolares;
        waitElementDisplayed(boton);
        click(boton);
    }

    public void selectBtnCategoria() throws Exception {
        waitElementDisplayed(btnCategoria);
        click(btnCategoria);

    }

    public void seccionHabilitada() throws Exception {
        waitElementDisplayed(lblSeccionNoHabilitada);
        click(lblSeccionNoHabilitada);
    }

    public void btnIrAlInicio() throws Exception {
        waitElementDisplayed(btnIrAInicio);
        click(btnIrAInicio);
    }

    public void montoClickeableMenorMayor() throws Exception {
        doubleClick(dobleClickMonto);
    }

    public void monedaEnMonto() {
        assertListAmountsByCurrency(listaMontos, getText(pestañaActiva));
    }

    public void redireccionarAlInicio() throws Exception {
        click(botonInicio);
    }

    public void seleccionarTipoCuentaYValidarMensaje(String tipoCuenta, String texto) throws Exception {
        clickTagTitle("span",tipoCuenta);
        assertElementDisplayedByTextContainsTag("h5",texto);
    }

    public void irAOperacionesEnProceso() throws Exception {
        waitElementDisplayed(tabOperacionesProceso);
        click(tabOperacionesProceso);
    }
}
