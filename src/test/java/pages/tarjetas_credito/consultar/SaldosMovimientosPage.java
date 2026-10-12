package pages.tarjetas_credito.consultar;

import core.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.time.Duration;
import java.util.List;

public class SaldosMovimientosPage extends BasePage {

    @FindBy(xpath = "ds-skeleton")
    private WebElement indicadorCarga;

    @FindBy(xpath = "//img[@class=\"flip\"]")
    private WebElement menuAbierto;

    @FindBy(xpath = "//h5[text()='Saldos y movimientos de Tarjeta de Crédito']")
    private WebElement ttlSaldosMovimientos;

    @FindBy(xpath = "//h6[text()='Elige una tarjeta']")
    private WebElement ttlEligeTarjeta;

    @FindBy(xpath = "//div[@class='ds-selector selected']")
    private WebElement slcTarjetasCredito;

    @FindBy(xpath = "//p[text()='Activa']")
    private List<WebElement> listaSlcTCActivas;

    @FindBy(xpath = "//p[text()='Bloqueada']")
    private List<WebElement> listaSlcTCBloqueadas;

    @FindBy(xpath = "//div[contains(@class,'category-icon-cards')]/ancestor::div[contains(@class,'tab-name')]")
    private List<WebElement> listaVerticalTC;

    @FindBy(xpath = "//ds-status//p[contains(@class,'caption')]")
    private WebElement estadoTarjetaCredito;

    @FindBy(xpath = "//li[@class='li-card ng-star-inserted']")
    private List<WebElement> listaTarjetasCredito;

    @FindBy(xpath = "//ds-dropdown[@type='card-list']//li")
    private List<WebElement> ListddltarjetasCredito2;

    @FindBy(xpath = "//ds-response-message//h5")
    private WebElement mensajeTarjetaCredito;

    @FindBy(xpath = "//lib-card-transactions")
    private WebElement seccionTransaccionesTarjeta;

    @FindBy(xpath = "(//lib-card-balance[@currencycode=\"CLP\"]//h5[contains(text(),'$')])[1]")
    private WebElement valorCupoUtilizadoNacional;

    @FindBy(xpath = "(//lib-card-balance[@currencycode=\"CLP\"]//h5[contains(text(),'$')])[2]")
    private WebElement valorCupoDisponibleNacional;

    @FindBy(xpath = "(//lib-card-balance[@currencycode=\"USD\"]//h5[contains(text(),'$')])[1]")
    private WebElement valorCupoUtilizadoInternacional;

    @FindBy(xpath = "(//lib-card-balance[@currencycode=\"USD\"]//h5[contains(text(),'$')])[2]")
    private WebElement valorCupoDisponibleInternacional;

    @FindBy(xpath = "//h5[@class='bold']")
    private WebElement mensajeMovimientoTarjetaCredito;

    @FindBy(xpath = "//div[text()='Periodo de facturación: ']")
    private List<WebElement> listaPeriodosFacturacion;

    @FindBy(xpath = "//p[contains(normalize-space(),'Total cargos')]/following::span[contains(@class,'subheading')][1]")
    private WebElement lblTotalCargos;

    @FindBy(xpath = "//p[contains(normalize-space(),'Total abonos')]/following::span[contains(@class,'subheading')][1]")
    private WebElement lblTotalAbonos;

    @FindBy(xpath = "//span[text()='Monto']/..//svg-icon")
    private WebElement btnOrdenMonto;

    @FindBy(xpath = "//tbody//span[contains(text(),'$')]")
    private List<WebElement> listaMontosMovimientos;

    @FindBy(xpath = "//span[text()='Fecha']/..//svg-icon")
    private WebElement btnOrdenFecha;

    @FindBy(xpath = "//tbody//td[1]")
    private List<WebElement> listaFechaMovimientos;

    @FindBy(xpath = "//span[text()='Tipo']/..//svg-icon")
    private WebElement btnFiltroTipoMovimiento;

    @FindBy(xpath = "//input[@id='Abonos']/..//span[@class=\"customCheck\"]")
    private WebElement checkAbonos;

    @FindBy(xpath = "//input[@id='Cargos']/..//span[@class=\"customCheck\"]")
    private WebElement checkCargos;

    @FindBy(xpath = "//div[text()=' Aplicar filtros ']")
    private WebElement btnAplicarFiltros;

    @FindBy(xpath = "//div[contains(@class,'mode-investment-transaction')]//span")
    private List<WebElement> listaTipoMovimientos;

    @FindBy(id = "searchInput")
    private WebElement inputBuscar;

    @FindBy(xpath = "//tbody//td[3]")
    private List<WebElement> listaDescipcion;

    @FindBy(xpath = "//span[text()='Descargar movimientos']/ancestor::button")
    private WebElement btnDescargarMovimientos;

    public void validarPantallaEstadoCuentaInternacional() {
        waitForLoaderToDisappear(indicadorCarga, 15);
        if (isVisible(menuAbierto, 1)) {
            click(menuAbierto);
        }
        espera(Duration.ofSeconds(1));
        assertElementsDisplayed(ttlSaldosMovimientos);
    }

    public void validarRespuestaAcceso(String encabezadoEsperado) {
        assertElementDisplayed(ttlSaldosMovimientos);
        assertElementTextEquals(ttlSaldosMovimientos, encabezadoEsperado);
    }

