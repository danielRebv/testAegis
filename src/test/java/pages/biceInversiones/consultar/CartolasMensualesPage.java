package pages.biceInversiones.consultar;

import core.BasePage;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class CartolasMensualesPage extends BasePage {

    @FindBy(xpath = "//div[@class='wrapper__container']/h5")
    private WebElement titulo;

    public void validaPantallaCartolasMensuales(String pantalla) throws Exception {
        waitElementIsVisible(titulo);
        assertElementDisplayedByTextTitleTag("span", pantalla);
    }
}