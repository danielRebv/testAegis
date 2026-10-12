package pages.administrar_perfiles;

import core.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;
import java.util.Set;

public class UsuariosPerfilesPage extends BasePage {

    @FindBy(xpath = "//h5[text()='Administrar perfiles']")
    private WebElement lblTituloAdministrarPerfiles;

    @FindBy(id = "searchInput")
    private WebElement inputBusqueda;

    @FindBy(xpath = "//div[text()='Exportar datos']//ancestor::button")
    private WebElement btnExportarDatos;

    @FindBy(xpath = "//div[text()='Nuevo perfil']")
    private WebElement btnNuevoPerfil;

    @FindBy(xpath = "//table[@aria-describedby='Listado de perfiles']")
    private WebElement tablaListadoPerfiles;

    @FindBy(xpath = "//table[@aria-describedby='Listado de perfiles']//tbody[@class='table-body']//td[1]")
    private List<WebElement> listaDescripcionMovimientos;

    @FindBy(xpath = "//tbody[@class='table-body']//tr//td[1]")
    private List<WebElement> listNombrePerfiles;

    @FindBy(xpath = "//tbody[@class='table-body']//tr//td[2]")
    private List<WebElement> listRutPerfiles;

    @FindBy(xpath = "//tbody[@class='table-body']//tr//td[3]")
    private List<WebElement> listPefiles;

    @FindBy(xpath = "//tbody[@class='table-body']//tr//td[4]")
    private List<WebElement> listEstadosPerfiles;

    @FindBy(xpath = "//button[@aria-label='Cerrar buscador']")
    private WebElement btnEliminarBusqueda;

    @FindBy(xpath = "//span[@class='ds-tooltip']")
    private WebElement tooltipPerfiles;

    @FindBy(xpath = "//table//tbody//tr[1]//ds-button[@type='iconButton'][1]//button")
    private WebElement btnBloquearPerfil;

    @FindBy(xpath = "//span[text()='Nombre']//following-sibling::svg-icon")
    private WebElement btnOrdenarNombre;

    @FindBy(xpath = "//span[text()='RUT']//following-sibling::svg-icon")
    private WebElement btnOrdenarRut;

    @FindBy(xpath = "//ds-header-item[.//span[normalize-space()='Perfil']]")
    private WebElement btnFiltroPerfil;

    @FindBy(xpath = "//ds-header-item[.//span[normalize-space()='Estado']]")
    private WebElement btnFiltroEstado;

    @FindBy(xpath = "//label[@title='Apoderado']")
    private WebElement optFiltroApoderado;

    @FindBy(xpath = "//div[contains(text(),'Aplicar filtros')]")
    private WebElement btnAplicarFiltros;

    @FindBy(xpath = "//button[contains(@class,'z-type-secondary')][.//div[normalize-space()='Limpiar filtros']]")
    private WebElement btnLimpiarFiltros;

    @FindBy(xpath = "//label[@title='Activo']")
    private WebElement optFiltroActivo;

    @FindBy(xpath = "//span[text()='Siguiente']//ancestor::button")
    private WebElement btnSiguiente;

    @FindBy(xpath = "//ds-button[contains(@class,'page-number') and contains(@class,'active')]//span")
    private WebElement paginaActual;

    @FindBy(xpath = "//p[normalize-space()='Filas por página']/following-sibling::ds-dropdown")
    private WebElement ddlFilasPorPagina;

    @FindBy(xpath = "//p[normalize-space()='Filas por página']/following-sibling::ds-dropdown//span[contains(@class,'selected')]")
    private WebElement opcionFilasPorPaginaSeleccionada;

    @FindBy(xpath = "//tbody[@class='table-body']//tr")
    private List<WebElement> filasUsuarios;

    @FindBy(xpath = "//div[contains(@class,'filter-options') and contains(@class,'visible')]//input[@type='checkbox']")
    private List<WebElement> checkboxes;

    @FindBy(xpath = "(//table//button[contains(@class,'btn-iconButton')])[2]")
    private WebElement btnEliminar;

