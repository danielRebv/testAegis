package stepsdefinitions.cuentas.lineaDeCredito;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import pages.cuentas.lineaDeCredito.AumentarCupoPage;

public class AumentarCupoSteps {

    AumentarCupoPage aumentarCupoPage = new AumentarCupoPage();

    @And("selecciono una linea de credito {string}")
    public void seleccionoLineaCredito(String linea) throws Exception {
        aumentarCupoPage.seleccionarLineaCredito(linea);
    }

    @Then("valido que se muestre los montos de la linea de credito")
    public void validoMontosLineaCredito() throws Exception {
        aumentarCupoPage.validarMontosLineaCredito();
    }

    @And("valido titulo de la seccion aumentar cupo")
    public void validoTituloSeccionAumetarCupo() throws Exception {
        aumentarCupoPage.validarTituloAumentarCupo();
    }

    @And("ingreso el monto a aumentar {string}")
    public void ingresoMontoAumentar(String monto) throws Exception {
        aumentarCupoPage.ingresarMontoAumentar(monto);
    }

    @And("valido que el boton solicitar se encuentre habilitado")
    public void validoBtnSolicitarHabilitado() throws Exception {
        aumentarCupoPage.validarBtnSolicitarHabilitado();
    }

    @And("valido que el boton solicitar se encuentre deshabilitado")
    public void validoBtnSolicitarDeshabilitado() throws Exception {
        aumentarCupoPage.validarBtnSolicitarDeshabilitado();
    }

    @And("valido mensaje de error monto aumentar {string}")
    public void validoMensajeErrorMonto(String mensajeError) throws Exception {
        aumentarCupoPage.validarMensajeErrorMonto(mensajeError);
    }

    @And("valido que el cambio de lineas se haga correctamente entre {string} y {string}")
    public void validoMensajeErrorMonto(String primerLinea, String segundaLinea) throws Exception {
        aumentarCupoPage.validarCambioLineas(primerLinea,segundaLinea);
    }

}
