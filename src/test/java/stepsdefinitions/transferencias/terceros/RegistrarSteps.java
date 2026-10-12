package stepsdefinitions.transferencias.terceros;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import pages.transferencias.terceros.RegistrarPage;

public class RegistrarSteps {

    RegistrarPage registrarPage = new RegistrarPage();

    @And("inicio sesion para migracion terceros con rut {string} y credencial de entorno {string}")
    public void inicioSesionMigracion(String rut, String variableCredencial) {
        registrarPage.iniciarSesionMigracion(rut, variableCredencial);
    }

    @And("selecciono cuenta de origen en registrar transferencia terceros")
    public void seleccionoCuentaOrigen() {
        registrarPage.seleccionarCuentaOrigen();
    }

    @Then("visualizo texto {string} bajo el correo ordenante en transferencia terceros")
    public void visualizoTextoCorreoOrdenante(String mensaje) {
        registrarPage.validarTextoAyudaEmailOrdenante(mensaje);
    }

    @Then("valido el mensaje de error {string} en numero de cuenta del beneficiario")
    public void validoErrorNumeroCuenta(String mensaje) {
        registrarPage.validarMensajeErrorNumeroCuenta(mensaje);
    }

    @And("registro y firmo transferencia terceros con beneficiario inscrito {string} con monto {int} y mensaje {string}")
    public void registroBeneficiarioInscrito(String beneficiario, int monto, String mensaje) {
        registrarPage.registrarBeneficiarioInscrito(beneficiario, monto, mensaje);
    }

    @Then("valido pantalla registrar transferencia a terceros")
    public void validoPantallaRegistrarTransferenciaATerceros() {
        registrarPage.validarPantallaTefTercero();
    }

    @And("presiono boton nuevo beneficiario en registrar transferencia a terceros")
    public void presionoBotonNuevoBeneficiarioEnRegistrarTransferenciaATerceros() {
        registrarPage.presionarBtnNuevoDestinatario();
    }

    @Then("visualizo el formulario registrar a nuevo beneficiario")
    public void visualizoElFormularioRegistrarANuevoBeneficiario() {
        registrarPage.validarFormularioRegistrarANuevoBeneficiario();
    }

    @And("ingreso los datos de nuevo beneficiario {string} {string} {string} {string} {string} {string}")
    public void ingresoLosDatosDeNuevoBeneficiario(String nombre, String rut, String banco, String tipoCuenta, String numero, String email) {
        registrarPage.ingresoDatosFormularioNuevoBeneficiario(nombre, rut, banco, tipoCuenta, numero, email);
    }

    @And("presiono boton de agregar nuevo beneficiario")
    public void presionoBotonDeAgregarNuevoBeneficiario() {
        registrarPage.presionarBtnAgregarNuevoBeneficiario();
    }

    @Then("valido el mensaje de error {string} en rut del beneficiario")
    public void validoElMensajeDeErrorEnRutDelBeneficiario(String msjError) {
        registrarPage.validarMensajeErrorRut(msjError);
    }

    @And("valido que la creacion del beneficiario fue bloqueada")
    public void validoQueLaCreacionDelBeneficiarioFueBloqueada() {
        registrarPage.validarFormularioRegistrarANuevoBeneficiario();
    }

    @Then("valido que el beneficiario {string} fue creado exitosamente")
    public void validoQueElBeneficiarioFueCreadoExitosamente(String nombreBeneficiario) {
        registrarPage.validarBeneficiarioCreado(nombreBeneficiario);
    }

    @Then("valido que aparece el mensaje de validacion {string}")
    public void validoQueApareceElMensajeDeValidacion(String mensaje) {
        registrarPage.validarMensajeValidacion(mensaje);
    }

    @Then("valido que el campo numero de cuenta solo contiene digitos")
    public void validoQueElCampoNumeroDeCuentaSoloContieneDigitos() {
        registrarPage.validarCampoNumeroCuentaSoloContieneDigitos();
    }

    @Then("valido el mensaje de error {string} en email del beneficiario")
    public void validoElMensajeDeErrorEnEmailDelBeneficiario(String msjError) {
        registrarPage.validarMensajeErrorEmail(msjError);
    }

