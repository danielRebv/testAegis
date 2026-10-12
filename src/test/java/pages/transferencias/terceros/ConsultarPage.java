package pages.transferencias.terceros;

import core.BasePage;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ConsultarPage extends BasePage {

    @FindBy(xpath = "//bice-tab-body[@class='last-operations']")
    private WebElement tabOperaciones;

    @FindBy(xpath = "//div[contains(@class, 'detail-title') and text()='Cuenta cargo']")
    private WebElement lblCuentaCargo;

    @FindBy(xpath = "//div[contains(@class, 'detail-title') and text()='Tipo de cuenta']")
    private WebElement lblTipoCuentaBeneficiario;

    @FindBy(xpath = "//div[contains(@class, 'detail-title') and text()='Banco de destino']")
    private WebElement lblBancoBeneficiario;

    @FindBy(xpath = "//div[contains(@class, 'detail-title') and text()='Email beneficiario']")
    private WebElement lblEmailBeneficiario;

    @FindBy(xpath = "//div[contains(@class, 'detail-title') and text()='Monto a transferir']")
    private WebElement lblMontoCargo;

    @FindBy(xpath = "(//div[contains(@class, 'numeroOperacion')])[1]")
    private WebElement divOperacion;

    @FindBy(xpath = "//div[contains(@class, 'numeroCuentaCargo')]")
    private WebElement divCeldaCuentaCargo;

    @FindBy(xpath = "//div[contains(@class, 'detail-title') and text()='Cuenta cargo']/following-sibling::div[contains(@class, 'detail')]")
    private WebElement divDetalleCuentaCargo;

    @FindBy(xpath = "//*[normalize-space(text())='Panel de transferencias de bajo valor']")
    private WebElement tituloPanel;

    public void validarPanelConsulta() {
        assertElementDisplayed(tituloPanel);
        assertElementDisplayed(tabOperaciones);
        waitLoaderDisappear();
    }

    public void validarInformacionDetalleUltimaTef() {
        assertElementsDisplayed(tabOperaciones);
        clickJs(divOperacion);
        assertElementsDisplayed(lblCuentaCargo,lblMontoCargo,lblBancoBeneficiario,lblEmailBeneficiario,lblTipoCuentaBeneficiario);
    }

    public void validarCoincidenciaCampo() {
        clickJs(divOperacion);
        waitElementDisplayed(divCeldaCuentaCargo);
        waitElementDisplayed(divDetalleCuentaCargo);

        assertTextEquals(divCeldaCuentaCargo.getText().trim(),divDetalleCuentaCargo.getText().trim());
    }
}

