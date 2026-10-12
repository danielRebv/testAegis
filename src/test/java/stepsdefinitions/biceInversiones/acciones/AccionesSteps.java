package stepsdefinitions.biceInversiones.acciones;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.biceInversiones.acciones.AccionesPage;

public class AccionesSteps {

    AccionesPage accionesPage = new AccionesPage();

    @And("visualizo el mensaje de validacion {string}")
    public void visualizoElMensajeDeValidacion(String txt) {
        accionesPage.validarMensaje(txt);
    }

    @Then("presiono boton volver ir a resumen mensual")
    public void presionoBotonVolverIrAResumenMensual() {
        accionesPage.clickIrResumenMensual();
    }

    @Then("presiono en el boton volver a inicio")
    public void presionoEnElBotonVolverAInicio() {
        accionesPage.clickIrInicio();
    }

    @And("visualizo el listado de simultaneas")
    public void visualizoElListadoDeSimultaneas() {
        accionesPage.validarTablaSimultaneas();
    }

    @When("presiono enlace de cartolas mensuales")
    public void presionoEnlaceDeCartolasMensuales() {
        accionesPage.presionoEnlaceCartolaMensuales();
    }
}
