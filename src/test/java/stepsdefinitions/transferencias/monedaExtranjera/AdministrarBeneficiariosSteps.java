package stepsdefinitions.transferencias.monedaExtranjera;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import pages.transferencias.monedaExtranjera.AdministrarBeneficiariosPage;

public class AdministrarBeneficiariosSteps {

    AdministrarBeneficiariosPage administrarBeneficiariosPage = new AdministrarBeneficiariosPage();

    @And("valido acceso a la page administracion beneficiarios")
    public void txtAdministracionBeneficiario() {
        administrarBeneficiariosPage.txtAdministracionBeneficiario();
    }

    @And("busco beneficiario por su tipo {string}")
    public void buscarRutSearchAdminBeneficiario(String txt) {
        administrarBeneficiariosPage.clicSearchNumCuenta(txt);
    }

    @And("elimino beneficiario desde menu de acciones")
    public void eliminamosBeneficiarioTresPuntos() {
        administrarBeneficiariosPage.eliminamosBeneficiarioTresPuntos();
    }

    @And("visualizo mensaje de eliminacion exitosa")
    public void validarMensajeYContinuarEliminacion() {
        administrarBeneficiariosPage.validarMensajeYContinuarEliminacion();
    }

    @And("valido la busqueda del beneficiario")
    public void validoBusqueda() {
        administrarBeneficiariosPage.validoBusquedaBeneficario();
    }

    @And("elimino beneficiario desde link eliminar")
    public void eliminoBeneficiarioLink() {
        administrarBeneficiariosPage.eliminoBeneficiarioLink();
    }

    @And("ordeno beneficiarios por nombre")
    public void ordenBeneficiarioPorNombre() {
        administrarBeneficiariosPage.ordenarBeneficiariosPorNombre();
    }

    @And("visualizo beneficiarios ordenados correctamente")
    public void visualizoBeneficiariosOrdenadosCorrectamente() {
        administrarBeneficiariosPage.validarOrdenListaPorNombre();
    }

    @And("visualizo beneficiarios ordenados correctamente las cuentas")
    public void visualizacionBeneficiariosOrdenadosLasCuenta() {
        administrarBeneficiariosPage.validarOrdenListaPorNumeroCuenta();
    }

    @And("verifico si se aplican los filtros de acuerdo al tipo de moneda {string}")
    public void verificoSiSeAplicanLosFiltrosDeAcuerdoAlTipoDeMoneda(String moneda) {
        administrarBeneficiariosPage.validarFiltroPorMoneda(moneda);
    }

    @And("ordeno beneficiarios por numero de cuenta")
    public void ordenoBeneficiarioPorNumeroDeCuenta() {
        administrarBeneficiariosPage.presionarBtnOrdenNumeroCuenta();
    }

    @And("ordeno beneficiarios por moneda {string}")
    public void ordenBeneficiarioPorMoneda(String moneda) {
        administrarBeneficiariosPage.ordenarBeneficiariosPorMoneda(moneda);
    }

    @Then("visualizo resultado de busqueda correctamente del beneficiario {string} {string} {string} {string}")
    public void visualizoResultadoBusquedaCorrectamenteDelBeneficiario(
            String nombre, String numeroCuenta, String moneda, String banco) {
        administrarBeneficiariosPage.visualizarResultadoBusquedaBeneficiario(nombre, numeroCuenta, moneda, banco);
    }


}

