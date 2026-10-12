package pages.transferencias.monedaExtranjeraCuentasBice;

import core.BasePage;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

public class LiberarPage extends BasePage {

    @FindBy(xpath = "//tr//td[1][contains(.,'/202')]")
    private List<WebElement> fechasPago;

    @FindBy(xpath = "//tr//td[2][contains(.,'/202')]")
    private List<WebElement> fechasRegistro;

    @FindBy(xpath = "//tr//td[3]")
    private List<WebElement> beneficiarios;

    @FindBy(xpath = "//tr//td[4]")
    private List<WebElement> monedas;

    @FindBy(xpath = "//tr//td[5][contains(text(),',')]")
    private List<WebElement> montos;

    @FindBy(xpath = "//tr//td[6]//ds-status")
    private List<WebElement> estados;

    @FindBy(xpath = "//button[@class='btn btn-primary ng-star-inserted']")
    private List<WebElement> btnLiberar;

    @FindBy(xpath = "//ds-table//tbody//tr")
    private List<WebElement> filasDisponibles;

    @FindBy(xpath = "//th[contains(.,'Pago')]")
    private WebElement headerPago;

    @FindBy(xpath = "//div[contains(@aria-label,'Liberar') and contains(@class,'active')]")
    private WebElement tabLiberarSelect;

    @FindBy(xpath = "//div[normalize-space()='No encontramos resultados']")
    private WebElement ttlSinResultados;

    public void validarOperacionesVisibles() {
        assertElementDisplayed(headerPago);
        assertListNotEmpty(filasDisponibles,
                "No se encontraron transferencias por Liberar");
    }

    public void validarInfEnFilas() {
        assertListSizeEquals(filasDisponibles, fechasPago);
        assertListSizeEquals(filasDisponibles, fechasRegistro);
        assertListHaveText(beneficiarios);
        assertListHaveText(monedas);
        assertListSizeEquals(filasDisponibles, montos);
        assertListSizeEquals(filasDisponibles, estados);
    }

    public void validarBtnLiberarHabilitado() {
        assertListSizeEquals(filasDisponibles, btnLiberar);
    }

    public void validarIngresoPestanaLiberar() {
        waitElementIsVisible(tabLiberarSelect);
    }

    public void validarTablaSinResultado() {
        waitElementIsVisible(ttlSinResultados);
    }

}
