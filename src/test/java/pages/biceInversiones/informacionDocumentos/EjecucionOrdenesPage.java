package pages.biceInversiones.informacionDocumentos;

import core.BasePage;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;


public class EjecucionOrdenesPage extends BasePage {

    @FindBy(xpath = "//h5[text()='Ejecución de órdenes']")
    private WebElement lblTituloEjecucionOrdenes;

    public void validarTituloVisible() throws Exception{
        assertElementDisplayed(lblTituloEjecucionOrdenes);
    }

}