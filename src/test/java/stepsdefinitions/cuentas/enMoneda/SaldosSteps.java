package stepsdefinitions.cuentas.enMoneda;

import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.cuentas.enMoneda.CartolaProvisoriaPage;
import pages.cuentas.enMoneda.SaldosPage;

public class SaldosSteps {

    SaldosPage saldosPage = new SaldosPage();

    @And("consulto el saldo de la cuenta {string}")
    public void consultoElSaldoDeLaCuenta(String cuenta) throws Exception {
        saldosPage.consultoSaldoCuenta(cuenta);
    }

    @Then("valido que se visualizan los saldos de la cuenta")
    public void validoQueSeVisualizanLosSaldosDeLaCuenta() throws Exception {
        saldosPage.validoSaldosDesplegados();
    }

    @Then("exporto Excel resumen balance de saldos de mi cuenta")
    public void exportoExcelResumenBalanceDeSaldosDeMiCuenta() {
        saldosPage.clickBtnExportarExcel();
    }

    @And("valido resumen balance en excel con moneda {string}")
    public void validoResumenBalanceEnExcelConMoneda(String moneda) {
        saldosPage.validoDatosDeExcelResumeBalanceContraResumenCuentaSaldo(moneda);
    }
}
