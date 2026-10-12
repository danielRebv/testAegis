package pages.cuentas.lineaDeCredito;

import core.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import utils.fileTools.PDFBox;

import java.io.File;
import java.time.Duration;
import java.util.Arrays;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public class CartolaProvisoriaPage extends BasePage {

    @FindBy(xpath = "//tbody[contains(@class,'table-body')]")
    private WebElement cuerpoGrilla;

    @FindBy(xpath = "//p[contains(@class,'balance-description')]")
    private List<WebElement> labelsResumen;

    @FindBy(xpath = "//div[@class='loc-dropdown-accounts']//ds-dropdown")
    private WebElement slcLineaCredito;

    @FindBy(xpath = "//div[contains(@class,'directionRow')]//span")
    private List<WebElement> optionsList;

    @FindBy(xpath = "//span[text()='Anterior']//ancestor::button")
    private WebElement btnAnterior;

    @FindBy(xpath = "//span[text()='Siguiente']//ancestor::button")
    private WebElement btnSiguiente;

    @FindBy(xpath = "//ds-button[contains(@class,'page-number') and contains(@class,'active')]//span")
    private WebElement btnNroPaginaActual;

    @FindBy(xpath = "//tbody[contains(@class,'table-body')]/tr/td[last()]//span[contains(@class,'balance-amount')]")
    private List<WebElement> saldosUltimaColumna;
    @FindBy(xpath = "//p[text()='Filas por página']//following-sibling::ds-dropdown//span[contains(@class,'selected')]")
    private WebElement optionFilaActual;

    @FindBy(xpath = "//div[@class='loc-dropdown-accounts']//div[@class='top-label selected' and text()=' Línea de crédito ']")
    private WebElement lblTituloSlcLineaCredito;

    @FindBy(xpath = "//div[@class='loc-dropdown-accounts']//span[contains(@class,'selected')]")
    private WebElement nroLineaCreditoSeleccionada;

    @FindBy(xpath = "//app-download-progress//h1[@class='modal-title' and text()=' El archivo de cartola se está preparando ']")
    private WebElement titleModalPrepararArchivoDescarga;

    @FindBy(xpath = "//ds-button[@class='download-button']")
    private WebElement btnOpcionesDescarga;

    @FindBy(xpath = "//p[text()='Imprimir pantalla']")
    private WebElement btnImprimir;

    @FindBy(xpath = "//p[text()='Descargar en PDF']")
    private WebElement btnDescargarPdf;

    @FindBy(xpath = "//p[text()='Descargar en Excel']")
    private WebElement btnDescargarExcel;

    @FindBy(xpath = "//span[@class='ds-tooltip']")
    private WebElement tooltipInformacion;

    @FindBy(xpath = "//p[contains(text(),'Total abonos')]//svg-icon")
    private WebElement btnInfoTotalAbonos;

    @FindBy(xpath = "//p[contains(text(),'Total cargos')]//svg-icon")
    private WebElement btnInfoTotalCargos;

    @FindBy(xpath = "//p[contains(text(),'Monto aprobado')]//svg-icon")
    private WebElement btnInfoMontoAprobado;

    @FindBy(xpath = "//p[contains(text(),'Saldo inicial')]//svg-icon")
    private WebElement btnInfoSaldoInicial;

    @FindBy(xpath = "//p[contains(text(),'Monto utilizado')]//svg-icon")
    private WebElement btnInfoMontoUtilizado;

    @FindBy(xpath = "//p[contains(text(),'Total abonos')]//following-sibling::p[contains(@class,'balance-data')]")
    private WebElement lblTotalAbonos;

    @FindBy(xpath = "//p[contains(text(),'Total cargos')]//following-sibling::p[contains(@class,'balance-data')]")
    private WebElement lblTotalCargos;

    @FindBy(xpath = "//p[contains(text(),'Monto aprobado')]//following-sibling::p[contains(@class,'balance-data')]")
    private WebElement lblMontoAprobado;

    @FindBy(xpath = "//p[contains(text(),'Saldo inicial')]//following-sibling::p[contains(@class,'balance-data')]")
    private WebElement lblSaldoInicial;

    @FindBy(xpath = "//p[contains(text(),'Monto utilizado')]//following-sibling::p[contains(@class,'balance-data')]")
    private WebElement lblMontoUtilizado;

    @FindBy(xpath = "//p[contains(text(),'Desde')]//following-sibling::p[contains(@class,'balance-data')]")
    private WebElement lblFechaDesde;

    @FindBy(xpath = "//p[contains(text(),'Hasta')]//following-sibling::p[contains(@class,'balance-data')]")
    private WebElement lblFechaHasta;

    @FindBy(xpath = "//div[contains(@class,'movements-table-wrapper')]//td[1]")
    private List<WebElement> listFechaMovimientos;

    @FindBy(xpath = "//span[contains(@class,'balance-amount')]")
    private WebElement balances;

    public List<WebElement> obtenerFilasMovimientos() {
        return cuerpoGrilla.findElements(By.tagName("tr"));
    }

    public void validarMovimientosCargados() {
        assertListNotEmpty(obtenerFilasMovimientos());
    }

    public void validarSaldoEnUltimaColumna() {
        List<WebElement> filas = obtenerFilasMovimientos();
        for (WebElement fila : filas) {
            List<WebElement> columnas = fila.findElements(By.tagName("td"));
            WebElement ultima = columnas.get(columnas.size() - 1);

            if (ultima.findElements((By) balances).isEmpty()) {
                throw new AssertionError("El saldo no está en la última columna");
            }
        }
    }

    public void validarResumenCampos(String campos) {
        List<String> esperados = Arrays.stream(campos.split(","))
                .map(String::trim)
                .toList();

        List<String> actuales = labelsResumen.stream()
                .map(elemento -> elemento.getText().trim())
                .toList();

        assertListContainedInAnother(esperados, actuales);
    }

    public void validoBtnPaginaAnteriorDeshabilitado() throws Exception {
        waitElementDisplayed(btnAnterior);
        assertElementAttributeContains(btnSiguiente,"disabled","true");
    }

    public void validoBtnPaginaSiguienteDeshabilitado() {
        assertElementAttributeContains(btnSiguiente,"disabled","true");
    }

    public void validoPaginaActual(String actual) throws Exception {
        assertElementTextEquals(btnNroPaginaActual,actual);
    }

    public void seleccionoPaginaActual() throws Exception {
        click(btnNroPaginaActual);
    }

    public void realizoDobleClickPaginaActual() throws Exception {
        doubleClick(btnNroPaginaActual);
    }

    public void seleccionoLineaCredito(String linea) throws Exception {
        click(slcLineaCredito);
        clickElementInListByText(optionsList,linea);
    }

    public void seleccionoPaginaSiguiente() throws Exception {
        click(btnSiguiente);
    }

    public void seleccionoPaginaAnterior() throws Exception {
        click(btnAnterior);
    }

    public void validoFilasActual(String filas) throws Exception {
        assertElementDisplayed(optionFilaActual);
        assertElementTextEquals(optionFilaActual,filas,"La cantidad de filas actual no es la esperada");
    }

    public void validoLineaCreditoVigenteFormato(String linea) throws Exception {
        assertElementDisplayed(lblTituloSlcLineaCredito);
        assertElementTextContains(nroLineaCreditoSeleccionada,"N°");
        assertElementTextContains(nroLineaCreditoSeleccionada,linea);
    }

    public void validoCierreDropdownLineaCredito() throws Exception {
        assertTrue(elementNotDisplayed(optionsList.get(0)),"El dropdown de lineas de credito no se cerro correctamente");
    }

    public void validoOrdenLineasCredito() throws Exception {
        click(slcLineaCredito);
        assertNumericListSorted(true,optionsList);
        click(slcLineaCredito);
    }

    public void descargarArchivo(String archivo) throws Exception {
        waitElementDisplayed(btnSiguiente);
        click(btnOpcionesDescarga);
        if(archivo.equals("pdf")){
            click(btnDescargarPdf);
        }else if(archivo.equals("xlsx")){
            click(btnDescargarExcel);
        }

    }

    public void validoModalPrepararArchivoDescarga() throws Exception {
        assertTrue(waitElementDisplayed(titleModalPrepararArchivoDescarga),"El modal de preparacion archivo de descarga no aparece correctamente");
    }

    public void validoTooltipsResumen() throws Exception {
        hoverToElement(btnInfoTotalAbonos);
        assertElementTextEquals(tooltipInformacion,"Es la suma de los montos que ingresaron a la cuenta durante el periodo.");
        hoverToElement(btnInfoTotalCargos);
        assertElementTextEquals(tooltipInformacion,"Es la suma de los montos que egresaron de la cuenta durante el periodo.");
        hoverToElement(btnInfoMontoAprobado);
        assertElementTextEquals(tooltipInformacion,"Es el monto total autorizado para la línea de crédito.");
        hoverToElement(btnInfoMontoUtilizado);
        assertElementTextEquals(tooltipInformacion,"Es el monto utilizado de la línea de crédito a la fecha.");
        hoverToElement(btnInfoSaldoInicial);
        assertElementTextEquals(tooltipInformacion,"Es el saldo de la línea de crédito al inicio del período de la cartola, que corresponde al monto utilizado hasta la fecha.");
    }

    public void validoArchivoDescargado(String tipoArchivo) throws Exception {
        String fechaActual = getCurrentDateFormatted("yyyyMMdd");
        String lineaCreditoActual = getText(nroLineaCreditoSeleccionada).replaceAll("\\D+", "");
        String nombreArchivo = String.format("%s_%s_CartolaProvisoria.%s",fechaActual,lineaCreditoActual,tipoArchivo);
        assertFileDownloadContains(nombreArchivo);
    }

    public void validoFormatoSaldos() throws Exception {
        Pattern montoPattern = Pattern.compile("^CLP\\s\\d{1,3}(?:\\.\\d{3})*$");
        assertTrue(montoPattern.matcher(getText(lblTotalCargos)).matches(),"El total cargo no se muestra con el formato correspondiente");
        assertTrue(montoPattern.matcher(getText(lblTotalAbonos)).matches(),"El total abono no se muestra con el formato correspondiente");
        assertTrue(montoPattern.matcher(getText(lblMontoAprobado)).matches(),"El monto aprobado no se muestra con el formato correspondiente");
        assertTrue(montoPattern.matcher(getText(lblMontoUtilizado)).matches(),"El monto utilizado no se muestra con el formato correspondiente");
        assertTrue(montoPattern.matcher(getText(lblSaldoInicial)).matches(),"El saldo inicial no se muestra con el formato correspondiente");
        guardoValoresSaldos();
    }

    public void validoContenidoArchivoDescargado(String tipoArchivo) throws Exception {
        if(tipoArchivo.equals("pdf")){
            validoTextoPdfDescargado("Monto utilizado");
            validoTextoPdfDescargado("Monto aprobado");
            validoTextoPdfDescargado("Saldo inicial");
            validoTextoPdfDescargado("Total cargos");
            validoTextoPdfDescargado("Total abonos");
        }else if(tipoArchivo.equals("xlsx")){
            String pathDownloads = System.getProperty("user.dir").concat(File.separator).concat("target").concat(File.separator).concat("descargas");
            File archivo = PDFBox.esperarUltimoArchivoPDF(pathDownloads);
            assertTrue(existsTextInExcelColumn(archivo, "SALDO INICIAL", 4));
            assertTrue(existsTextInExcelColumn(archivo,"TOTAL ABONOS",5));
            assertTrue(existsTextInExcelColumn(archivo,"TOTAL CARGOS",4));
            assertTrue(existsTextInExcelColumn(archivo,"MONTO APROBADO",3));
        }
    }

    public void validoFormatoFechas() throws Exception {
        String format = "d MMMM yyyy";
        assertTrue(isDateFormatted(getText(lblFechaDesde),format));
        assertTrue(isDateFormatted(getText(lblFechaHasta),format));
    }

    public void validarOrdenFechas() throws Exception {
        assertDateListSortedWithPattern(false,listFechaMovimientos,"d MMM yyyy");
    }

    public void guardoValoresSaldos() throws Exception {
        storedListString.add(getText(lblTotalCargos));
        storedListString.add(getText(lblTotalAbonos));
        storedListString.add(getText(lblMontoAprobado));
        storedListString.add(getText(lblMontoUtilizado));
        storedListString.add(getText(lblSaldoInicial));
    }

    public void validoConsistenciaSaldos() throws Exception {
        assertTextEquals(storedListString.get(0),getText(lblTotalCargos),"El total cargos cambio y su data no fue consistente");
        assertTextEquals(storedListString.get(1),getText(lblTotalAbonos),"El total abonos cambio y su data no fue consistente");
        assertTextEquals(storedListString.get(2),getText(lblMontoAprobado),"El monto aprobado cambio y su data no fue consistente");
        assertTextEquals(storedListString.get(3),getText(lblMontoUtilizado),"El monto utilizado cambio y su data no fue consistente");
        assertTextEquals(storedListString.get(4),getText(lblSaldoInicial),"El saldo inicial cambio y su data no fue consistente");
    }

    public void validoRangoFechas() throws Exception {
        String primerDiaMes = LocalDate.now().withDayOfMonth(1).format(DateTimeFormatter.ofPattern("d MMMM yyyy", new Locale("es", "ES")));;
        String fechaActual = getCurrentDateFormatted("d MMMM yyyy");
        assertTextEquals(primerDiaMes,getText(lblFechaDesde));
        assertTextEquals(fechaActual,getText(lblFechaHasta));
    }



}
