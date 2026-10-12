package stepsdefinitions.cuentas.lineaDeCredito;

import io.cucumber.java.en.And;
import pages.cuentas.lineaDeCredito.PagarPage;

public class PagarSteps {

    PagarPage pagarPage = new PagarPage();

    @And("selecciono una linea de credito para pago {string}")
    public void seleccionoLineaCredito(String linea) throws Exception {
        pagarPage.seleccionarLineaCredito(linea);
    }

    @And("selecciono una cuenta cargo para pago {string}")
    public void seleccionoCuentaCargo(String cuenta) throws Exception {
        pagarPage.seleccionarCuentaCargo(cuenta);
    }

    @And("valido mensaje de error monto pago {string}")
    public void validoMensajeErrorMonto(String mensajeError) throws Exception {
        pagarPage.validarMensajeErrorMonto(mensajeError);
    }

    @And("ingreso el monto de pago {string}")
    public void ingresoMontoPago(String monto) throws Exception {
        pagarPage.ingresarMonto(monto);
    }

    @And("valido que el boton pagar se encuentre habilitado")
    public void validoBtnPagarHabilitado() throws Exception {
        pagarPage.validarBtnPagarHabilitado();
    }

    @And("valido que el boton pagar se encuentre deshabilitado")
    public void validoBtnPagarDeshabilitado() throws Exception {
        pagarPage.validarBtnPagarDeshabilitado();
    }

    @And("selecciono la opcion otro monto")
    public void seleccionoOtroMonto() throws Exception {
        pagarPage.seleccionoOtroMonto();
    }

    @And("valido que aparece la seccion pago correctamente")
    public void validoSeccionPagar() throws Exception {
        pagarPage.validoSeccionesPago();
    }

    @And("valido el mensaje de pago exitoso")
    public void validoPagoExitoso() throws Exception {
        pagarPage.validoMensajePagoExitoso();
    }

    @And("selecciono opcion vacia en linea credito")
    public void seleccionoOpcionVacioLinea() throws Exception {
        pagarPage.seleccionoOpcionVacioLinea();
    }

    @And("selecciono opcion vacia en cuenta cargo")
    public void seleccionoOpcionVacioCuenta() throws Exception {
        pagarPage.seleccionoOpcionVacioCuenta();
    }

    @And("valido mensaje de error campo obligatorio {string}")
    public void validoMensajeErrorCampoObligatorio(String mensajeError) throws Exception {
        pagarPage.validoMensajeErrorCampoObligatorio(mensajeError);
    }

    @And("valido que muestre mas de una cuenta cargo")
    public void validoMultiplesCuentaCargo() throws Exception {
        pagarPage.validoMultiplesCuentaCargo();
    }

    @And("valido que muestre mas de una linea de credito")
    public void validoMultiplesLineasCredito() throws Exception {
        pagarPage.validoMultiplesLineasCredito();
    }

    @And("despliego las cuenta cargo")
    public void despliegoCuentasCargo() throws Exception {
        pagarPage.desplegarCuentaCargo();
    }

    @And("despliego las lineas de credito")
    public void despliegoLineasCredito() throws Exception {
        pagarPage.desplegarLineaCredito();
    }

    @And("valido monto total disponible de cuenta cargo")
    public void validoMontoTotalDisponibleCuentaCargo() throws Exception {
        pagarPage.validoMontoTotalDisponibleCuentaCargo();
    }

    @And("valido que la linea de credito este deshabilitada")
    public void validoLineaCreditoDeshabilitado() throws Exception {
        pagarPage.validoLineaCreditoDeshabilitado();
    }

    @And("valido que el monto total sea igual al cupo utilizado")
    public void validoMontoTotalConCupoUtilizado() throws Exception {
        pagarPage.validoMontoTotalPago();
    }

    @And("selecciono la opcion monto total")
    public void seleccionoMontoTotal() throws Exception {
        pagarPage.seleccionoMontoTotal();
    }

    @And("selecciono el boton {string}")
    public void seleccionoBoton(String boton) throws Exception {
        pagarPage.seleccionoBoton(boton);
    }

}
