package stepsdefinitions.home;

import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import pages.home.NavegacionMenuPage;

public class NavegacionMenuSteps {
    NavegacionMenuPage navegacionMenu = new NavegacionMenuPage();

    @Then("visualizo la opcion Administrar perfiles al seleccionar icono de engranaje")
    public void visualizo_la_opcion_administrar_perfiles_en_el_selector_de_empresas() {
        navegacionMenu.visualizarAdmPerfiles();
    }

    @And("carga correctamente el home banking sin productos")
    public void cargaCorrectamenteElHomeBankingSinProductos() {
        navegacionMenu.comprobarCargaHomeSinProductos();
    }

    @Then("carga la opcion {string} del menu lateral")
    public void cargaLaOpcionDelMenuLateral(String opcion) {
        navegacionMenu.validarOpcionMenuLateral(opcion);
    }

    @Then("valido en la seccion {string} las opciones {string}")
    public void validoEnLaSeccionLasOpciones(String seccion, String opciones) {
        navegacionMenu.validarOpcionesPorCategorias(seccion, opciones);
    }

    @Then("valido boton activo de las opciones {string} de la categoria {string}")
    public void validoBotonActivoDeLasOpcionesDeLaCategoria(String opciones, String categoria) {
        navegacionMenu.validarBotonDeOpcionActivo(opciones,categoria);
    }

    @And("no visualizo la opcion Administrar perfiles al seleccionar icono de engranaje")
    public void noVisualizoLaOpcionAdministrarPerfilesAlSeleccionarIconoDeEngranaje() {
        navegacionMenu.noVisualizarAdmPerfiles();
    }

}
