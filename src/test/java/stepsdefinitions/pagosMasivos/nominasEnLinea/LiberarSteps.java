package stepsdefinitions.pagosMasivos.nominasEnLinea;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.pagosMasivos.nominasEnLinea.LiberarPage;

public class LiberarSteps {

    LiberarPage liberarPage = new LiberarPage();

    @And("valido pantalla principal de liberar nominas en linea")
    public void validoPantallaPrincipalDeLiberarNominasEnLinea() {
        liberarPage.validarPantallaLiberarNominas();
    }

    @Then("valido mensaje no tienes nominas pendientes para liberar")
    public void validoMensajeNoTienesNominasPendientesParaLiberar() {
        liberarPage.validarMensajeSinNominasPendientes();
    }

    @Then("valido que totalizador contenga los componentes correspondientes")
    public void validoQueTotalizadorContengaLosComponentesCorrespondientes() {
        liberarPage.validarTotalizador();
    }

    @And("libero el primer registro de nomina con exito")
    public void liberoElPrimerRegistroDeNominaConExito() {
        liberarPage.liberarPrimeraNomina();
    }

    @And("retorno a la pestana {string} desde comprobante")
    public void retornoALaPestanaLiberarDesdeComprobante(String tab) {
        liberarPage.validarTtlComprobante();
        liberarPage.retornarATabDesdeComprbt(tab);
    }

    @Then("valido que no se encuentra disponible para liberar la misma nomina")
    public void validoQueNoSeEncuentraDisponibleParaLiberarLaMismaNomina() {
        liberarPage.validarNominaLiberadaDesaparece();
    }

    @Then("valido que nominas se encuentren en estado {string}")
    public void validoQueNominasSeEncuentrenEnEstado(String estados) {
        liberarPage.validarEstado(estados);
    }

    @And("valido que fecha de nominas se muestra en orden descendente")
    public void validoQueFechaDeNominasSeMuestraEnOrdenDescendente() {
        liberarPage.validarOrdenFechasDescendente();
    }


    @And("valido url contenga {string} de tab liberar")
    public void validoUrlContengaDeTabLiberar(String url) {
        liberarPage.validarUrl(url);
    }

    @When("libero las {int} operaciones desde el tab liberar")
    public void liberoLasOperacionesDesdeElTabLiberar(int cantidadNominas) {
        liberarPage.liberarNominas(cantidadNominas);
    }

    @Then("valido comprobante de liberacion {string}")
    public void validoComprobanteDeLiberacion(String mensaje) {
        liberarPage.validarComprobanteLiberacion(mensaje);
    }
}
