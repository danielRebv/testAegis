package pages.tarjetas_credito.consultar;

import core.BasePage;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

public class EstadoCuentaNacionalPage extends BasePage {

    @FindBy(xpath = "//img[@class=\"flip\"]")
    private WebElement menuAbierto;

    @FindBy(xpath = "//h5[text()='Estados de cuenta']")
    private WebElement ttlEstadoCuenta;

    @FindBy(xpath = "//h6[text()='Elige un estado de cuenta']")
    private WebElement ttlEligeEstadoCuenta;

    @FindBy(xpath = "//div[@class=\"segmented-control-box\"]//span[@class='active']")
    private WebElement pestanaActiva;

    @FindBy(xpath = "//button[normalize-space(.)='Abrir']")
    private List<WebElement> listaBtnAbrir;

    @FindBy(xpath = "//svg-icon[contains(@class,'action-download')]")
    private List<WebElement> listaBtnDescargar;

    @FindBy(xpath = "//div[contains(@class,'response-message-container')]//h5")
    private WebElement lblMsjEstadoCuenta;


    public void validarPantallaEstadoCuentaNacional() {
        assertElementDisplayed(ttlEstadoCuenta);
        if (isVisible(menuAbierto,1)){
            click(menuAbierto);
        }
        assertElementDisplayed(ttlEligeEstadoCuenta);
        clickTagNormalizeSpace("div","Nacional");
        assertElementTextEquals(pestanaActiva,"Nacional");
    }

    public void visualizarUltimoEstadoCuentaNacional() {
        assertListNotEmpty(listaBtnAbrir);
        click(listaBtnAbrir.getFirst());
        switchToNewWindow();
        assertCurrentUrlContainsBlob();
        closeCurrentTabAndReturnToFirst();
    }

    public void descargarUltimoEstadoCuentaNacional() {
        if (isVisible(menuAbierto,1)){
            click(menuAbierto);
        }
        assertListNotEmpty(listaBtnDescargar);
        click(listaBtnDescargar.getFirst());
        assertFileDownloadContains("Estado de Cuenta Nacional");
    }

    public void validoMensajeEstadoCuenta(String mensaje) {
        assertElementTextEquals(lblMsjEstadoCuenta,mensaje);
    }

    public void validarRespuestaAcceso(String encabezadoEsperado) {
        assertElementDisplayed(ttlEstadoCuenta);
        assertElementTextEquals(ttlEstadoCuenta, encabezadoEsperado);
    }

}
