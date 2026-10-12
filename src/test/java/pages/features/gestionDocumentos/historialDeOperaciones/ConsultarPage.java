package pages.features.gestionDocumentos.historialDeOperaciones;

import core.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.WebDriverWait;
import pages.home.HomePage;
import utils.database.DatabaseManager;

import java.time.Duration;
import java.time.LocalDate;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

public class ConsultarPage extends BasePage {

    HomePage homePage =  new HomePage();

    @FindBy(xpath = "//table/tbody/tr[contains(@class,'content-row')]")
    private List<WebElement> listaFilasTabla;

    @FindBy(css = "table thead span")
    private List<WebElement> listaNombreColumnas;

    @FindBy(xpath = "//table//thead//span[text()='Registro']")
    private WebElement nombreColumnaRegistro;

    @FindBy(xpath = "//table//thead//span[text()='Pago']")
    private WebElement nombreColumnaPago;

    @FindBy(xpath = "//table//thead//span[text()='Tipo']")
    private WebElement nombreColumnaTipo;

    @FindBy(xpath = "//table//thead//span[text()='Cuenta cargo']")
    private WebElement nombreColumnaCuentaCargo;

    @FindBy(xpath = "//table//thead//span[text()='Monto']")
    private WebElement nombreColumnaMonto;

    @FindBy(xpath = "//table/tbody/tr[contains(@class,'content-row')]/td[1]")
    private List<WebElement> listaNumeroOperaciones;

    @FindBy(xpath = "//table/tbody/tr[contains(@class,'content-row')]/td[2]")
    private List<WebElement> listaFechasRegistro;

    @FindBy(xpath = "//table/tbody/tr[contains(@class,'content-row')]/td[3]")
    private List<WebElement> listaFechasPago;

    @FindBy(xpath = "//table/tbody/tr[contains(@class,'content-row')]/td[4]")
    private List<WebElement> listaTipos;

    @FindBy(xpath = "//table/tbody/tr[contains(@class,'content-row')]/td[5]")
    private List<WebElement> listaBeneficiarios;

    @FindBy(xpath = "//table/tbody/tr[contains(@class,'content-row')]/td[6]")
    private List<WebElement> listaCuentasCargo;

    @FindBy(xpath = "//table/tbody/tr[contains(@class,'content-row')]/td[7]")
    private List<WebElement> listaMontos;

    @FindBy(xpath = "//button[@aria-label=\"Open calendar\"]")
    private WebElement btnAbrirCalendario;

    @FindBy(xpath = "//div[@class=\"month-selector\"]//ds-droplist")
    private WebElement droplistMeses;

    @FindBy(xpath = "//div[@class=\"year-selector\"]//ds-droplist")
    private WebElement droplistAnios;

    @FindBy(xpath = "//button[normalize-space(.)='Buscar']")
    private WebElement btnBuscar;

    @FindBy(xpath = "//div[contains(@class,'filters')]//div[@class=\"ds-selector selected\"]")
    private WebElement dropdownEligeOperacion;

    @FindBy(xpath = "//ds-pagination2//div[@class=\"ds-selector selected\"]")
    private WebElement dropdownPaginador;

    @FindBy(xpath = "//ul[contains(@class,'options')]//li")
    private List<WebElement> listaPaginador;

    public void validoTablaDeMovimientos() {
        assertListNotEmpty(listaFilasTabla, "No se visualizan movimientos en" +
                "'Histórico de transferencias y pagos'");
    }

    public void validarColumnasConValores() {
        assertElementsListDisplayed(listaNombreColumnas);
        assertElementsDisplayed(nombreColumnaRegistro, nombreColumnaPago,
                nombreColumnaTipo, nombreColumnaCuentaCargo, nombreColumnaMonto);
        assertListHaveText(listaFechasRegistro);
        assertListHaveText(listaFechasPago);
        assertListHaveText(listaTipos);
        assertListHaveText(listaBeneficiarios);
        assertListHaveText(listaCuentasCargo);
        assertListHaveText(listaMontos);
    }

