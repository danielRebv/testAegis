package stepsdefinitions.biceInversiones.informacionDocumentos;

import io.cucumber.java.en.Then;
import pages.biceInversiones.informacionDocumentos.EjecucionOrdenesPage;

public class EjecucionOrdenesSteps {

    EjecucionOrdenesPage ejecucionOrdenesPage = new EjecucionOrdenesPage();

    @Then("valido pantalla ejecucion de ordenes sobre acciones")
    public void validoPantallaEjecucionOrdenesSobreAcciones() throws Exception {
        ejecucionOrdenesPage.validarTituloVisible();
    }
}
