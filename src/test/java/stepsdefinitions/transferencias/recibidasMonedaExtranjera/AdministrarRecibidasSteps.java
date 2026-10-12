package stepsdefinitions.transferencias.recibidasMonedaExtranjera;

import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import pages.transferencias.recibidasMonedaExtranjera.AdministrarRecibidasPage;

public class AdministrarRecibidasSteps {

    AdministrarRecibidasPage administrarRecibidasPage = new AdministrarRecibidasPage();

    @And("valido pantalla administrar transferencias recibidas")
    public void validoPantallaAdministrarTransferenciasRecibidas() {
        administrarRecibidasPage.validarPantallaAdministrarRecibidas();
    }

    @And("selecciono pestana {string} en administrar transferencias recibidas")
    public void seleccionoPestanaEnAdministrarTransferenciasRecibidas(String pestana) {
       administrarRecibidasPage.presionarPestana(pestana);
    }

    @Then("valido tranferencias en administrar transferencias recibidas")
    public void validoTranferenciasEnAdministrarTransferenciasRecibidas() {
        administrarRecibidasPage.validarTransferencias();
    }
}


