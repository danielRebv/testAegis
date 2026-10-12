package stepsdefinitions.transferencias.terceros;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import pages.transferencias.terceros.FirmarPage;

public class FirmarSteps {

    FirmarPage firmarPage = new pages.transferencias.terceros.FirmarPage();

    @Then("visualizo panel de firmas de transferencia terceros")
    public void visualizoPanelFirma() {
        firmarPage.validarPanelFirma();
    }

    @Then("valido tabla de firmas terceros para empresa {string}")
    public void validoTablaPendientes(String caso) {
        firmarPage.validarTablaPendientes(caso);
    }

    @And("guardo las operaciones existentes del panel terceros antes del registro")
    public void guardoOperacionesPrevias() {
        firmarPage.guardarOperacionesPrevias();
    }

    @Then("visualizo firma de transferencia terceros para beneficiario inscrito {string} y monto {string}")
    public void visualizoFirmaBeneficiarioInscrito(String beneficiario, String monto) {
        firmarPage.validarFirmaBeneficiarioInscrito(beneficiario, monto);
    }

    @And("abro la firma de la transferencia terceros recien registrada desde el panel")
    public void abroFirmaRegistrada() {
        firmarPage.abrirFirmaRegistrada();
    }

    @Then("valido que todos los datos de firma terceros coinciden con el detalle del registro")
    public void validoDetalleDesdePanel() {
        firmarPage.validarDetalleFirmaDesdePanel();
    }

    @And("inicio la anulacion de la transferencia terceros recien registrada")
    public void inicioAnulacionRegistrada() {
        firmarPage.iniciarAnulacionRegistrada();
    }

    @And("confirmo la anulacion de la transferencia terceros validada")
    public void confirmoAnulacion() {
        firmarPage.confirmarAnulacion();
    }

    @And("autorizo la transferencia terceros con BicePass")
    public void autorizoConBicePass() {
        firmarPage.autorizarConBicePass();
    }

    @Then("valido confirmacion de transferencia terceros para usuario {string}")
    public void validoConfirmacionPorTipo(String tipoUsuario) {
        firmarPage.validarResultadoFirma(tipoUsuario);
    }

    @Then("visualizo comprobante exitoso terceros para beneficiario {string} monto {string} y mensaje {string}")
    public void visualizoComprobante(String beneficiario, String monto, String mensaje) {
        firmarPage.validarComprobanteExitoso(beneficiario, monto, mensaje);
    }

    @Then("valido la operacion del comprobante terceros en BD con estado {int} y accion {int}")
    public void validoEstadoEnBD(int estado, int accion) {
        firmarPage.validarEstadoOperacionEnBD(estado, accion);
    }

    @Then("visualizo firmas pendiente en transferencia a terceros")
    public void visualizoFirmasPendienteEnTransferenciaATerceros() {
        firmarPage.validarTablaFirmaPerndientes();
    }

    @And("presiono boton firmar en ultima transferencia a terceros pendiente de firma")
    public void presionoBotonFirmarEnUltimaTransferenciaATercerosPendienteDeFirma() {
        firmarPage.presionarBtnFirmar();
    }

    @Then("visualizo firma de transferencia terceros con los datos registrados {string} {string} {string} {string} {string} {string} {string}")
    public void visualizoDetalleRegistro(String monto, String nombre, String rutDestinatario,
                                         String banco, String tipoCuenta, String numeroCuenta,
                                         String mail) {
        firmarPage.validarDetalleRegistro(monto, nombre, rutDestinatario, banco, tipoCuenta, numeroCuenta, mail);
    }
    @Then("visualizo confirmacion de anulacion terceros con el detalle completo {string} {string} {string} {string} {string} {string} {string} {string}")
    public void visualizoConfirmacionAnulacion(String monto, String nombre, String rutDestinatario,
                                               String banco, String tipoCuenta, String numeroCuenta,
                                               String mail, String comentario) {
        firmarPage.validarConfirmacionAnulacion(monto, nombre, rutDestinatario, banco, tipoCuenta, numeroCuenta, mail, comentario);
    }

    @Then("visualizo anulacion exitosa terceros con el detalle completo {string} {string} {string} {string} {string} {string} {string} {string}")
    public void visualizoAnulacionExitosa(String monto, String nombre, String rutDestinatario,
                                          String banco, String tipoCuenta, String numeroCuenta,
                                          String mail, String comentario) {
        firmarPage.validarAnulacionExitosa(monto, nombre, rutDestinatario, banco, tipoCuenta, numeroCuenta, mail, comentario);
    }

}
