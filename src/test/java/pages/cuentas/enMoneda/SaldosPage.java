package pages.cuentas.enMoneda;

import core.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import utils.fileTools.ExcelObject;
import utils.fileTools.ExcelReader;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.Duration;
import java.util.List;

import static utils.fileTools.ExcelReader.validateContentInExcel;

public class SaldosPage extends BasePage {

    @FindBy(xpath = "//div[text()='Consulta de saldos']/following-sibling::div/p[normalize-space(text()='Selecciona una cuenta para consultar.')]")
    public WebElement textoSeleccionaUnaCuentaParaConsultar;

    @FindBy(xpath = "//ds-button[@label='Consultar']/button")
    private WebElement btnConsultar;

    @FindBy(xpath = "//span[text()='Exportar Excel']/parent::button/..")
    private WebElement btnExportarExcel;

    @FindBy(xpath = "//p[normalize-space(text())='Saldo disponible']/parent::div[@class='col']/following-sibling::div/p")
    private WebElement colSaldoDisponible;

    @FindBy(xpath = "//p[normalize-space(text())='Saldo contable']/parent::div[@class='col']/following-sibling::div/p")
    private WebElement colSaldoContable;

    @FindBy(xpath = "//p[normalize-space(text())='Monto aprobado línea de sobregiro']/parent::div[@class='col']/following-sibling::div/p")
    private WebElement colMontoAprobadoLineaSG;

    @FindBy(xpath = "//p[normalize-space(text())='Monto utilizado línea de sobregiro']/parent::div[@class='col']/following-sibling::div/p")
    private WebElement colMontoUtilizadoLineaSG;

    @FindBy(xpath = "//p[normalize-space(text())='Monto disponible línea de sobregiro']/parent::div[@class='col']/following-sibling::div/p")
    private WebElement colMontoDisponibleLineaSG;

    @FindBy(xpath = "//p[normalize-space(text())='Monto máximo transferible vía LBTR']/parent::div[@class='col']/following-sibling::div/p")
    private WebElement colMontoMaxTransferibleLBRTR;

    @FindBy(xpath = "//p[normalize-space(text())='Retenciones último día']/parent::div[@class='col']/following-sibling::div/p")
    private WebElement colRetencionesUltimoDia;

    @FindBy(xpath = "//p[normalize-space(text())='Retenciones más días']/parent::div[@class='col']/following-sibling::div/p")
    private WebElement colRetencionesMasDias;

    @FindBy(xpath = "//p[normalize-space(text())='Fecha de vencimiento línea de sobregiro']/parent::div[@class='col']/following-sibling::div/p")
    private WebElement colFechaVencimientoLineaSG;

    @FindBy(xpath = "//div[text()='Resumen']")
    public WebElement divResumen;

    @FindBy(xpath = "//div[text()='Consulta de saldos']")
    public WebElement textoConsultaDeSaldos;

    @FindBy(xpath = "//span[text()='Imprimir']/parent::button")
    public WebElement btnImprimir;

    @FindBy(xpath = "//span[text()='Ir a inicio']/parent::button")
    public WebElement btnIrAInicio;

    @FindBy(xpath = "//div[text()='Consulta de saldos']")
    public WebElement divConsultaDeSaldos;

    @FindBy(xpath = "//p[normalize-space(text())='Selecciona una cuenta para consultar.']")
    public WebElement pSeleccionaUnaCuentaParaConsultar;

    @FindBy(xpath = "//div[contains(@class,'row')]//p[text()='Saldo']")
    public WebElement pSaldoTablaConsultaSaldos;

    @FindBy(xpath = "//div[contains(@class,'row')]//p[text()='Moneda']")
    public WebElement pMonedaTablaConsultaSaldos;

    @FindBy(xpath = "//div[contains(@class,'row')]//p[text()='Saldo contable']")
    public WebElement pSaldoContableTablaConsultaSaldos;

    @FindBy(xpath = "//div[contains(@class,'row')]//p[text()='Saldo disponible']")
    public WebElement pSaldoDisponnibleTablaConsultaSaldos;

    @FindBy(xpath = "//div[contains(@class,'row')]//p[text()='Monto aprobado línea de sobregiro']")
    public WebElement pMontoAprobadoLSTablaConsultaSaldos;

    @FindBy(xpath = "//div[contains(@class,'row')]//p[text()='Monto utilizado línea de sobregiro']")
    public WebElement pMontoUtilizadoLSTablaConsultaSaldos;

    @FindBy(xpath = "//div[contains(@class,'row')]//p[text()='Monto disponible línea de sobregiro']")
    public WebElement pMontoDisponibleLSTablaConsultaSaldos;

    @FindBy(xpath = "//div[contains(@class,'row')]//p[text()='Monto máximo transferible vía LBTR']")
    public WebElement pMontoMaximoTransLBRTTablaConsultaSaldos;

    @FindBy(xpath = "//div[contains(@class,'row')]//p[text()='Retenciones último día']")
    public WebElement pRetencionesUltimoDiaTablaConsultaSaldos;

    @FindBy(xpath = "//div[contains(@class,'row')]//p[text()='Retenciones más días']")
    public WebElement pRetencionesMasDiasTablaConsultaSaldos;