    public void validoSeccionUsuariosYPerfiles() throws Exception {
        assertElementDisplayed(lblTituloAdministrarPerfiles);
        assertElementDisplayed(inputBusqueda);
        assertElementDisplayed(btnExportarDatos);
        assertElementDisplayed(btnNuevoPerfil);
        assertElementDisplayed(tablaListadoPerfiles);
    }

    public void realizoBusquedaPerfiles(String texto) throws Exception {
        clear(inputBusqueda);
        write(inputBusqueda, texto);
        storedString = texto;
    }

    public void eliminoBusqueda() throws Exception {
        click(btnEliminarBusqueda);
    }

    public void validoResultadosBusqueda() throws Exception {
        String busqueda = storedString;
        assertFalse(listaDescripcionMovimientos.isEmpty(), "No se encontro resultados");
        for (WebElement element : listaDescripcionMovimientos) {
            scrollMoveToElement(element);
            assertTrue(element.getText().toLowerCase().contains(busqueda.toLowerCase()));
        }
    }

    public void validoTooltipsAdministrarPerfiles() throws Exception {
        hoverToElement(btnExportarDatos);
        assertElementTextEquals(tooltipPerfiles, "Descarga todos los datos de usuarios en formato PDF.");
        hoverToElement(btnNuevoPerfil);
        assertElementTextEquals(tooltipPerfiles, "¡Muy pronto!");
        hoverToElement(btnBloquearPerfil);
        assertElementTextEquals(tooltipPerfiles, "Bloquear");
    }

    public void validoOrdenamientoNombres() throws Exception {
        click(btnOrdenarNombre);
        click(btnOrdenarNombre);
        assertTextListSorted(true, listNombrePerfiles);
    }

    public void validoOrdenamientoRuts() throws Exception {
        click(btnOrdenarRut);
        assertRutListSorted(true, listRutPerfiles);
    }

    public void validoBotonExportarDeshabilitado() throws Exception {
        assertElementAttributeContains(btnExportarDatos, "disabled", "true");
    }

    public void validoResultadosFiltro(String filtro) throws Exception {
        List<WebElement> valoresFiltrados;
        if ("Activo".equals(filtro)) {
            valoresFiltrados = listEstadosPerfiles;
        } else if ("Apoderado".equals(filtro)) {
            valoresFiltrados = listPefiles;
        } else {
            throw new IllegalArgumentException("Filtro no soportado: " + filtro);
        }

        assertListNotEmpty(valoresFiltrados, "No se encontraron resultados para el filtro " + filtro);
        waitElementDisplayed(valoresFiltrados.getFirst());
        assertAllElementsTextEquals(valoresFiltrados, filtro);

    }

    public void seleccionoFiltro(String filtro) throws Exception {
        if (filtro.equals("Apoderado")) {
            click(btnFiltroPerfil);
            click(optFiltroApoderado);
        } else if (filtro.equals("Activo")) {
            click(btnFiltroEstado);
            click(optFiltroActivo);
        }
        click(btnAplicarFiltros);
    }

    public void validoPrimerPagina() throws Exception {
        if (isVisible(paginaActual, 2)) {
            assertElementTextEquals(paginaActual, "1");
            return;
        }

        assertListNotEmpty(filasUsuarios, "No se mostraron usuarios al aplicar el filtro");
    }

    public void validoCantidadMaximaUsuariosPorPagina(String cantidad) {
        int maximo = Integer.parseInt(cantidad);
        assertListNotEmpty(filasUsuarios, "No se mostraron usuarios en la tabla");
        assertTrue(
                filasUsuarios.size() <= maximo,
                "Se esperaban como máximo " + maximo + " usuarios, pero se mostraron " + filasUsuarios.size()
        );
    }

    public void cambioVisualizacionUsuariosPorPagina(String cantidad) {
        click(ddlFilasPorPagina);
        clickTagContainsDescendantText("li", cantidad);
        waitElementDisplayed(opcionFilasPorPaginaSeleccionada);
    }

