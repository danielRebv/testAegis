package pages.gestion_documentos.historial_operaciones;

import core.BasePage;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import utils.fileTools.PDFBox;

import java.time.Duration;
import java.util.List;

public class ConsultarPage extends BasePage {

    @FindBy(xpath = "//div[contains(@class,'mat-form-field-infix')]")
    private WebElement datePicker;

    @FindBy(xpath = "//span[@class='currentMonth']")
    private WebElement btnMesActual;

    @FindBy(xpath = "//li[contains(@class,'w-auto droplist-li')]")
    private List<WebElement> listaMeses;

    @FindBy(xpath = "//td[@role='gridcell']//div[contains(@class,'mat-focus-indicator')]")
    private List<WebElement> listaFechas;

    @FindBy(xpath = "//span[text()='Buscar']")
    private WebElement btnBuscar;

    @FindBy(xpath = "//tbody[@class='table-body']//tr[contains(@class,'ng-star-inserted')]//svg-icon")
    private List<WebElement> listaMovimientos;

    @FindBy(xpath = "//div[@class='operation-section']//h6[text()='Datos de la operación']")
    private WebElement seccionDatosOperacion;

    @FindBy(xpath = "//span[text()='Descargar comprobante']")
    private WebElement btnDescargarComprobanteDetalle;

    @FindBy(xpath = "//div[@class='transfer-section']//h6[text()='Seguimiento de la operación']")
    private WebElement seccionSeguimientoOperacion;

    @FindBy(xpath = "//div[text()='Información adicional']")
    private WebElement seccionInformacionAdicional;

    @FindBy(xpath = "//div[text()='Datos del beneficiario']")
    private WebElement seccionDatosBeneficiario;

    @FindBy(xpath = "//div[text()='Desde que cuenta']")
    private WebElement seccionCuentaEmisora;

    @FindBy(xpath = "//div[text()='Estado:']")
    private WebElement lblEstado;

    @FindBy(xpath = "//span[text()='Descargar historial']")
    private WebElement btnDescargarHistorial;

    @FindBy(xpath = "//span[@class='value list__align-content--right']//span[1]")
    private List<WebElement> listaDatosDetalle;

    public void seleccionoFechaDesdeHasta(String fechaDesde, String fechaHasta) throws Exception {
        click(datePicker);
        click(btnMesActual);
        clickElementInListByText(listaMeses,fechaDesde);
        clickElementInListByText(listaFechas,"1");
        click(btnMesActual);
        clickElementInListByText(listaMeses,fechaHasta);
        clickElementInListByText(listaFechas,"1");
        click(btnBuscar);
    }

    public void validoDetalleDocuemento() throws Exception {
        clickJs(listaMovimientos.get(0));
        waitElementDisplayed(seccionDatosOperacion);
        waitElementDisplayed(seccionSeguimientoOperacion);
        waitElementDisplayed(seccionDatosBeneficiario);
        waitElementDisplayed(seccionCuentaEmisora);
        waitElementDisplayed(seccionInformacionAdicional);
        waitElementDisplayed(lblEstado);
        waitElementDisplayed(btnDescargarComprobanteDetalle);
    }

}