    @Then("valido que el boton agregar beneficiario esta deshabilitado")
    public void validoQueElBotonAgregarBeneficiarioEstaDeshabilitado() {
        registrarPage.validarBotonAgregarDeshabilitado();
    }

    @And("cierro el formulario registrar nuevo beneficiario")
    public void cierroElFormularioRegistrarNuevoBeneficiario() {
        registrarPage.cerrarFormularioAgregarNuevoBeneficiario();
    }

    @Then("valido que el formulario registrar nuevo beneficiario se cerro")
    public void validoQueElFormularioRegistrarNuevoBeneficiarioSeCerro() {
        registrarPage.validarFormularioCerrado();
    }

    @And("ingreso email ordenante {string} en registrar transferencia terceros")
    public void ingresarCorreoOrdenanteEnRegistrarTransferenciaTerceros(String correo) {
        registrarPage.ingresarEmailOrdenante(correo);
    }

    @And("selecciono beneficiario {string} en registrar transferencia terceros")
    public void seleccionoBeneficiarioEnRegistrarTransferenciaTerceros(String beneficiario) {
        registrarPage.seleccionarBeneficiario(beneficiario);
    }

    @And("ingreso monto a transferir {string} en registrar transferencia terceros")
    public void ingresoMontoATransferirEnRegistrarTransferenciaTerceros(String monto) {
        registrarPage.ingresarMontoATransferir(monto);
    }

    @And("valido mensaje de error monto maximo a transferir beneficiario guardado")
    public void validoMensajeDeErrorMontoMaximoATransferirBeneficiarioGuardado() {
        registrarPage.validarMensajeErrorMontoMaximo();
    }

    @And("ingresar monto a transferir mayor a saldo en registrar transferencia terceros")
    public void ingresarMontoATransferirMayorASaldoEnRegistrarTransferenciaTerceros() {
        registrarPage.ingresarMontoMayorSaldo();
    }

    @Then("validar mensaje de error saldo insuficiente en el monto")
    public void validarMensajeDeErrorSaldoInsuficienteEnElMonto() {
        registrarPage.validarMensajeErrorSaldoInsuficiente();
    }

    @Then("visualizo el mensaje de error {string} bajo el campo monto")
    public void visualizoElMensajeDeErrorBajoElCampoMonto(String mensajeError) {
        registrarPage.validarMensajeErrorMonto(mensajeError);
    }


    @And("ingreso mensaje opcional {string} en registrar transferencia terceros")
    public void ingresoMensajeOpcionalEnRegistrarTransferenciaTerceros(String mensajeOpcional) {
        registrarPage.ingresarMensaje(mensajeOpcional);
    }

    @And("presionar boton registrar y firmar en registrar transferencia terceros")
    public void presionarBotonRegistrarYFirmarEnRegistrarTransferenciaTerceros() {
        registrarPage.presionarBtnRegistrarYFirmar();
    }

    @And("visualizo boton registrar y firmar deshabilitado")
    public void visualizoBotonRegistrarYFirmarDeshabilitado() {
        registrarPage.visualizarEstadoBtnRegistrarYFirmar(false);
    }

    @And("visualizo monto en input monto {string}")
    public void visualizoMontoEnInputMonto(String monto) {
        registrarPage.compararMontoEsperado(monto);
    }

    @Then("visualizo boton registrar y firmar habilitado")
    public void visualizoBotonRegistrarYFirmarHabilitado() {
        registrarPage.visualizarEstadoBtnRegistrarYFirmar(true);
    }

    @Then("valido lo beneficiarios disponibles para el rut {string} coinciden con la informacion obtenida desde la BD")
    public void validoLoBeneficiariosDisponiblesParaElRutCoincidenConLaInformacionObtenidaDesdeLaBD(String rut) {
        registrarPage.cargarValidarListaBeneficiariosDesdeContexto(rut);
    }

    @Then("valido que el resumen del beneficiario {string} coincide con la información obtenida desde la BD")
    public void validoQueElResumenDelBeneficiarioCoincideConLaInformaciónObtenidaDesdeLaBD(String rutBeneficiario) {
        registrarPage.validarBeneficiarioBuscado(rutBeneficiario);
    }

}
