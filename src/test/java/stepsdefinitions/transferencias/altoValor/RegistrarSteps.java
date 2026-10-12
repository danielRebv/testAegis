package stepsdefinitions.transferencias.altoValor;

import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import pages.transferencias.altoValor.RegistrarPage;

public class RegistrarSteps {

    RegistrarPage registrarPage = new RegistrarPage();

    @And("selecciono radio button como va a registrar {string}")
    public void seleccionoRadioButtonRegistro(String registro) {
        registrarPage.seleccionarRadioButtonRegistro(registro);
    }

    @And("selecciono desde la cuenta {string} busca por nombre o RUT tf alto Valor")
    public void seleccionoDesdeLaCuenta(String cuentaDestino) {
        registrarPage.seleccionarCuentaDestinoTF(cuentaDestino);
    }


    @And("selecciono cual es el metodo de pago {string} tf alto valor")
    public void seleccionoMetodoPago(String opcion) {
        registrarPage.seleccionarMetodoPago(opcion);

    }

    @And("selecciono cuenta de cargo plantilla beneficiario {string} tranferencia de alto valor")
    public void seleccionoCuentaDeCargoTranferenciaDeAltoValor(String index) {
        registrarPage.seleccionarCuentaDeCargoPlanillaBeneficiario(index);
    }

    @And("selecciono cuenta de cargo para tf de multiples beneficiario {string}")
    public void seleccionoCuentaDemultiplesBeneficiario(String numeroCuenta) {
        registrarPage.seleccionarCuentaDeCargoMultipleBeneficiario(numeroCuenta);
    }

    @And("realiza scroll hasta el final del listado de plantillas visibles")
    public void realizoScrollHastaElFinalDelListadoDePlantillas() {
        registrarPage.realizoScrollalFinalDeLaPlantilla();
    }


    @Then("el sistema carga y visualiza el listado completo de plantillas")
    public void seCargaYVisualizaElListadoCompletoDePlantillas() {
        registrarPage.validoListadoCompletoDePlantillas();

    }

    @And("realiza scroll hasta el final del listado de plantillas visibles en registro multiple")
    public void realizoScrollHastaElFinalDelListadoDePlantillasEnRegistroMultiple() {
        registrarPage.realizoScrollalFinalDeLaPlantillaEnRegistroMultiple();
    }

    @And("realiza scroll hasta el final del listado de plantillas para tf de alto valor")
    public void realizoScrollHastaElFinalDelListadoDePlantillasTFAltoValor() {
        registrarPage.realizoScrollalFinalDeLaPlantillaTFAltoValor();
    }


    @Then("el sistema carga y visualiza el listado completo de plantillas en registro multiple")
    public void seCargaYVisualizaElListadoCompletoDePlantillasEnRegistroMultiple() {
        registrarPage.validoListadoCompletoDePlantillasEnRegistroMultiple();
    }

    @Then("el sistema carga y visualiza el listado completo de plantillas para tf de alto valor")
    public void seCargaYVisualizaElListadoCompletoDePlantillasTFAltoValor() {
        registrarPage.validoListadoCompletoDePlantillasTFAltoValor();
    }


    @And("valido tooltips de puedes copiar y pegar montos")
    public void validoElMensajeDelTooltipDeMontos() {
        registrarPage.validoMensajeIngresoMontoTFAltoValor();
    }

    @And("ingreso monto a transferir en tf alto valor {string}")
    public void ingresoMontoTransferir(String monto) {
        registrarPage.ingresarMontoTransferir(monto);
    }

    @Then("valido monto esperado {string} en tf de alto valor")
    public void valido_monto_esperado(String montoEsperado) {
        registrarPage.validoMontoEsperadoTFAltoValor(montoEsperado);
    }


    @And("ingreso email de ordenante tf alto valor {string}")
    public void ingresoEmailOrdenante(String email) {
        registrarPage.ingresarEmailOrdenante(email);
    }

    @And("ingreso detalle tef de alto valor {string}")
    public void ingresoDetalle(String detalle) {
        registrarPage.ingresarDetalle(detalle);
    }

    @And("selecciono boton continuar tf alto valor")
    public void seleccionoContinuar() {
        registrarPage.clickContinuar();
    }

    @And("valido que muestre los datos del beneficiario {string}")
    public void validoQueMuestreLosDatosDelBeneficiario(String nombreORut) {
        registrarPage.validarDatosBeneficiario(nombreORut);
    }

    @And("valido monto a tranferir de alto valor LBTR {string}")
    public void validoMontoLBTR(String monto) {
        registrarPage.validarMontoLBTR(monto);
    }

    @And("valido que muestre los datos para tranferir {string} y {string}")
    public void validoDatosTransferir(String monto, String detalle) {
        registrarPage.validarTablaTransferencia(monto, detalle);
    }


    @And("selecciono boton registrar tf alto valor")
    public void seleccionoRegistrar() {
        registrarPage.clicBotonRegistrar();
    }

    @And("revisar firmas pendientes tf alto valor")
    public void revisarFirmasPendientes() {
        registrarPage.clickRevisarFirmasPendientes();
    }

    @And("seleccionar boton registrar otra tranferencia")
    public void seleccionarBotonRegistrarOtra() {
        registrarPage.clickRegistrarOtraTransferencia();
    }

    @And("selecciono el registro {string} del beneficiario {string} para firmar")
    public void seleccionoRegistroPorBeneficiario(String indice, String beneficiario) {
        registrarPage.seleccionarRegistroPorBeneficiario(beneficiario, indice);
    }

    @And("seleccionar boton firmar tf de alto valor")
    public void seleccionBotonFirmarTFdeAltoValor() {
        registrarPage.seleccionarBtnFirmarTFAltoValor();
    }

    @And("selecciono botón desplegar informacion registrada")
    public void seleccionoBotonDesplegarInformacion() {
        registrarPage.seleccionarBotonDesplegarInformacion();
    }

    @And("valido que el email de aviso sea el del beneficiario {string}")
    public void validoEmailAvisoBeneficiario(String emailEsperado) {
        registrarPage.validarEmailAvisoBeneficiario(emailEsperado);
    }

    @And("ingreso email de ordenante tf alto valor registro multiple {string}")
    public void ingresoEmailDeOrdenanteTfAltoValorRegistroMultiple(String email) {
        registrarPage.ingresarEmailOrdenanteMultiple(email);
    }

    @And("selecciono boton de importar TF alto valor {string}")
    public void seleccionoBotonDeImportarTFAltoValor(String textoBoton) {
        registrarPage.clickBotonConfirmarOCancelar(textoBoton);
    }

    @Then("valido el mensaje {string}")
    public void validoMensaje(String mensaje) {
        registrarPage.validarMensajeTransferenciaPendienteFirma();
    }

    @And("adjunto el archivo plano {string}")
    public void adjuntoElArchivoPlano(String archivo) {
        registrarPage.subirArchivoPlano(archivo);
    }
}


