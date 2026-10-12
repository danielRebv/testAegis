package pages.tarjetas_credito.cupo_nacional;

import core.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.Arrays;
import java.util.List;

public class ConsultarPage extends BasePage {

    @FindBy(xpath = "//ds-skeleton")
    private WebElement skeleton;

    @FindBy(xpath = "//table//thead")
    private WebElement encabezado;

    @FindBy(xpath = "//ds-skeleton[not(ancestor::*[@hidden])]")
    private WebElement skeletonPanel;

    @FindBy(xpath = "//table//tbody/tr[1]")
    private WebElement primeraOperacion;

    @FindBy(xpath = "//table//tbody/tr")
    private List<WebElement> operaciones;

    @FindBy(xpath = "//table//tbody//ds-status//p")
    private List<WebElement> estadosOperaciones;

    @FindBy(xpath = "//ds-response-message//h5[normalize-space()='No hay operaciones de pago de tarjetas de crédito']")
    private WebElement tituloSinDatos;

    @FindBy(xpath = "//ds-response-message//div[contains(normalize-space(),'Cuando la empresa tenga operaciones de pago de tarjetas')]")
    private WebElement descripcionSinDatos;

    @FindBy(xpath = "//ds-header-item//div[contains(@class,'filter-label')][.//span[normalize-space()='Estado']]")
    private WebElement filtroEstado;

    @FindBy(xpath = "//ds-header-item//button[normalize-space()='Aplicar filtros']")
    private WebElement aplicarFiltros;

    @FindBy(xpath = "//ds-header-item//button[normalize-space()='Limpiar filtros']")
    private WebElement limpiarFiltros;

    @FindBy(xpath = "//ds-header-item//div[contains(@class,'filter-overlay')]")
    private WebElement overlayFiltroEstado;

    @FindBy(xpath = "//ds-header-item//input[@type='checkbox']")
    private List<WebElement> opcionesEstado;

    private By opcionEstado(String estado) {
        return By.xpath("//ds-header-item//input[@id='" + estado + "']");
    }

    private By labelEstado(String estado) {
        return By.xpath("//ds-header-item//label[@for='" + estado + "']");
    }

    public void validacionEsquemaTablaContenido() {
        assertTrue(waitUntilElementIsInvisible(skeleton));

        String encabezados = getText(encabezado);

        assertTrue(encabezados.contains("Registro"), "Registro no encontrado");
        assertTrue(encabezados.contains("Titular"), "Titular no encontrado");
        assertTrue(encabezados.contains("N° de tarjeta"), "N° de tarjeta no encontrado");
        assertTrue(encabezados.contains("Monto"), "Monto no encontrado");
        assertTrue(encabezados.contains("Estado"), "Estado no encontrado");
        assertTrue(encabezados.contains("Comprobante"), "Comprobante no encontrado");
    }

    public void validarSkeletonConsulta() {
        assertElementDisplayed(skeletonPanel);
    }

    public void validarRespuestaConsulta(String respuestaEsperada) {
        esperarRespuestaConsulta();
        switch (respuestaEsperada) {
            case "con datos":
                assertTrue(waitElementsAreVisible(operaciones), "No hay operaciones de pago visibles");
                assertListNotEmpty(operaciones);
                assertListHaveText(operaciones);
                break;
            case "sin datos":
                assertElementsDisplayed(tituloSinDatos, descripcionSinDatos);
                assertListEmpty(operaciones, "Se esperaban cero operaciones de pago");
                break;
            default:
                failTest("Respuesta de consulta no soportada: " + respuestaEsperada);
        }
    }

    private void esperarRespuestaConsulta() {
        assertElementsNotDisplayed(skeletonPanel);
        assertTrue(waitAnyElementDisplayed(40, primeraOperacion, tituloSinDatos));
    }

    public void seleccionarEstadosConsulta(String estados) {
        seleccionarEstadosConsulta(Arrays.stream(estados.split(","))
                .map(String::trim)
                .toList());
    }

    public void seleccionarEstadosConsulta(List<String> estados) {
        esperarRespuestaConsulta();
        click(filtroEstado);
        assertElementDisplayed(aplicarFiltros);
        assertListNotEmpty(opcionesEstado, "No se mostraron las opciones de estado");
        assertListNotEmpty(estados, "Debe indicarse al menos un estado");
        List<String> disponibles = opcionesEstado.stream()
                .map(opcion -> opcion.getDomAttribute("id")).toList();
        assertTrue(disponibles.containsAll(estados), "Estado no disponible en el filtro: " + estados);
        for (String estado : disponibles) {
            By opcionEstado = opcionEstado(estado);
            boolean seleccionado = estados.contains(estado);
            if (driver.findElement(opcionEstado).isSelected() != seleccionado) {
                click(driver.findElement(labelEstado(estado)));
            }
            // El componente recrea los checkbox al seleccionar: resolver el input nuevamente.
            wait.until(ExpectedConditions.elementSelectionStateToBe(opcionEstado, seleccionado));
            if (seleccionado) {
                assertCheckboxSelected(driver.findElement(opcionEstado));
            } else {
                assertCheckboxNotSelected(driver.findElement(opcionEstado));
            }
        }
        click(aplicarFiltros);
        assertElementsNotDisplayed(aplicarFiltros);
    }

    public void validarEstadosConsulta(String estados, String respuestaEsperada) {
        validarEstadosConsulta(
                Arrays.stream(estados.split(","))
                        .map(String::trim)
                        .toList(),
                respuestaEsperada);
    }

    public void validarEstadosConsulta(List<String> estadosPermitidos, String respuestaEsperada) {
        validarRespuestaConsulta(respuestaEsperada);
        if ("con datos".equals(respuestaEsperada)) {
            assertTrue(waitElementsAreVisible(estadosOperaciones), "No se mostraron estados de operaciones");
            assertListNotEmpty(estadosOperaciones);
            assertAllElementsMatch(estadosOperaciones,
                    estado -> estadosPermitidos.contains(getText(estado)));
        }
    }

    public void limpiarEstadosConsulta() {
        esperarRespuestaConsulta();
        click(filtroEstado);
        assertElementDisplayed(limpiarFiltros);
        assertListNotEmpty(opcionesEstado);
        assertTrue(opcionesEstado.stream().anyMatch(WebElement::isSelected),
                "No había filtros seleccionados para limpiar");
        click(limpiarFiltros);
        assertElementsNotDisplayed(limpiarFiltros);
        esperarRespuestaConsulta();
        click(filtroEstado);
        assertElementDisplayed(limpiarFiltros);
        assertListNotEmpty(opcionesEstado);
        for (WebElement opcion : opcionesEstado) {
            assertCheckboxNotSelected(opcion);
        }
        click(overlayFiltroEstado);
        assertElementsNotDisplayed(limpiarFiltros);
    }
}
