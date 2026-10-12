package pages.transferencias.terceros;

import core.BasePage;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.time.Duration;
import java.util.List;

public class AdministrarBeneficiariosPage extends BasePage {

    @FindBy(xpath = "//h5[text()='Administrar beneficiarios']")
    private WebElement ttlAdministrarBeneficiarios;

    @FindBy(xpath = "//h5[text()='Aún no tienes beneficiarios guardados']")
    private WebElement ttlSinBeneficiariosGuardados;

    @FindBy(xpath = "//bice-table")
    private WebElement tblBeneficiarios;

    @FindBy(xpath = "//bice-table//div[contains(@class,'data-row')]")
    private List<WebElement> listaBeneficiarios;

    @FindBy(xpath = "//bice-table//div[contains(@class,'data-row')]//div[contains(@class,'cell nombre-beneficiario')]")
    private List<WebElement> listaBeneficiariosNombre;

    @FindBy(id = "searchInput")
    private WebElement inputBucarNombreRut;

    @FindBy(xpath = "//p[text()='Nombre o razón social']/following::p[1]")
    private WebElement valorNombreRazonSocial;

    @FindBy(xpath = "//p[text()='RUT']/following::p[1]")
    private WebElement valorRut;

    @FindBy(xpath = "//div[normalize-space(.)='Nombre' and @class='text']/..//*[name()='svg']")
    private WebElement btnOrdenColNombre;

    @FindBy(xpath = "//div[contains(@class,'nombre-beneficiario')]")
    private List<WebElement> listaNombreBeneficiarios;

    @FindBy(xpath = "//div[normalize-space(.)='RUT' and @class='text']/..//*[name()='svg']")
    private WebElement btnOrdenColRut;

    @FindBy(xpath = "//div[contains(@class,'rut-beneficiario')]")
    private List<WebElement> listaRutBeneficiarios;

    @FindBy(xpath = "//div[normalize-space(.)='N° de cuenta' and @class='text']/..//*[name()='svg']")
    private WebElement btnOrdenColNumCta;

    @FindBy(xpath = "//div[contains(@class,'numero-cuenta-beneficiario')]")
    private List<WebElement> listaNumCtaBeneficiarios;

    @FindBy(xpath = "//button[@aria-label=\"Cerrar buscador\"]")
    private WebElement btnLimpiarBusqueda;

    @FindBy(xpath = "//img[@tooltip=\"Eliminar beneficiario\"]")
    private List<WebElement> listaEliminarBeneficiarios;

    @FindBy(xpath = "//h5[text()='No pudimos mostrarte los beneficiarios guardados']")
    private WebElement msjErrorBeneficiarios;

    @FindBy(xpath = "//h5[text()='En este momento, no podemos mostrarte los beneficiarios guardados']")
    private WebElement msjErrorBeneficiariosServicio;

    @FindBy(xpath = "//span[text()='Volver a intentar']/ancestor::button")
    private WebElement btnVolverAintentar;

    @FindBy(xpath = "//bice-ml-select[@label=\"Filas por página\"]//div[@class=\"selector\"]")
    private WebElement selectPaginador;

    @FindBy(xpath = "(//bice-ml-select-option)[last()]")
    private WebElement selectMaxFilas;

    @FindBy(xpath = "//li[normalize-space(.)='Siguiente' and not(contains(@class,'disabled'))]")
    private WebElement btnSiguienteActivo;

    @FindBy(xpath = "//li[contains(@class,'page')]")
    private List<WebElement> listaPaginas;

    @FindBy(xpath = "//span[normalize-space(.)='Creado por']/..//*[name()='svg']")
    private WebElement btnCreadoPor;

    @FindBy(xpath = "//div[text()=' Aplicar filtros ']/ancestor::button")
    private WebElement btnAplicarFiltros;

    @FindBy(xpath = "//input[@id=\"Por mí\"]/..//span[@class='customCheck']")
    private WebElement checkPorMi;

    @FindBy(xpath = "//input[@id=\"Por otros\"]/..//span[@class='customCheck']")
    private WebElement checkPorOtros;

    @FindBy(xpath = "//div[text()=' Limpiar filtros ']/ancestor::button")
    private WebElement btnLimpiarFiltros;

