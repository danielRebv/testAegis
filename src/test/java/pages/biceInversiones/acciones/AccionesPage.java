package pages.biceInversiones.acciones;

import core.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

public class AccionesPage extends BasePage {

    @FindBy(xpath = "//ds-response-message[@messagestatus='Feedback']/div/h5")
    private WebElement lblMensajeValidacion;
    @FindBy(xpath = "//button[@class='btn btn-primary ng-star-inserted']")
    private WebElement btnIrResumenMensual;
    @FindBy(xpath = "//button[@class='btn btn-secondary ng-star-inserted']")
    private WebElement btnIrInicio;
    @FindBy(xpath = "//tr[@class='ng-star-inserted']")
    private List<WebElement> trFilasSumiltaneas;
    @FindBy(xpath = "//span[text()='revisar en las cartolas mensuales.']")
    private WebElement lnkCartolasMensuales;
    @FindBy(xpath = "//thead[@class='table-header']")
    private WebElement tblRegistroSimultaneas;
    @FindBy(xpath = "//h5[@class='semibold']")
    private WebElement lblTituloCartolasMensuales;


    public void validarMensaje(String mensaje) {
        waitElementDisplayed(lblMensajeValidacion);
        assertElementTextEquals(lblMensajeValidacion, mensaje);
    }

    public void clickIrResumenMensual() {
        click(btnIrResumenMensual);
    }

    public void clickIrInicio() {
        click(btnIrInicio);
    }

    public void validarTablaSimultaneas() {
        waitElementDisplayed(tblRegistroSimultaneas);
        assertElementsListDisplayed(trFilasSumiltaneas);
    }

    public void presionoEnlaceCartolaMensuales() {
        click(lnkCartolasMensuales);
        assertElementDisplayed(lblTituloCartolasMensuales);
    }

}