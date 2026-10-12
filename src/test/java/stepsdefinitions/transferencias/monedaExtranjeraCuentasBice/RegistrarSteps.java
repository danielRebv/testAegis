package stepsdefinitions.transferencias.monedaExtranjeraCuentasBice;

import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import pages.transferencias.monedaExtranjeraCuentasBice.RegistrarPage;

public class RegistrarSteps {

    RegistrarPage registrarPage = new RegistrarPage();

    @And("valido titulo registro de transferencia en moneda extranjera a cuentas BICE")
    public void validoTituloRegistroTransferenciaEnMonedaExtranjeraACuentasBICE() {
        registrarPage.validarPantallaRegistro();
    }

    @And("selecciono primera cuenta cargo en registrar transferencia moneda extranjera a cuentas BICE")
    public void seleccionoPrimeraCuentaCargoEnRegistrarTransferenciaEnMonedaExtranjeraACuentasBICE() {
        registrarPage.seleccionarPrimeraCuentaCargo();
    }

    @And("ingreso email ordenante {string} en registrar transferencia moneda extranjera a cuentas BICE")
    public void ingresoEmailOrdenanteEnRegistrarTransferenciaMonedaExtranjeraACuentasBICE(String emailOrdenante) {
        registrarPage.ingresarEmailOrdenante(emailOrdenante);
    }

    @And("presiono boton {string} en registrar transferencia moneda extranjera a cuentas BICE")
    public void presionoBotonEnRegistrarTransferenciaMonedaExtranjeraACuentasBICE(String boton) {
        registrarPage.presionarBotonDinamico(boton);
    }

    @And("ingreso nombre o razon social {string} en registrar a nuevo beneficiario")
    public void ingresoNombreORazonSocialEnRegistrarANuevoBeneficiario(String razonSocial) {
        registrarPage.ingresarRazonSocialBeneficiario(razonSocial);
    }

    @And("ingreso rut del beneficiario {string} en registrar a nuevo beneficiario")
    public void ingresoRutDelBeneficiarioEnRegistrarANuevoBeneficiario(String rutBeneficiario) {
        registrarPage.ingresarRutBeneficiario(rutBeneficiario);
    }

    @And("ingreso el numero de cuenta {string} en registrar a nuevo beneficiario")
    public void ingresoElNumeroDeCuentaEnRegistrarANuevoBeneficiario(String numCuentaBeneficiario) {
        registrarPage.ingresarNumctaBeneficiario(numCuentaBeneficiario);
    }

    @And("ingreso email del nuevo beneficiario {string} en registrar a nuevo beneficiario")
    public void ingresoEmailDelNuevoBeneficiarioEnRegistrarANuevoBeneficiario(String emailBeneficiario) {
        registrarPage.ingresarEmailBeneficiario(emailBeneficiario);
    }

    @And("presiono boton {string} en registrar a nuevo beneficiario")
    public void presionoBotonEnRegistrarANuevoBeneficiario(String boton) {
        registrarPage.presionarBotonDinamico(boton);
    }


    @And("presiono y escribo {string} en Elige un beneficiario seleccionando la primera opcion")
    public void presionoYEscriboEnEligeUnBeneficiarioSeleccionandoLaPrimeraOpcion(String busqueda) {
        registrarPage.escribirBusquedaRutNombre(busqueda);
    }

    @And("presiono boton registrar y firmar transferencia moneda extranjera a cuentas BICE")
    public void presionobotonRegistrarYFirmarTransferenciaMonedaExtranjeraACuentasBICE() {
        registrarPage.presionarBtnRegistrarFirmar();
    }

    @Then("valido mensaje BICE Pass")
    public void validoMensajeBICEPass() {
        registrarPage.validarPantallaTranferenciaBICEPass();
    }

    @Then("valido despliegue mensaje {string}")
    public void validoDespliegueMensaje(String txtEsperadp) {
        registrarPage.validarMsgSesionCerrada(txtEsperadp);
    }

    @Then("valido se despliegue el skeleton sin desbordar al contenedor")
    public void validoSeDespliegueElSkeletonSinDesbordarAlContenedor() {
        registrarPage.validarSkeletonNoDesborda();
    }

