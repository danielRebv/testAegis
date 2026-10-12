package stepsdefinitions.transferencias.terceros;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import pages.transferencias.terceros.AdministrarBeneficiariosPage;

public class AdministrarBeneficiariosSteps {

    AdministrarBeneficiariosPage administrarBeneficiariosPage = new AdministrarBeneficiariosPage();

    @And("valido pantalla administrar beneficiarios a terceros")
    public void validoPantallaAdministrarBeneficiariosATerceros() {
        administrarBeneficiariosPage.validarPantallaAdmTerceros();
    }

    @And("ingreso {string} en busca por nombre o rut")
    public void ingresoEnBuscaPorNombreORut(String txt) {
        administrarBeneficiariosPage.ingresoTxtEnBuscador(txt);
    }

    @And("ingreso {string} en buscador y valido orden ascendente de columna nombre en administrar beneficiarios a terceros")
    public void ingresoEnBuscadorYValidoOrdenAscendenteDeColumnaNombreEnAdministrarBeneficiariosATerceros(String nombre) {
        administrarBeneficiariosPage.ingresarBusquedaValidarOrdenAscColumnaNombre(nombre);
    }

    @And("ingreso {string} en buscador y valido orden ascendente de columna rut en administrar beneficiarios a terceros")
    public void ingresoEnBuscadorYValidoOrdenAscendenteDeColumnaRutEnAdministrarBeneficiariosATerceros(String rut) {
        administrarBeneficiariosPage.ingresarBusquedaValidarOrdenAscColumnaRut(rut);
    }

    @And("presiono boton nombre y valido orden ascendente de columna en administrar beneficiarios a terceros")
    public void presionoBotonNombreYValidoOrdenAscendenteDeColumnaEnAdministrarBeneficiariosATerceros() {
        administrarBeneficiariosPage.presionarBtnValidarOrdenAscColumnaNombre();
    }

    @And("presiono boton rut y valido orden ascendente de columna en administrar beneficiarios a terceros")
    public void presionoBotonRutYValidoOrdenAscendenteDeColumnaEnAdministrarBeneficiariosATerceros() {
        administrarBeneficiariosPage.presionarBtnValidarOrdenAscColumnaRut();
    }

    @And("presiono boton numero de cuenta y valido orden ascendente de columna en administrar beneficiarios a terceros")
    public void presionoBotonNumeroDeCuentaYValidoOrdenAscendenteDeColumnaEnAdministrarBeneficiariosATerceros() {
        administrarBeneficiariosPage.presionarBtnValidarOrdenAscColumnaNumCta();
    }

    @Then("valido la informacion del primer beneficiario de la lista")
    public void validoLaInformacionDelPrimerBeneficiarioDeLaLista() {
        administrarBeneficiariosPage.validarInformacionPrimerBeneficiario();
    }

    @Then("valido pantalla aun no tienes beneficiarios guardados")
    public void validoPantallaAunNoTienesBeneficiariosGuardados() {
        administrarBeneficiariosPage.validarClienteSinBeneficiarios();
    }

    @Then("valido que al ingresar {string} queda lista desplegada por defecto")
    public void validoQueAlIngresarQuedaListaDesplegadaPorDefecto(String txt) {
        administrarBeneficiariosPage.validarListaPorDefectoAlIngresarTxt(txt);
    }

    @And("presiono boton limpiar busqueda y valido lista desplegada por defecto")
    public void presionoBotonLimpiarBusquedaYValidoListaDesplegadaPorDefecto() {
        administrarBeneficiariosPage.validarListaPorDefectoAlLimpiarBusqueda();
    }

    @Then("valido que al ingresar {string} lista viene vacia")
    public void validoQueAlIngresarListaVieneVacia(String txt) {
        administrarBeneficiariosPage.validarListaVaciaAlIngresarTxt(txt);
    }

    @And("valido paginador con numero {string} por defecto")
    public void validoPaginadorConNumeroPorDefecto(String numDefecto) {
        administrarBeneficiariosPage.validarPaginador(numDefecto);
    }

    @And("selecciono las paginas en pantalla administrar beneficiarios")
    public void seleccionoLasPaginasEnPantallaAdministrarBeneficiarios() {
        administrarBeneficiariosPage.seleccionarPaginas();
    }

    @Then("selecciono el maximo de filas en pantalla administrar beneficiarios")
    public void seleccionoElMaximoDeFilasEnPantallaAdministrarBeneficiarios() {
        administrarBeneficiariosPage.seleccionarMaximoFilas();
    }

    @Then("valido beneficiarios creados {string}")
    public void validoBeneficiariosCreados(String ckb) {
        administrarBeneficiariosPage.validarBeneficiariosCreadosPorMiYOtros(ckb);
    }

    @And("limpio filtros en creados por")
    public void limpioFiltrosEnCreadosPor() {
        administrarBeneficiariosPage.limpiarFiltrosCreadosPor();
    }



}
