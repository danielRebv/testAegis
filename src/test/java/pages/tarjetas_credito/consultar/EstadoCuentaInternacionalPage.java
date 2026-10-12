package pages.tarjetas_credito.consultar;

import core.BasePage;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

public class EstadoCuentaInternacionalPage extends BasePage {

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

    @FindBy(xpath = "//div[contains(text(),'Esta página ya no existe o la cambiamos de lugar')]")
    private WebElement lblNoExisteCambiadaLugar;

    public void validarPantallaEstadoCuentaInternacional() {
        assertElementDisplayed(ttlEstadoCuenta);
        if (isVisible(menuAbierto,1)){
            click(menuAbierto);
        }
        assertElementDisplayed(ttlEligeEstadoCuenta);
        clickTagNormalizeSpace("div","Internacional");
        assertElementTextEquals(pestanaActiva,"Internacional");
    }

    public void visualizarUltimoEstadoCuentaInternacional() {
        assertListNotEmpty(listaBtnAbrir);
        click(listaBtnAbrir.getFirst());
        switchToNewWindow();
        assertCurrentUrlContainsBlob();
        closeCurrentTabAndReturnToFirst();
    }

    public void descargarUltimoEstadoCuentaInternacional() {
        if (isVisible(menuAbierto,1)){
            click(menuAbierto);
        }
        assertListNotEmpty(listaBtnDescargar);
        click(listaBtnDescargar.getFirst());
        assertFileDownloadContains("Estado de Cuenta Internacional");
    }

    public void validoMensajeEstadoCuenta(String mensaje) {
        assertElementTextEquals(lblMsjEstadoCuenta,mensaje);
    }

    public void validoLblPaginaNoExisteCambiadaLugar() {
        assertElementDisplayed(lblNoExisteCambiadaLugar);
    }
}
