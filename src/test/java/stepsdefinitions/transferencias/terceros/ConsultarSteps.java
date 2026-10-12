package stepsdefinitions.transferencias.terceros;

import io.cucumber.java.en.Then;
import pages.transferencias.terceros.ConsultarPage;

public class ConsultarSteps {

    ConsultarPage consultarPage = new ConsultarPage();

    @Then("visualizo panel de consulta de transferencia terceros")
    public void visualizoPanelConsulta() {
        consultarPage.validarPanelConsulta();
    }

    @Then("valido informacion de ultima trasnferencia a terceros")
    public void validoInformacionDeUltimaTrasnferenciaATerceros() {
        consultarPage.validarInformacionDetalleUltimaTef();
    }

    @Then("valido que los datos visualizados coinciden con los datos registrados")
    public void validoDatosVisualizadosCoincidenDatosRegistrados() {
        consultarPage.validarCoincidenciaCampo();
    }


}
