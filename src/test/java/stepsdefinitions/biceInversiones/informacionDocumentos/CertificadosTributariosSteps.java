package stepsdefinitions.biceInversiones.informacionDocumentos;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import pages.biceInversiones.cajaInversiones.SaldosPage;
import pages.biceInversiones.informacionDocumentos.CertificadosTributariosPage;

public class CertificadosTributariosSteps {

    CertificadosTributariosPage certificadosTributariosPage = new CertificadosTributariosPage();

    @And("selecciono elige un anio tributario y valido periodos ordenados descendente")
    public void seleccionoEligeUnAnioTributarioYValidoPeriodosOrdenadosDescendente() throws Exception {
        certificadosTributariosPage.validarOrdenAniosTributarios();
    }

    @And("selecciono anio tributario {string}")
    public void seleccionoAnioTributario(String anioTributario) throws Exception {
        certificadosTributariosPage.presionarAnioTributario(anioTributario);
    }

    @And("presiono el boton pedir certificado del anio tributario")
    public void presionoElBotonPedirCertificadoDelAnioTributario() throws Exception {
        certificadosTributariosPage.presionarBtnPedirCertificadoTributario();
    }

    @And("presiono boton ir a resumen mensual")
    public void presionoBotonIrAResumenMensual() throws Exception {
        certificadosTributariosPage.presionarBtnIrResumenMensual();
    }

    @Then("valido mensaje {string} certificados tributarios")
    public void validoMensajeCertificadosTributarios(String titulo)  throws Exception {
        certificadosTributariosPage.validarTituloMensajeCertificadoTributario(titulo);
    }

    @And("valido texto en certificados tributarios")
    public void validoTextoEnCertificadosTributarios(String texto) throws Exception {
        certificadosTributariosPage.validarSubTituloMensajeCertificadoTributario(texto);
    }

    @And("visualizo el boton pedir certificado del anio tributario deshabilitado")
    public void visualizoElBotonPedirCertificadoDelAnioTributarioDeshabilitado() throws Exception {
        certificadosTributariosPage.visualizarBtnPedirCertificadoDeshabilitado();
    }

    @And("visualizo mensaje {string} certificados tributarios")
    public void visualizoMensajeCertificadosTributarios(String txt) throws Exception {
        certificadosTributariosPage.visualizarMsjCertificadoTributario(txt);
    }

    @And("solicito nuevamente certificado tributario de anio {string}")
    public void solicitoNuevamenteCertificadoTributarioDeAnio(String anio) throws Exception {
        certificadosTributariosPage.solicitarNuevamenteCertificado(anio);
    }
}
