package pages.biceInversiones.consultar;

import core.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Arrays;

public class ResumenMensualPage extends BasePage {

    @FindBy(xpath = "//div[contains(@class,'title') and contains(text(),'Resumen')]")
    private WebElement lblResumen;

    @FindBy(xpath = "//p[normalize-space()='Cuentas en las que inviertes']")
    private WebElement lblCuentasEnLasQueInviertes;

    @FindBy(xpath = "//h5[contains(text(),'Aún no tienes habilitada la sección para revisar el resumen')]")
    private WebElement lblTituloNohabilitado;

    @FindBy(xpath = "//div[contains(text(),'Si quieres revisar esta sección, contacta a quien administra la cuenta')]")
    private WebElement lbltextoNohabilitado;

    @FindBy(xpath = "//app-root/div[3]/ds-loader/ng-lottie/div")
    private WebElement loaderLocator;

    public void validoTitulosResumenInversion() {
        waitForLoaderToDisappear(loaderLocator, 30);
        assertElementsDisplayed(lblResumen);
        assertElementsDisplayed(lblCuentasEnLasQueInviertes);
    }

    public void validoTitulosNoHabilitadoResumenInversion() {
        waitForLoaderToDisappear(loaderLocator, 30);
        assertElementsDisplayed(lblTituloNohabilitado);
        assertElementsDisplayed(lbltextoNohabilitado);
    }

}