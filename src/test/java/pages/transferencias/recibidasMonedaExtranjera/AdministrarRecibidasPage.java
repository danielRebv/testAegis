package pages.transferencias.recibidasMonedaExtranjera;

import core.BasePage;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.time.Duration;
import java.util.List;

public class AdministrarRecibidasPage extends BasePage {

    @FindBy(xpath = "//h2[normalize-space(.)='Administrar transferencias recibidas']")
    private WebElement ttlAdministrarRecidas;

    @FindBy(xpath = "//span[text()='Últimas transferencias']")
    private WebElement tabUltimasTransferencias;

    @FindBy(xpath = "//span[text()='Transferencias pendientes de registro']")
    private WebElement tabTransferenciasPendientes;

    @FindBy(xpath = "//span[text()='Transferencias registradas para firmar']")
    private WebElement tabTransferenciasRegistradas;

    @FindBy(xpath = "//div[contains(@class,'tab') and contains(@class,'active')]//span[@class='title']")
    private WebElement tabActivo;

    @FindBy(xpath = "//bice-table//div[contains(@class,'data-row')]")
    private List<WebElement> listaTransferencias;

    public void validarPantallaAdministrarRecibidas() {
        assertElementsDisplayed(ttlAdministrarRecidas,tabUltimasTransferencias
                ,tabTransferenciasPendientes,tabTransferenciasRegistradas);
    }

    public void presionarPestana(String pestana) {
        espera(Duration.ofSeconds(2));
        clickJsTagNormalizeSpace("span", pestana);
        assertElementTextNormalizeEquals(tabActivo,pestana);
    }

    public void validarTransferencias() {
        assertListNotEmpty(listaTransferencias);
    }

}