    @And("valido que al autorizar con BICE pass se visualiza el loading indicador")
    public void validoQueAlAutorizarConBICEPassSeVisualizaElLoadingIndicador() {
        registrarPage.validarLaodingAlAutorizar();
    }

    @And("selecciono la opcion de {string} en registrar transferencia moneda extranjera a cuentas BICE")
    public void seleccionoLaOpcionDeEnRegistrarTransferenciaMonedaExtranjeraACuentasBICE(String opcion) {
        registrarPage.seleccionarDatosGuardadosImportar(opcion);
    }

    @And("valido la pantalla final con su resultado en registrar transferencia moneda extranjera a cuentas BICE")
    public void validoLaPantallaFinalConSuResultadoEnRegistrarTransferenciaMonedaExtranjeraACuentasBICE() {
        registrarPage.validarPantallaResumenArchivo();
    }

    @And("selecciono el boton {string} en registrar transferencia moneda extranjera a cuentas BICE")
    public void seleccionoElBotonEnRegistrarTransferenciaMonedaExtranjeraACuentasBICE(String boton) {
        registrarPage.presionarBotonDinamico(boton);
    }

    @And("valido mensaje de beneficiario ya existente")
    public void validoMensajeDeBeneficiarioYaGuardado() {
        registrarPage.validarMensajeBeneficiarioGuardado();
    }

    @Then("valido que se muestre el total de registro de transferencia")
    public void validoQueSeMuestreElTotalDeRegistroDeTransferencia() {
        registrarPage.validarTotalRegistroTransferencias();
    }

    @And("adjunto el archivo plano {string} en registrar transferencia moneda extranjera a cuentas BICE")
    public void adjuntoElArchivoPlanoEnRegistrarTransferenciaMonedaExtranjeraACuentasBICE(String archivo) {
        registrarPage.subirArchivoPlano(archivo);
    }

    @Then("valido que se levante alerta de filas con mensaje de error a corregir")
    public void validoQueSeLevanteAlertaDeFilasConMensajeDeErrorACorregir() {
        registrarPage.validarAlertaFilasConError();
    }

    @And("ingreso monto {string} en registrar transferencia moneda extranjera a cuentas BICE")
    public void ingresoMontoEnRegistrarTransferenciaMonedaExtranjeraACuentasBICE(String monto) {
        registrarPage.ingresarMontoTransferencia(monto);
    }

    @Then("valido mensaje de error de nuevo beneficiario MX BICE {string}")
    public void validoMensajeErrorNuevoBeneficiario(String mensaje) {
        registrarPage.validarMensajeErrorBeneficiario(mensaje);
    }

    @Then("valido que el boton Agregar de nuevo beneficiario MX BICE esta deshabilitado")
    public void validoBotonAgregarNuevoBeneficiarioDeshabilitado() {
        registrarPage.validarBotonAgregarBeneficiarioDeshabilitado();
    }

    @And("selecciono beneficiario MX BICE {string}")
    public void seleccionoBeneficiarioMxBice(String nombre) {
        registrarPage.seleccionarBeneficiario(nombre);
    }

    @Then("valido datos de beneficiario MX BICE {string} {string} {string} {string}")
    public void validoDatosBeneficiarioMxBice(String nombre, String rut, String cuenta, String email) {
        registrarPage.validarDatosBeneficiario(nombre, rut, cuenta, email);
    }

    @Then("valido que el beneficiario MX BICE {string} {string} {string} {string} aparece una sola vez")
    public void validoBeneficiarioMxBiceNoDuplicado(String nombre, String rut, String cuenta, String email) {
        registrarPage.validarBeneficiarioNoDuplicado(nombre, rut, cuenta, email);
    }

    @And("hago doble clic en Agregar nuevo beneficiario MX BICE")
    public void hagoDobleClicEnAgregarNuevoBeneficiarioMxBice() {
        registrarPage.agregarBeneficiarioConDobleClic();
    }

    @Then("valido que el modal nuevo beneficiario MX BICE esta abierto")
    public void validoModalNuevoBeneficiarioAbierto() {
        registrarPage.validarModalNuevoBeneficiarioAbierto();
    }

    @Then("valido que el modal nuevo beneficiario MX BICE esta cerrado")
    public void validoModalNuevoBeneficiarioCerrado() {
        registrarPage.validarModalNuevoBeneficiarioCerrado();
    }

}
