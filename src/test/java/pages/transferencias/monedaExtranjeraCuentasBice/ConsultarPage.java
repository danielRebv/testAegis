package pages.transferencias.monedaExtranjeraCuentasBice;

import core.BasePage;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ConsultarPage extends BasePage {

    @FindBy(xpath = "//bice-tab-body[@class='last-operations']")
    private WebElement tabOperaciones;

    @FindBy(xpath = "//div[contains(@class, 'cell') and contains(@class, 'amount')]")
    private WebElement divMonto;

    @FindBy(xpath = "//span[text()='Últimas transferencias']")
    private WebElement tabUltimasTransferencias;

    @FindBy(xpath = "//span[text()='Tus firmas pendientes']")
    private WebElement tabFirmasPendientes;

    public void validarDespliegueTablaOperaciones() {
        waitElementDisplayed(tabOperaciones);
    }

    public void validarMontoConDecimales() {
        assertElementDisplayed(divMonto);
        assertTrue(matchesDecimalNumberFormat(getText(divMonto)),
                "El monto no tiene dos decimales");
    }

    public void validoDespliegueUltimasTransferenciasTab() throws Exception{
        assertElementDisplayed(tabUltimasTransferencias);
    }

    public void validoDespliegueFirmasPendientesTab() throws Exception{
        assertElementDisplayed(tabFirmasPendientes);
    }

}