    public void seleccionarTarjetaCredito(String numeroTarjeta) {
        assertElementDisplayed(slcTarjetasCredito);
        click(slcTarjetasCredito);
        espera(Duration.ofSeconds(2));
        click(driver.findElement(By.xpath(String.format("//li//p[contains(text(),'%s')]", numeroTarjeta))));
        espera(Duration.ofSeconds(2));
    }

    public void seleccionarPrimeraTCActiva() {
        if (isVisible(slcTarjetasCredito, 2)) {
            click(slcTarjetasCredito);
            assertListNotEmpty(listaSlcTCActivas, "No existen tarjetas de crédito bloqueadas");
            click(listaSlcTCActivas.getFirst());
            return;
        }
        assertListNotEmpty(listaVerticalTC, "No se visualizan tarjetas de crédito");
        for (int i = 0; i < listaVerticalTC.size(); i++) {
            click(listaVerticalTC.get(i));
            if (getText(estadoTarjetaCredito).equalsIgnoreCase("activa")) {
                logInfo("Tarjeta activa encontrada en posición: " + i);
                return;
            }
        }
        failTest("No se encontraron tarjetas activas en la lista");
    }

    public void seleccionarPrimeraTCBloqueada() {
        if (isVisible(slcTarjetasCredito, 2)) {
            click(slcTarjetasCredito);
            assertListNotEmpty(listaSlcTCBloqueadas, "No existen tarjetas de crédito bloqueadas");
            click(listaSlcTCBloqueadas.getFirst());
            return;
        }
        assertListNotEmpty(listaVerticalTC, "No se visualizan tarjetas de crédito");
        for (int i = 0; i < listaVerticalTC.size(); i++) {
            click(listaVerticalTC.get(i));
            if (getText(estadoTarjetaCredito).equalsIgnoreCase("bloqueada")) {
                logInfo("Tarjeta bloqueada encontrada en posición: " + i);
                return;
            }
        }
        failTest("No se encontraron tarjetas bloqueadas en la lista");
    }

    public void validacionCantidadTarjetasDesplegadas() {
        click(slcTarjetasCredito);
        assertListElementsSizeGreaterOrEqual(listaTarjetasCredito,
                4, "Lista de tarjetas menor a 4");
    }

    public void validacionTarjetaBloqueadaDdlTarjetas() {
        assertElementTextEqualsIgnoreCase(estadoTarjetaCredito, "Bloqueada");
        espera(Duration.ofSeconds(2));
    }

    public void validarMsjTarjetaCredito(String mensaje) {
        assertElementTextContains(mensajeTarjetaCredito, mensaje);
        scrollDownElement(mensajeTarjetaCredito);
    }

    public void seleccionarTabTransacciones(String tipoTransaccion) {
        assertElementDisplayed(seccionTransaccionesTarjeta);
        scrollCenterElement(seccionTransaccionesTarjeta);
        clickTagNormalizeSpace("span", tipoTransaccion);
        espera(Duration.ofSeconds(2));
    }

    public void seleccionarTabMovimientos(String tipoMovimiento) {
        assertElementDisplayed(seccionTransaccionesTarjeta);
        scrollDownElement(seccionTransaccionesTarjeta);
        clickTagNormalizeSpace("span", "Movimientos " + tipoMovimiento.toLowerCase());
        espera(Duration.ofSeconds(2));
    }

    public void validacionSaldosTarjeta() {
        assertElementsDisplayed(valorCupoUtilizadoNacional, valorCupoDisponibleNacional,
                valorCupoUtilizadoInternacional, valorCupoDisponibleInternacional);
        scrollCenterElement(valorCupoUtilizadoNacional);
    }


    public void validoAbonosCargosEnMovimientos() {
        if (isVisible(listaPeriodosFacturacion.getFirst(), 2)) {
            click(listaPeriodosFacturacion.getFirst());
        }
        assertElementDisplayed(lblTotalAbonos);
        scrollDownElement(lblTotalAbonos);
        assertElementDisplayed(lblTotalCargos);
    }

    public void validarOrdenMovimientosMontoAsc() {
        click(btnOrdenMonto);
        espera(Duration.ofSeconds(2));
        assertAmountListSorted(false, listaMontosMovimientos);
    }

    public void validarOrdenMovimientosFechaAsc() {
        clickJs(btnOrdenFecha);
        espera(Duration.ofSeconds(2));
        assertAbbreviatedMonthDateListSorted(true, listaFechaMovimientos);
    }

    public void validarFiltroPorTipoMovimiento(String tipoMovimiento) {
        click(btnFiltroTipoMovimiento);
        switch (tipoMovimiento.toLowerCase()) {
            case "abonos":
                click(checkAbonos);
                break;
            case "cargos":
                click(checkCargos);
                break;
            default:
                failTest("No se encuentra opción, revisar");
        }
        click(btnAplicarFiltros);
        assertAllElementsTextEquals(listaTipoMovimientos, tipoMovimiento);
    }

    public void validarMovimientoBuscado(String descripcion) {
        write(inputBuscar, descripcion);
        assertAllElementsTextContainsIgnoreCase(listaDescipcion, descripcion);
    }

    public void validarDescargarPdfMovimientos() {
        click(btnDescargarMovimientos);
        assertFileDownloadContains("Movimientos facturados Nacional");
    }


}
