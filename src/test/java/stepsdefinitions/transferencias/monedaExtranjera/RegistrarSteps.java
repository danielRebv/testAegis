package stepsdefinitions.transferencias.monedaExtranjera;

import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import pages.transferencias.monedaExtranjera.RegistrarPage;

public class RegistrarSteps {

    RegistrarPage registrarPage = new RegistrarPage();

    @And("valido pantalla registrar transferencia en moneda extranjera")
    public void validoPantallaRegistrarTransferenciaEnMonedaExtranjera() {
        registrarPage.validarIngresoPagina();
    }

    @And("selecciono transferir a {string} en registrar transferencia en moneda extranjera")
    public void seleccionoTransferirAEnRegistrarTransferenciaEnMonedaExtranjera(String transferir) {
        registrarPage.seleccionarAQuienTransferir(transferir);
    }

    @And("ingreso razon social o nombre {string} en registrar transferencia en moneda extranjera")
    public void ingresoRazonSocialONombreEnRegistrarTransferenciaEnMonedaExtranjera(String razonSocialNombre) {
        registrarPage.ingresarRazonSocialONombre(razonSocialNombre);
    }

    @And("ingreso direccion {string} en registrar transferencia en moneda extranjera")
    public void ingresoDireccionEnRegistrarTransferenciaEnMonedaExtranjera(String direccion) {
        registrarPage.ingresarDireccionBeneficiario(direccion);
    }

    @And("selecciono pais {string} en registrar transferencia en moneda extranjera")
    public void seleccionoPaisEnRegistrarTransferenciaEnMonedaExtranjera(String pais) {
        registrarPage.seleccionarPais(pais);
    }

    @And("ingreso email del beneficiario {string} en registrar transferencia en moneda extranjera")
    public void ingresoEmailEnRegistrarTransferenciaEnMonedaExtranjera(String email) {
        registrarPage.ingresarEmailDelBeneficiario(email);

    }

    @And("ingreso numero de cuenta o IBAN {string} en registrar transferencia en moneda extranjera")
    public void ingresoNumeroCuentaoIBANEnRegistrarTransferenciaEnMonedaExtranjera(String cuentaIBAN) {
        registrarPage.ingresarNumeroCuentaoIBAN(cuentaIBAN);

    }

    @And("selecciono el tipo de moneda {string} en registrar transferencia en moneda extranjera")
    public void seleccionoElTipoDeMonedaEnRegistrarTransferenciaEnMonedaExtranjera(String tipoDivisa) {
        registrarPage.seleccionoElTipoDeMoneda(tipoDivisa);
    }

    @And("ingreso monto a transferir {string} en registrar transferencia en moneda extranjera")
    public void ingresoMontoATransferirEnRegistrarTransferenciaEnMonedaExtranjera(String monto) {
        registrarPage.ingresarMontoATransferir(monto);
    }

    @And("selecciono agregar un banco intermediario {string} en registrar transferencia en moneda extranjera")
    public void agregarUnBancoIntermediarioEnRegistrarTransferenciaEnMonedaExtranjera(String opcion) {
        registrarPage.ingresarBancoIntermediario(opcion);
    }

    @And("selecciono codigo bancario {string} en registrar transferencia en moneda extranjera")
    public void seleccionoCodigoBancarioEnRegistrarTransferenciaEnMonedaExtranjera(String codigoBancario) {
        registrarPage.seleccionarCodigoBancario(codigoBancario);
    }

    @And("selecciono el concepto {string} en registrar transferencia en moneda extranjera")
    public void seleccionoElconceptoEnRegistrarTransferenciaEnMonedaExtranjera(String concepto) {
        registrarPage.seleccionarConcepto(concepto);
    }

    @And("ingreso codigo swift {string} en registrar transferencia en moneda extranjera")
    public void ingresoCodigoSwiftEnRegistrarTransferenciaEnMonedaExtranjera(String codigo) {
        registrarPage.ingresarCodigoSwift(codigo);
    }

    @And("ingreso referencia interna {string} en registrar transferencia en moneda extranjera")
    public void ingresoReferenciaInternaEnRegistrarTransferenciaEnMonedaExtranjera(String referencia) {
        registrarPage.ingresarReferenciaInterna(referencia);
    }

    @And("ingreso el detalle del pago {string} en registrar transferencia en moneda extranjera")
    public void ingresoElDetalleDelPagoEnRegistrarTransferenciaEnMonedaExtranjera(String detalle) {
        registrarPage.ingresarDetalleDelPago(detalle);
    }

    @And("selecciono cuenta de cargo {string} en registrar transferencia en moneda extranjera")
    public void seleccionoCuentaDeCargoEnRegistrarTransferenciaEnMonedaExtranjera(String cuenta) {
        registrarPage.seleccionarCuentaDeCargo(cuenta);
    }

    @And("selecciono primera cuenta de cargo en registrar transferencia en moneda extranjera")
    public void seleccionoPrimeraCuentaDeCargoEnRegistrarTransferenciaEnMonedaExtranjera() {
        registrarPage.seleccionarPrimeraCuentaDeCargo();
    }

    @And("selecciono cuenta de gasto y comisiones {string} en registrar transferencia en moneda extranjera")
    public void seleccionoCuentaDeGastoYComisionesEnRegistrarTransferenciaEnMonedaExtranjera(String cuenta) {
        registrarPage.seleccionarCuentaDeGastoYComisiones(cuenta);
    }

    @And("selecciono primera cuenta de gasto y comisiones en registrar transferencia en moneda extranjera")
    public void seleccionoPrimeraCuentaDeGastoYComisionesEnRegistrarTransferenciaEnMonedaExtranjera() {
        registrarPage.seleccionarPrimeraCuentaDeGastoYComisiones();
    }

    @And("selecciono gasto corresponsal {string} en registrar transferencia en moneda extranjera")
    public void seleccionoGastoCorresponsalEnRegistrarTransferenciaEnMonedaExtranjera(String gastoCorresponsal) {
        registrarPage.seleccionarGastoCorresponsal(gastoCorresponsal);
    }

    @And("presiono boton {string} en registrar transferencia en moneda extranjera")
    public void presionoBotonEnRegistrarTransferenciaEnMonedaExtranjera(String boton) {
        registrarPage.seleccionarboton(boton);
    }

    @Then("valido resgistro pendiente de transferencia en moneda extranjera")
    public void validoResgistroPendienteDeTransferenciaEnMonedaExtranjera() {
        registrarPage.validarRegistroPendienteTef();
    }
}