    @FindBy(xpath = "//div[contains(@class,'row')]//p[text()='Fecha de vencimiento línea de sobregiro']")
    public WebElement pFechaVencimientoLSTablaConsultaSaldos;

    @FindBy(xpath = "//span[text()='Cuenta']/ancestor::th")
    public WebElement thCuentaaSeleccionaUnaCuentaAConsultar;

    @FindBy(xpath = "//span[text()='Moneda']/ancestor::th")
    public WebElement thMonedaSeleccionaUnaCuentaAConsultar;

    @FindBy(xpath = "//span[text()='Saldo contable']/ancestor::th")
    public WebElement thSaldoContableSeleccionaUnaCuentaAConsultar;

    @FindBy(xpath = "//span[text()='Saldo disponible']/ancestor::th")
    public WebElement thSaldoDisponibleSeleccionaUnaCuentaAConsultar;

    @FindBy(xpath = "//div[text()='Resumen']")
    private WebElement ttlResumen;

    @FindBy(xpath = "//div[text()='Resumen']/..//div[@class=\"row\"]")
    private List<WebElement> listaResumenSaldos;

    private static final String XPATH_CUENTA = "//td[text()='%s']";
    private static final String  XPATH_RADIO = "//td[text()='%s']/parent::tr//input[@type='radio']";

    public void clickBtnExportarExcel() {
        String pathResumeBalance = Paths.get(System.getProperty("user.dir"), "target", "descargas", "Resume Balance.xlsx").toString();
        deleteFile(pathResumeBalance);
        waitElementIsVisible(btnExportarExcel);
        scrollDownElement(btnExportarExcel);
        click(btnExportarExcel);
        String pathDownloads = System.getProperty("user.dir").concat(File.separator).concat("target").concat(File.separator).concat("descargas");
        waitDownloadCompleteByName(Path.of(pathDownloads), "Resume Balance.xlsx", Duration.ofSeconds(30));
    }

    public void consultoSaldoCuenta(String cuenta) throws Exception {
        espera(Duration.ofSeconds(2));
        assertElementDisplayedByTextNormalizeTag("td",cuenta);
        clickRadioParentByText("td",cuenta);
        espera(Duration.ofSeconds(2));
        click(btnConsultar);
    }

    public void validoDatosDeExcelResumeBalanceContraResumenCuentaSaldo(String moneda) {
        String pathResumeBalance = Paths.get(System.getProperty("user.dir"), "target", "descargas", "Resume Balance.xlsx").toString();
        ExcelObject excelObjectMonto = new ExcelObject(pathResumeBalance, "Saldo Cuenta", 13, 21, 7);

        if ("CLP".equalsIgnoreCase(moneda)) {
            validateContentInExcel(excelObjectMonto, colSaldoContable.getText());
        }

        String prefijoMoneda = moneda + " ";
        List<String> valoresMonetarios = List.of(
                colSaldoContable.getText(),
                colSaldoDisponible.getText(),
                colMontoAprobadoLineaSG.getText(),
                colMontoUtilizadoLineaSG.getText(),
                colMontoDisponibleLineaSG.getText(),
                colRetencionesUltimoDia.getText(),
                colRetencionesMasDias.getText()
        );

        valoresMonetarios.forEach(valor -> validateContentInExcel(excelObjectMonto, valor.replace(prefijoMoneda, "")));
        validateContentInExcel(excelObjectMonto, colFechaVencimientoLineaSG.getText());
        deleteFile(pathResumeBalance);
    }

    public void validoPantallaConsultaSaldos()  {
        assertElementsDisplayed(textoConsultaDeSaldos, btnIrAInicio, textoConsultaDeSaldos, divResumen, btnExportarExcel, btnImprimir);
        assertElementsDisplayed(pSaldoTablaConsultaSaldos,pMonedaTablaConsultaSaldos, pSaldoContableTablaConsultaSaldos, pSaldoDisponnibleTablaConsultaSaldos, pMontoAprobadoLSTablaConsultaSaldos, pMontoUtilizadoLSTablaConsultaSaldos, pMontoDisponibleLSTablaConsultaSaldos, pMontoMaximoTransLBRTTablaConsultaSaldos, pRetencionesUltimoDiaTablaConsultaSaldos, pRetencionesMasDiasTablaConsultaSaldos, pFechaVencimientoLSTablaConsultaSaldos);
    }

    public void validoPantallaSeleccionaUnaCuentaAConsultar(){
        assertElementsDisplayed(textoSeleccionaUnaCuentaParaConsultar, divConsultaDeSaldos, pSeleccionaUnaCuentaParaConsultar);
        assertElementsDisplayed(thCuentaaSeleccionaUnaCuentaAConsultar, thSaldoDisponibleSeleccionaUnaCuentaAConsultar, thSaldoContableSeleccionaUnaCuentaAConsultar, thMonedaSeleccionaUnaCuentaAConsultar, thMonedaSeleccionaUnaCuentaAConsultar);
        assertElementDisplayed(btnConsultar);

    }

    public void validoSaldosDesplegados() throws Exception {
        assertTrue(waitElementIsVisible(ttlResumen),"No se visualiza titulo Resumen");
        espera(Duration.ofSeconds(10));
        assertListNotEmpty(listaResumenSaldos);
    }

}