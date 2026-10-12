package pages.transferencias.monedaExtranjeraCuentasBice;

import core.BasePage;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

public class FirmarPage extends BasePage {

    @FindBy(xpath = "(//ds-checkbox)[1]")
    private WebElement checkboxPrimerRegistro;

    @FindBy(xpath = "//tr//td[2][contains(.,'/202')]")
    private List<WebElement> fechasPago;

    @FindBy(xpath = "//tr//td[3][contains(.,'/202')]")
    private List<WebElement> fechasRegistro;

    @FindBy(xpath = "//tr//td[4]")
    private List<WebElement> beneficiarios;

    @FindBy(xpath = "//tr//td[5]")
    private List<WebElement> monedas;

    @FindBy(xpath = "//tr//td[6][contains(text(),',')]")
    private List<WebElement> montos;

    @FindBy(xpath = "//tr//td[7]//ds-status")
    private List<WebElement> estados;

    @FindBy(xpath = "//ds-table//tbody//tr")
    private List<WebElement> filasDisponibles;

    @FindBy(xpath = "//div[contains(@aria-label,'Firmar') and contains(@class,'active')]")
    private WebElement tabFirmarSelect;

    @FindBy(xpath = "(//button[contains(.,'Firmar')])[1]")
    private WebElement btnFirmar;

    @FindBy(xpath = "//porCompletarPostBicePass")
    private WebElement msgFirmaNoCompletada;

    public void validarInformacionEnFilas() {
        assertListSizeEquals(filasDisponibles,fechasPago);
        assertListSizeEquals(filasDisponibles,fechasRegistro);
        assertListHaveText(beneficiarios);
        assertListHaveText(monedas);
        assertListSizeEquals(filasDisponibles,montos);
        assertListSizeEquals(filasDisponibles,estados);
    }

    public void validarIngresoPestanaFirmar() {
        assertElementDisplayed(tabFirmarSelect);
    }

    public void firmarPrimerRegistro() {
        click(checkboxPrimerRegistro);
        clickJs(btnFirmar);
    }

    public void retornarPrimeraPestana(){
        switchToFirstWindow();
    }

    public void validarMsgOperacionNoFirmada(){
        assertElementDisplayed(msgFirmaNoCompletada);
    }

    public void presionarBtnFirmar() {
        click(btnFirmar);
    }

}