    public void validarPantallaAdmTerceros() {
        if (isVisible(tblBeneficiarios, 5)) {
            assertElementsDisplayed(ttlAdministrarBeneficiarios, inputBucarNombreRut, tblBeneficiarios);
            listText = getTexts(listaBeneficiariosNombre);
        } else if (isVisible(ttlSinBeneficiariosGuardados, 1)) {
            failTest("Cliente sin Beneficiarios Guardados");
        } else {
            failTest("Error al intentar validar beneficiarios guardados");
        }
    }

    public void validarClienteSinBeneficiarios() {
        assertElementsDisplayed(ttlSinBeneficiariosGuardados);
    }

    public void ingresoTxtEnBuscador(String txt) {
        write(inputBucarNombreRut, txt);
    }

    public void ingresarBusquedaValidarOrdenAscColumnaNombre(String nombre) {
        write(inputBucarNombreRut, nombre);
        assertTextListSorted(true, listaNombreBeneficiarios);
    }

    public void ingresarBusquedaValidarOrdenAscColumnaRut(String rut) {
        write(inputBucarNombreRut, rut);
        assertRutListSorted(true, listaRutBeneficiarios);
    }

    public void presionarBtnValidarOrdenAscColumnaNombre() {
        click(btnOrdenColNombre);
        espera(Duration.ofMillis(500));
        assertTextListSorted(true, listaNombreBeneficiarios);
    }

    public void presionarBtnValidarOrdenAscColumnaRut() {
        click(btnOrdenColRut);
        espera(Duration.ofMillis(500));
        assertRutListSorted(true, listaRutBeneficiarios);
    }

    public void presionarBtnValidarOrdenAscColumnaNumCta() {
        click(btnOrdenColNumCta);
        espera(Duration.ofMillis(500));
        assertNumericListSorted(true, listaNumCtaBeneficiarios);
    }

    public void validarListaPorDefectoAlIngresarTxt(String txt) {
        write(inputBucarNombreRut, txt);
        assertListEquals(listText, getTexts(listaBeneficiariosNombre), "La lista no coincide con la esperada");
    }

    public void validarListaPorDefectoAlLimpiarBusqueda() {
        click(btnLimpiarBusqueda);
        assertListEquals(listText, getTexts(listaBeneficiariosNombre), "La lista no coincide con la esperada");
    }

    public void validarListaVaciaAlIngresarTxt(String txt) {
        write(inputBucarNombreRut, txt);
        assertListEmpty(listaBeneficiarios, "Se encontraron beneficiarios, se espera lista vacía");
    }

    public void validarInformacionPrimerBeneficiario() {
        assertListNotEmpty(listaBeneficiarios, "Lista beneficiarios esta vacía, revisar dato");
        click(listaBeneficiarios.get(0));
        espera(Duration.ofMillis(1000));
        assertElementsDisplayed(valorNombreRazonSocial, valorRut);
    }

    public void validarPaginador(String numDefecto) {
        assertElementTextEquals(selectPaginador, numDefecto, "Paginador");
        scrollElementActions(selectPaginador);
    }

    public void seleccionarPaginas() {
        for (WebElement listaPagina : listaPaginas) {
            scrollElementActions(listaPagina);
            click(listaPagina);
            scrollElementActions(ttlAdministrarBeneficiarios);
            espera(Duration.ofSeconds(2));
        }
    }

    public void seleccionarMaximoFilas() {
        click(selectPaginador);
        click(selectMaxFilas);
        scrollToBottom();
    }

    public void validarBeneficiariosCreadosPorMiYOtros(String ckb) {
        scrollToTop();
        click(btnCreadoPor);
        switch (ckb.toLowerCase()) {
            case "por mí":
            case "por mi":
                click(checkPorMi);
                break;
            case "por otros":
                click(checkPorOtros);
                break;
            default:
                failTest("Opción ingresada no se encuentra, revisar");
        }
        click(btnAplicarFiltros);
        scrollToBottom();
    }

    public void limpiarFiltrosCreadosPor() {
        click(btnCreadoPor);
        click(btnLimpiarFiltros);
    }

}
