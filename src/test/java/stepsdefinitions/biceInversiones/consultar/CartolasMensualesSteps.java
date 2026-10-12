package stepsdefinitions.biceInversiones.consultar;

import io.cucumber.java.en.Then;
import org.openqa.selenium.WebDriver;
import pages.biceInversiones.consultar.CartolasMensualesPage;

public class CartolasMensualesSteps {

    CartolasMensualesPage cartolasMensualesPage = new CartolasMensualesPage();

    @Then("valido pantalla {string} en cartolas mensuales")
    public void validoPantallaCartolasMensuales(String pantalla) throws Exception {
        cartolasMensualesPage.validaPantallaCartolasMensuales(pantalla);
    }
}
