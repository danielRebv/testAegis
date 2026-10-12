package stepsdefinitions.transferencias.monedaExtranjeraCuentasBice;

import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import pages.transferencias.monedaExtranjeraCuentasBice.FirmarPage;

public class FirmarSteps {
    
    FirmarPage firmarPage = new FirmarPage();

    @Then("valido la informacion asociada a las operaciones a firmar")
    public void validoLaInformacionAsociadaALasOperacionesAFirmar() {
        firmarPage.validarIngresoPestanaFirmar();
        firmarPage.validarInformacionEnFilas();
    }

    @And("firmo el primer registro en moneda extranjera a cuentas bice")
    public void firmoElPrimerRegistroEnMonedaExtranjeraACuentasBice() {
        firmarPage.firmarPrimerRegistro();
    }

    @And("firmo el primer registro de la pestana inicial en moneda extranjera a cuentas bice")
    public void firmoElPrimeroRegistroDeLaPestanaInicialEnMonedaExtranjeraACuentasBice() {
        firmarPage.retornarPrimeraPestana();
        firmarPage.firmarPrimerRegistro();
    }

    @Then("valido que aparece mensaje {string}")
    public void validoQueApareceMensaje(String arg0) {
        firmarPage.validarMsgOperacionNoFirmada();
    }

    @And("presiono boton firmar transferencia moneda extranjera a cuentas BICE")
    public void presionoBotonFirmarTransferenciaMonedaExtranjeraACuentasBICE() {
        firmarPage.presionarBtnFirmar();
    }
}
