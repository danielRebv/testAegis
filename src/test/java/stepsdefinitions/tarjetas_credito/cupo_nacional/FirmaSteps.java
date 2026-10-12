package stepsdefinitions.tarjetas_credito.cupo_nacional;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.tarjetas_credito.cupo_nacional.FirmaPage;

public class FirmaSteps {

    FirmaPage firmaPage = new FirmaPage();

    @Then("Valido la estructura de tabla de firma")
    public void validoLaEstructuraDeTablaDeFirma() {
        firmaPage.validacionEsquemaTablaContenido();
    }

    @Then("visualizo skeleton de carga en firma de cupo nacional")
    public void visualizoSkeletonFirma() {
        firmaPage.validarSkeletonFirma();
    }

    @Then("valido respuesta {string} en firma de cupo nacional")
    public void validoRespuestaFirma(String respuesta) {
        firmaPage.validarRespuestaFirma(respuesta);
    }

    @When("ajusto la resolucion del panel de firma de cupo nacional a {int} por {int}")
    public void ajustoResolucionFirma(int ancho, int alto) {
        firmaPage.ajustarResolucionFirma(ancho, alto);
    }

    @Then("el estado de operacion del panel de firma de cupo nacional ocupa {int} lineas")
    public void validoLineasEstadoFirma(int lineas) {
        firmaPage.validarLineasEstadoFirma(lineas);
    }

    @When("avanzo a la siguiente pagina del panel de firma de cupo nacional")
    public void avanzoPaginaFirma() {
        firmaPage.avanzarPaginaFirma();
    }

    @Then("accedo a la ultima pagina {int} del panel de firma de cupo nacional")
    public void accedoUltimaPaginaFirma(int pagina) {
        firmaPage.seleccionarUltimaPaginaFirma(pagina);
    }

    @Then("visualizo al final del panel de firma de cupo nacional el mensaje {string}")
    public void visualizoMensajeCaducidad(String mensaje) {
        firmaPage.validarMensajeCaducidad(mensaje);
    }
}