    public void seleccionarFechasEnCalendario(String fechaDesde, String fechaHasta) {
        homePage.cerrarMenuLateral();

        clickJs(btnAbrirCalendario);

        selectCalendarMonth(droplistMeses, fechaDesde);
        selectCalendarYear(droplistAnios, fechaDesde);
        clickCalendarDay("td", fechaDesde);

        selectCalendarMonth(droplistMeses, fechaHasta);
        selectCalendarYear(droplistAnios, fechaHasta);
        clickCalendarDay("td", fechaHasta);

        click(btnBuscar);
        espera(Duration.ofSeconds(2));
    }

    public void seleccionarRangoFecha(String rango) {
        LocalDate fechaHasta = LocalDate.now();
        LocalDate fechaDesde;
        switch (rango.toLowerCase()) {
            case "25 días" ->
                    fechaDesde = fechaHasta.minusDays(25);
            case "2 meses" ->
                    fechaDesde = fechaHasta.minusMonths(2);
            case "4 meses" ->
                    fechaDesde = fechaHasta.minusMonths(4);
            case "6 meses" ->
                    fechaDesde = fechaHasta.minusMonths(6);
            case "1 año" ->
                    fechaDesde = fechaHasta.minusYears(1);
            default ->
                    throw new IllegalArgumentException(
                            "Rango no soportado: " + rango
                    );
        }

        seleccionarFechasEnCalendario(
                formatDate(fechaDesde),
                formatDate(fechaHasta)
        );
    }


    public void validoOrdenFechasRegistroDescendente() {
        assertElementsListDisplayed(listaFechasRegistro);
        assertDateListSortedWithPattern(false, listaFechasRegistro, "dd/MM/uuuu");
    }

    public void seleccionarMaxPaginador() {
        if (isVisible(dropdownPaginador,2)){
            clickJs(dropdownPaginador);
            espera(Duration.ofSeconds(1));
            clickJs(listaPaginador.getLast());
        }
    }

    public void seleccionarOperacion(String operacion) {
        click(dropdownEligeOperacion);
        clickTagNormalizeSpace("li", operacion);

        click(btnBuscar);
    }


    public void validarTransferenciasEnBd(String nombreEmpresa) {
        homePage.cerrarMenuLateral();
        seleccionarOperacion("Transferencia a terceros");
        seleccionarMaxPaginador();

        if (!hasElements(listaNumeroOperaciones)) {
            logInfo("No se visualizan registros para validar.");
            return;
        }

        assertElementsListDisplayed(listaNumeroOperaciones);

        List<String> listaOperaciones = getTexts(listaNumeroOperaciones);
        List<String> listaOperacionesBD = obtenerNumOperacionBd(nombreEmpresa.toUpperCase());

        assertListContainedInAnother(listaOperaciones, listaOperacionesBD);
    }


    public List<String> obtenerNumOperacionBd(String nombreEmpresa) {
        String query = readSql("select_historico_tef.sql").formatted(nombreEmpresa);
        List<Map<String, Object>> resultados = DatabaseManager.createClient().executeQuery(query).getRows();
        printQueryResults(query, resultados);

        return resultados.stream()
                .map(fila -> fila.get("NUM_OPER_PROG"))
                .filter(Objects::nonNull)
                .map(valor -> normalizeRut(String.valueOf(valor)))
                .filter(valor -> !valor.isEmpty() && !"NULL".equalsIgnoreCase(valor))
                .distinct()
                .collect(Collectors.toList());
    }

    public void validoClasificacionAbonos() {
        seleccionarMaxPaginador();
        assertContainsAnyState(listaTipos,
                "abono", "recib");
    }

    public void validoClasificacionCargos() {
        seleccionarMaxPaginador();
        assertContainsAnyState(listaTipos,
                "cargo", "pago", "transfer");
    }


}
