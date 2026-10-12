package stepsdefinitions.tarjetas_credito.cupo_nacional;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.tarjetas_credito.cupo_nacional.ConsultarPage;

import java.util.List;

public class ConsultarSteps {

    ConsultarPage consultarPage = new ConsultarPage();

    @Then("valido la estructura de tabla de consulta")
    public void validoLaEstructuraDeTablaDeConsulta() {
     consultarPage.validacionEsquemaTablaContenido();
    }

    @Then("visualizo skeleton de carga en consulta de cupo nacional")
    public void visualizoSkeletonConsulta() {
        consultarPage.validarSkeletonConsulta();
    }

    @Then("valido respuesta {string} en consulta de cupo nacional")
    public void validoRespuestaConsulta(String respuesta) {
        consultarPage.validarRespuestaConsulta(respuesta);
    }

    @When("limpio los filtros de estado en consulta de cupo nacional")
    public void limpioEstadosConsulta() {
        consultarPage.limpiarEstadosConsulta();
    }

    @And("filtro consulta de cupo nacional por estado {string}")
    public void filtroEstadoConsulta(String estado) {
        consultarPage.seleccionarEstadosConsulta(List.of(estado));
    }

    @When("filtro consulta de cupo nacional por estados {string}")
    public void filtroEstadosConsulta(String estados) {
        consultarPage.seleccionarEstadosConsulta(estados);
    }

    @Then("valido respuesta {string} limitada a los estados {string} en consulta de cupo nacional")
    public void validoEstadosConsulta(String respuesta, String estados) {
        consultarPage.validarEstadosConsulta(estados, respuesta);
    }
}
