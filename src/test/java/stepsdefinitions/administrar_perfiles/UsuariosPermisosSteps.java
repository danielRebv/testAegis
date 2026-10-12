package stepsdefinitions.administrar_perfiles;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import pages.administrar_perfiles.UsuariosPerfilesPage;

public class UsuariosPermisosSteps {

    UsuariosPerfilesPage usuariosPerfilesPage = new UsuariosPerfilesPage();

    @And("valido que aparece la seccion administrar perfiles correctamente")
    public void validoSeccionAdministrarPerfiles() throws Exception {
        usuariosPerfilesPage.validoSeccionUsuariosYPerfiles();
    }

    @And("completo la busqueda de perfiles con {string}")
    public void realizoBusquedaPerfiles(String busqueda) throws Exception {
        usuariosPerfilesPage.realizoBusquedaPerfiles(busqueda);
    }

    @And("valido los resultados de la busqueda de perfiles")
    public void validoResultadosBusqueda() throws Exception {
        usuariosPerfilesPage.validoResultadosBusqueda();
    }

    @And("limpio el filtro de busqueda")
    public void seleccionoEliminarBusqueda() throws Exception {
        usuariosPerfilesPage.eliminoBusqueda();
    }

    @And("valido los tooltips de los botones en perfiles")
    public void validoTooltipsAdministrarPerfiles() throws Exception {
        usuariosPerfilesPage.validoTooltipsAdministrarPerfiles();
    }

    @And("valido orden del campo nombre en perfilamiento")
    public void validoOrdenamientoNombres() throws Exception {
        usuariosPerfilesPage.validoOrdenamientoNombres();
    }

    @And("valido orden del campo rut en perfilamiento")
    public void validoOrdenamientoRuts() throws Exception {
        usuariosPerfilesPage.validoOrdenamientoRuts();
    }

    @And("valido boton 'Exportar' deshabilitado en perfilamiento")
    public void validoExportarDeshabilitado() throws Exception {
        usuariosPerfilesPage.validoBotonExportarDeshabilitado();
    }

    @And("selecciono el filtro {string} en perfilamiento")
    public void seleccionoFiltro(String filtro) throws Exception {
        usuariosPerfilesPage.seleccionoFiltro(filtro);
    }

    @And("valido los resultados del filtro {string} en perfilamiento")
    public void validoResultadosFiltro(String filtro) throws Exception {
        usuariosPerfilesPage.validoResultadosFiltro(filtro);
    }

    @And("valido que se encuentre en la primer pagina")
    public void validoPrimerPagina() throws Exception {
        usuariosPerfilesPage.validoPrimerPagina();
    }

    @And("valido que se muestren como maximo {string} usuarios por pagina")
    public void validoCantidadMaximaUsuariosPorPagina(String cantidad) {
        usuariosPerfilesPage.validoCantidadMaximaUsuariosPorPagina(cantidad);
    }

    @And("cambio la visualizacion de usuarios por pagina a {string} registros")
    public void cambioVisualizacionUsuariosPorPagina(String cantidad) {
        usuariosPerfilesPage.cambioVisualizacionUsuariosPorPagina(cantidad);
    }

    @And("valido que la visualizacion de usuarios cambie a {string} registros")
    public void validoVisualizacionUsuariosPorPagina(String cantidad) {
        usuariosPerfilesPage.validoVisualizacionUsuariosPorPagina(cantidad);
    }

    @And("avanzo a la siguiente pagina de usuarios")
    public void avanzoPaginaUsuarios() {
        usuariosPerfilesPage.avanzoPaginaUsuarios();
    }

    @And("valido que la pagina actual de usuarios sea {string}")
    public void validoPaginaActualUsuarios(String pagina) {
        usuariosPerfilesPage.validoPaginaActualUsuarios(pagina);
    }

    @And("selecciono filtrar por perfil de usuario")
    public void seleccionoFiltroPorPerfil() {
        usuariosPerfilesPage.seleccionoFiltroPorPerfil();
    }

    @And("selecciono checkbox tipo perfil de usuario {string}")
    public void seleccionoCheckboxPerfil(String tipoPerfil) {
        usuariosPerfilesPage.seleccionoCheckboxPerfil(tipoPerfil);
    }

    @And("selecciono filtrar por estado de usuario")
    public void seleccionoFiltroPorEstado() {
        usuariosPerfilesPage.seleccionoFiltroPorEstado();
    }

    @And("selecciono checkbox tipo estado de usuario {string}")
    public void seleccionoCheckboxEstado(String estado) {
        usuariosPerfilesPage.seleccionoCheckboxEstado(estado);
    }

    @And("aplico los filtros de usuarios")
    public void aplicoFiltrosUsuarios() {
        usuariosPerfilesPage.aplicoFiltros();
    }

    @And("limpio los filtros de usuarios")
    public void limpioFiltrosUsuarios() {
        usuariosPerfilesPage.limpioFiltros();
    }

    @And("selecciono todos los tipos de perfil de usuario")
    public void seleccionoTodosLosPerfiles() {
        usuariosPerfilesPage.seleccionoTodosLosPerfiles();
    }

    @And("selecciono todos los tipos de estado de usuario")
    public void seleccionoTodosLosEstados() {
        usuariosPerfilesPage.seleccionoTodosLosEstados();
    }

    @Then("valido que la tabla muestre solo el perfil de usuario {string}")
    public void validoResultadosPerfil(String tipoPerfil) {
        usuariosPerfilesPage.validoResultadosPerfil(tipoPerfil);
    }

    @Then("valido que la tabla muestre solo el estado de usuario {string}")
    public void validoResultadosEstado(String estado) {
        usuariosPerfilesPage.validoResultadosEstado(estado);
    }

    @Then("valido que la tabla muestre todos los perfiles de usuario")
    public void validoTodosLosPerfiles() {
        usuariosPerfilesPage.validoResultadosConTodosLosPerfiles();
    }

    @Then("valido que la tabla muestre todos los estados de usuario")
    public void validoTodosLosEstados() {
        usuariosPerfilesPage.validoResultadosConTodosLosEstados();
    }

    @Then("valido que no haya filtros de usuarios seleccionados")
    public void validoFiltrosLimpios() {
        usuariosPerfilesPage.validoQueNoHayFiltrosSeleccionados();
    }

    @Then("valido el tooltip de accion de usuario {string}")
    public void validoTooltipAccionEstado(String tooltip) {
        usuariosPerfilesPage.validoTooltipAccionEstado(tooltip);
    }

    @Then("valido el tooltip para eliminar usuario")
    public void validoTooltipEliminarUsuario() {
        usuariosPerfilesPage.validoTooltipEliminarUsuario();
    }

}
