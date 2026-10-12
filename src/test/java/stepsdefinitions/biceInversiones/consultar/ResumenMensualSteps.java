package stepsdefinitions.biceInversiones.consultar;

import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import pages.biceInversiones.consultar.ResumenMensualPage;

public class ResumenMensualSteps {

    ResumenMensualPage resumenMensualPage = new ResumenMensualPage();

    @And("valido pantalla habilitado en resumen de inversiones")
    public void validoPantallaHabilitadoEnResumenDeInversiones() {
        resumenMensualPage.validoTitulosResumenInversion();
    }

    @And("valido pantalla no habilitado en resumen de inversiones")
    public void validoPantallaNoHabilitadoEnResumenDeInversiones() {
        resumenMensualPage.validoTitulosNoHabilitadoResumenInversion();
    }
}