    public void validoVisualizacionUsuariosPorPagina(String cantidad) {
        assertElementTextEquals(opcionFilasPorPaginaSeleccionada, cantidad);
    }

    public void avanzoPaginaUsuarios() {
        click(btnSiguiente);
        waitElementDisplayed(paginaActual);
    }

    public void validoPaginaActualUsuarios(String pagina) {
        assertElementTextEquals(paginaActual, pagina);
    }

    public void seleccionoFiltroPorPerfil() {
        click(btnFiltroPerfil);
    }

    public void seleccionoFiltroPorEstado() {
        click(btnFiltroEstado);
    }

    public void seleccionoCheckboxPerfil(String tipoPerfil) {
        seleccionoCheckboxFiltro(tipoPerfil, Set.of("Supervisor", "Apoderado", "Usuario"));
    }

    public void seleccionoCheckboxEstado(String estado) {
        seleccionoCheckboxFiltro(estado, Set.of("Activo", "Bloqueado"));
    }

    public void aplicoFiltros() {
        click(btnAplicarFiltros);
    }

    public void limpioFiltros() {
        click(btnLimpiarFiltros);
    }

    public void validoResultadosPerfil(String tipoPerfil) {
        validoResultadosExactos(listPefiles, tipoPerfil, "perfil");
    }

    public void validoResultadosEstado(String estado) {
        validoResultadosExactos(listEstadosPerfiles, estado, "estado");
    }

    public void seleccionoTodosLosPerfiles() {
        for (String perfil : List.of("Supervisor", "Apoderado", "Usuario")) {
            seleccionoCheckboxPerfil(perfil);
        }
    }

    public void seleccionoTodosLosEstados() {
        for (String estado : List.of("Activo", "Bloqueado")) {
            seleccionoCheckboxEstado(estado);
        }
    }

    public void validoResultadosConTodosLosPerfiles() {
        validoQueIncluyaValores(listPefiles, List.of("Supervisor", "Apoderado", "Usuario"), "perfiles");
    }

    public void validoResultadosConTodosLosEstados() {
        validoQueIncluyaValores(listEstadosPerfiles, List.of("Activo", "Bloqueado"), "estados");
    }

    public void validoQueNoHayFiltrosSeleccionados() {
        assertListNotEmpty(checkboxes, "No se mostraron las opciones de filtro");
        assertTrue(checkboxes.stream().noneMatch(WebElement::isSelected),
                "Hay filtros seleccionados después de limpiar"
        );
    }

    public void validoTooltipAccionEstado(String tooltipEsperado) {
        assertTextOnHover(btnBloquearPerfil, tooltipPerfiles, tooltipEsperado);
    }

    public void validoTooltipEliminarUsuario() {
        assertElementDisplayed(btnEliminar);
        assertTextOnHover(btnEliminar, tooltipPerfiles, "Eliminar perfil");
    }

    private void seleccionoCheckboxFiltro(String valor, Set<String> valoresPermitidos) {
        if (!valoresPermitidos.contains(valor)) {
            throw new IllegalArgumentException("Valor de filtro no soportado: " + valor);
        }

        WebElement checkbox = driver.findElement(
                By.xpath(
                        "//li[.//span[normalize-space()='" + valor + "']]//span[contains(@class,'customCheck')]"
                )
        );
        click(checkbox);
    }

    private void validoResultadosExactos(List<WebElement> valores, String esperado, String tipo) {
        assertListNotEmpty(valores, "No se encontraron resultados para el " + tipo + " " + esperado);
        waitElementDisplayed(valores.getFirst());
        assertAllElementsTextEquals(valores, esperado);
    }

    private void validoQueIncluyaValores(List<WebElement> valores, List<String> esperados, String tipo) {
        assertListNotEmpty(valores, "No se encontraron " + tipo + " en la tabla");
        List<String> actuales = getTexts(valores);
        for (String esperado : esperados) {
            assertTrue(actuales.contains(esperado), "No se encontró el valor esperado: " + esperado);
        }
    }

}
