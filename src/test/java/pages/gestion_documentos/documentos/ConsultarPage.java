package pages.gestion_documentos.documentos;

import core.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import utils.fileTools.PDFBox;

import java.io.File;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public class ConsultarPage extends BasePage {


    @FindBy(xpath = "//tbody[@class='table-body']//tr[contains(@class,'ng-star-inserted')]")
    private List<WebElement> listaMovimientos;

    @FindBy(xpath = "//span[text()='Estado']//following-sibling::svg-icon")
    private WebElement btnFiltroEstado;

    @FindBy(xpath = "//label[@title='En proceso']")
    private WebElement optFiltroEnProceso;

    @FindBy(xpath = "//label[@title='Con error']")
    private WebElement optFiltroConError;

    @FindBy(xpath = "//div[contains(text(),'Aplicar filtros')]")
    private WebElement btnAplicarFiltros;

    @FindBy(xpath = "//p[@class='error-title']")
    private WebElement msjErrorDocumentos;

    @FindBy(xpath = "//tbody[@class='table-body']//div[contains(@class,'status')]//span[2]")
    private List<WebElement> listEstadosDocumentos;

    @FindBy(xpath = "//span[text()='Siguiente']//ancestor::button")
    private WebElement btnSiguiente;

    @FindBy(xpath = "//ds-button[contains(@class,'page-number')]")
    private List<WebElement> listaNroPagina;

    @FindBy(xpath = "//ds-button[contains(@class,'page-number') and contains(@class,'active')]//span")
    private WebElement btnNroPaginaActual;

    @FindBy(xpath = "//span[text()='Estado']")
    private WebElement titleEstado;

    @FindBy(xpath = "//h1[normalize-space(text()='Documentos')]")
    private WebElement titleDocumentos;

    @FindBy(xpath = "//input[@id='mat-date-range-input-0']")
    private WebElement inputFecha;

    @FindBy(xpath = "//input[@id='searchInput']")
    private WebElement inputBusqueda;

    @FindBy(xpath = "//div[contains(@class,'mat-calendar-body-cell-content')]")
    private List<WebElement> listaFechas;

    @FindBy(xpath = "//svg-icon[@iconname='save-alt']")
    private WebElement btnDescargarArchivo;

    @FindBy(xpath = "//svg-icon[@iconname='visibility']")
    private WebElement btnVisibilizarPdf;

    @FindBy(xpath = "//svg-icon[@iconname='unfold-more']")
    private WebElement btnOrdenarFecha;

    @FindBy(xpath = "//div[@class='dialog-header-title']//h6")
    private WebElement titlePdfViewer;

    @FindBy(xpath = "//div[@class='pdfViewer']")
    private WebElement formPdfViewer;

    @FindBy(xpath = "//tbody[@class='table-body']//td[1]")
    private List<WebElement> listaNombreDocumento;

    @FindBy(xpath = "//tbody[@class='table-body']//td[2]")
    private List<WebElement> listaFormato;

    @FindBy(xpath = "//tbody[@class='table-body']//td[3]")
    private List<WebElement> listFechas;

    public void validarCantidadRegistros(String cantidadEsperada) {
        assertElementsListDisplayed(listaMovimientos);
        scrollDownElement(listaMovimientos.getLast());
        assertIntEquals(getInt(cantidadEsperada), listaMovimientos.size());
        scrollDownActions(5);
    }

    public void seleccionoFiltro(String filtro) {
        if(filtro.equals("En proceso")){
            click(btnFiltroEstado);
            click(optFiltroEnProceso);
        }else if(filtro.equals("Con error")){
            click(btnFiltroEstado);
            click(optFiltroConError);
        }
        click(btnAplicarFiltros);
    }

    public void validoDocumentosSinResultado(String mensaje) {
        assertElementTextEquals(msjErrorDocumentos,mensaje);
    }

    public void validoResultadosFiltro(String filtro) throws Exception {
        waitElementDisplayed(btnSiguiente);
        assertListNotEmpty(listEstadosDocumentos);
        assertListContainsWithPages(listEstadosDocumentos,listaNroPagina.size(),btnSiguiente,filtro);
    }

    public void validoPaginaActual(String actual) throws Exception {
        waitElementDisplayed(titleEstado);
        assertElementTextEquals(btnNroPaginaActual,actual);
    }

    public void validoSeccionDocumentos() throws Exception {
        waitElementDisplayed(titleDocumentos);
        waitElementDisplayed(inputFecha);
        waitElementDisplayed(inputBusqueda);
        assertListNotEmpty(listaMovimientos);
        assertElementDisplayed(btnDescargarArchivo);
    }

    public void seleccionoFechaInvalida() throws Exception {
        click(inputFecha);
        doubleClick(listaFechas.get(0));
        clickTagNormalizeSpaceAncestor("div","Buscar","button");
    }

    public void realizoBusqueda(String busqueda) throws Exception {
        writeAndSendEnter(inputBusqueda,busqueda);
    }

    public void validoVisualizacionPdf() throws Exception {
        waitElementDisplayed(btnVisibilizarPdf);
        assertElementTextEquals(listaFormato.get(0),"PDF");
        click(btnVisibilizarPdf);
        assertElementTextEquals(titlePdfViewer,getText(listaNombreDocumento.get(0)));
        assertElementDisplayed(formPdfViewer);
    }

    public void ordenoFormatoDescendente() throws Exception {
        clickJs(btnOrdenarFecha);
        clickJs(btnOrdenarFecha);
    }

    public void validoDescargaPdf(String tipoArchivo) throws Exception {
        if(tipoArchivo.equals("excel")){
            tipoArchivo = "xlsx";
        }else if(tipoArchivo.equals("pdf")){
            waitElementDisplayed(btnVisibilizarPdf);
        }
        waitElementDisplayed(btnDescargarArchivo);
        click(btnDescargarArchivo);
        DateTimeFormatter inputFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy - HH:mm 'h'");
        DateTimeFormatter outputFormatter = DateTimeFormatter.ofPattern("yyyyMMdd");
        LocalDateTime dateTime = LocalDateTime.parse(getText(listFechas.get(0)), inputFormatter);
        String fecha = dateTime.format(outputFormatter);
        String nroDocumento = getElementNumber(listaNombreDocumento.get(0));
        String nombreArchivo = String.format("%s_%s_CartolaProvisoria",fecha,nroDocumento);
        assertFileDownloadContains(nombreArchivo);
        assertFileDownloadContains(tipoArchivo);
    }
}
