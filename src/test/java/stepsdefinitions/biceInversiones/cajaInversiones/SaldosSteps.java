package stepsdefinitions.biceInversiones.cajaInversiones;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;

import pages.biceInversiones.cajaInversiones.SaldosPage;

public class SaldosSteps {

    SaldosPage saldosPage = new SaldosPage();

    @Then("valido pantalla saldo caja inversiones")
    public void validoPantallaSaldoCajaInversiones() {
        saldosPage.validarPantallaSaldos();
    }

    @And("valido modal quieres saber mas de la caja de inversiones")
    public void validoModalQuieresSaberMasDeLaCajaDeInversiones() {
        saldosPage.validarModalQuieresSaberMas();
    }

    @And("valido que cliente posee {string} cuenta caja inversion")
    public void validoQueClientePoseeCuentaCajaInversion(String cuentaCaja) {
        saldosPage.validarCuentasCaja(cuentaCaja);
    }
}
