package pages.tarjetas_credito.cupo_nacional;

import core.BasePage;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

public class FirmaPage extends BasePage {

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

    @FindBy(xpath = "(" + "//table//tbody//ds-status//p[normalize-space()='Para firmar'])[1]")
    private WebElement estadoParaFirmar;

    @FindBy(xpath = "//ds-response-message//h5[normalize-space()='No hay operaciones de pago de tarjetas de crédito']")
    private WebElement tituloSinFirmas;

    @FindBy(xpath = "//ds-response-message//div[contains(normalize-space(),'Cuando la empresa tenga operaciones de pago de tarjetas')]")
    private WebElement descripcionSinFirmas;

    @FindBy(xpath = "//ds-pagination2")
    private WebElement paginacion;

    @FindBy(xpath = "//ds-pagination2//button[normalize-space()='Siguiente']")
    private WebElement siguientePagina;

    @FindBy(xpath = "//ds-pagination2//ds-button[contains(@class,'page-number') and contains(@class,'active')]//span")
    private WebElement paginaActual;

    @FindBy(xpath = "//ds-pagination2//ds-button[contains(@class,'page-number')]//button")
    private List<WebElement> paginas;

    @FindBy(xpath = "//ds-callout//h6[normalize-space()='Considera que:']")
    private WebElement tituloCaducidad;

    @FindBy(xpath = "//ds-callout//p[contains(normalize-space(),'caducan posterior a')]")
    private WebElement mensajeCaducidad;

    @FindBy(xpath = "//ds-callout//strong[normalize-space()='15 días']")
    private WebElement plazoCaducidad;

    public void validacionEsquemaTablaContenido() {
        assertTrue(waitUntilElementIsInvisible(skeleton));

        String encabezados = getText(encabezado);

        assertTrue(encabezados.contains("Registro"), "Registro no encontrado");
        assertTrue(encabezados.contains("Titular"), "Titular no encontrado");
        assertTrue(encabezados.contains("N° de tarjeta"), "N° de tarjeta no encontrado");
        assertTrue(encabezados.contains("Monto"), "Monto no encontrado");
        assertTrue(encabezados.contains("Estado"), "Estado no encontrado");
    }

    public void validarSkeletonFirma() {
        assertElementDisplayed(skeletonPanel);
    }

    public void validarRespuestaFirma(String respuestaEsperada) {
        assertElementsNotDisplayed(skeletonPanel);
        assertTrue(waitAnyElementDisplayed(40, primeraOperacion, tituloSinFirmas));
        switch (respuestaEsperada) {
            case "con firmas pendientes":
                assertTrue(waitElementsAreVisible(operaciones), "No hay operaciones pendientes visibles");
                assertListNotEmpty(operaciones);
                assertListHaveText(operaciones);
                assertTrue(waitElementsAreVisible(estadosOperaciones));
                assertListNotEmpty(estadosOperaciones);
                assertAllElementsTextEquals(estadosOperaciones, "Para firmar");
                break;
            case "sin firmas pendientes":
                assertElementsDisplayed(tituloSinFirmas, descripcionSinFirmas);
                assertListEmpty(operaciones, "Se esperaban cero operaciones pendientes de firma");
                break;
            default:
                failTest("Respuesta de firma no soportada: " + respuestaEsperada);
        }
    }

    public void ajustarResolucionFirma(int ancho, int alto) {
        setDeviceSize(ancho, alto);
    }

    public void validarLineasEstadoFirma(int lineasEsperadas) {
        assertElementDisplayed(estadoParaFirmar);
        double alturaLinea = Double.parseDouble(estadoParaFirmar.getCssValue("line-height").replace("px", ""));
        assertTrue(alturaLinea > 0, "No se pudo medir la altura de línea de Para firmar");
        wait.until(d -> Math.round(estadoParaFirmar.getRect().getHeight() / alturaLinea) == lineasEsperadas);
        assertIntEquals(lineasEsperadas,
                (int) Math.round(estadoParaFirmar.getRect().getHeight() / alturaLinea));
    }

    public void avanzarPaginaFirma() {
        validarRespuestaFirma("con firmas pendientes");
        assertElementDisplayed(paginacion);
        scrollToBottom();
        scrollCenterElement(paginacion);
        assertElementTextEquals(paginaActual, "1");
        assertElementEnabled(siguientePagina);
        click(siguientePagina);
        assertTrue(waitElementContainsText(paginaActual, "2"));
        assertElementTextEquals(paginaActual, "2");
        validarRespuestaFirma("con firmas pendientes");
    }

    public void seleccionarUltimaPaginaFirma(int numeroEsperado) {
        assertElementDisplayed(paginacion);
        assertListNotEmpty(paginas, "No existe paginación en el panel de firma");
        // El caso legacy exige la página 3: no reemplazarla por la última disponible.
        assertElementTextEquals(paginas.getLast(), String.valueOf(numeroEsperado),
                "Los datos de prueba no tienen la última página esperada");
        scrollCenterElement(paginacion);
        click(paginas.getLast());
        assertTrue(waitElementContainsText(paginaActual, String.valueOf(numeroEsperado)));
        assertElementTextEquals(paginaActual, String.valueOf(numeroEsperado));
        assertFalse(siguientePagina.isEnabled(), "Siguiente debe estar deshabilitado en la última página");
        validarRespuestaFirma("con firmas pendientes");
    }

    public void validarMensajeCaducidad(String mensajeEsperado) {
        scrollToBottom();
        assertElementDisplayed(tituloCaducidad);
        scrollCenterElement(tituloCaducidad);
        assertElementsDisplayed(mensajeCaducidad, plazoCaducidad);
        assertElementTextEquals(mensajeCaducidad, mensajeEsperado);
    }
}
