package stepsdefinitions.transferencias.monedaExtranjeraCuentasBice;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import pages.transferencias.monedaExtranjeraCuentasBice.ConsultarPage;

public class ConsultarSteps {

    ConsultarPage consultarPage = new ConsultarPage();

    @And("abro el detalle de la transferencia en moneda extranjera")
    public void abroDetalleTransferenciaMonedaExtranjera() {
        consultarPage.validarDespliegueTablaOperaciones();
    }

    @Then("valido que el monto de transferencia tenga dos decimales")
    public void validoMontoTransferenciaDecimales() {
        consultarPage.validarMontoConDecimales();
    }

    @Then("valido que tab ultimas transferencias aparecen correctamente")
    public void validoDespliegueUltimasTransferenciasTab() throws Exception{
        consultarPage.validoDespliegueUltimasTransferenciasTab();
    }

    @Then("valido que tab firmas pendientes aparecen correctamente")
    public void validoDespliegueFirmasPendientesTab() throws Exception{
        consultarPage.validoDespliegueFirmasPendientesTab();
    }
}
