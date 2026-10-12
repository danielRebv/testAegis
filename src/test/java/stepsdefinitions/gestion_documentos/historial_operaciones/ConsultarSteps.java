package stepsdefinitions.gestion_documentos.historial_operaciones;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.gestion_documentos.historial_operaciones.ConsultarPage;

public class ConsultarSteps {

    ConsultarPage consultarPage = new ConsultarPage();

    @When("selecciono la fecha {string} hasta {string} en documentos")
    public void seleccionoFechaDesdeHasta(String fechaDesde, String fechaHasta) throws Exception {
        consultarPage.seleccionoFechaDesdeHasta(fechaDesde, fechaHasta);
    }

    @Then("valido detalle del documento al desplegarlo")
    public void validoDetalleDocumento() throws Exception {
        consultarPage.validoDetalleDocuemento();
    }
}
