package pages.biceInversiones.informacionDocumentos;

import core.BasePage;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.time.Duration;
import java.time.LocalDate;
import java.util.List;


public class RegistroParticipeFondoPage extends BasePage {

    @FindBy(xpath = "//div[contains(text(),' Elige un fondo ')]/..")
    private WebElement eligeFondo;

    @FindBy(xpath = "//li[contains(@class,'li-auto-height')]")
    private List<WebElement> listaFondos;

    @FindBy(xpath = "//ds-dropdown[@label='Elige un mes']")
    private WebElement eligeMes;

    @FindBy(xpath = "//ds-dropdown[@label='Elige un mes']//li")
    private List<WebElement> listaMes;

    @FindBy(css = "[label='Elige un mes'] li:first-child")
    private WebElement primerMesDesplegado;

    @FindBy(css = "[label='Elige un mes'] li:last-child")
    private WebElement ultimoMesDesplegado;

    @FindBy(xpath = "//button[contains(@class,'btn btn-primary')]")
    private WebElement btnBuscar;

    @FindBy(xpath = "//p[normalize-space()='Cantidad de cuotas a la fecha']")
    private WebElement tituloCantidadCuotas;

    @FindBy(xpath = "//p[normalize-space()='Total de cuotas']")
    private WebElement totalCuotas;

    @FindBy(xpath = "//p[normalize-space()='Total de cuotas']/following-sibling::p")
    private WebElement montoTotalCuotas;

    @FindBy(xpath = "//p[normalize-space()='Serie Liquidez'][1]")
    private WebElement serieLiquidez;

    @FindBy(xpath = "//lib-installment-info//p[normalize-space()='Serie Liquidez']/following-sibling::p")
    private WebElement montoSerieLiquidez;

    @FindBy(xpath = "//h6[contains(text(), 'Movimientos de')]")
    private WebElement tituloMovimientosMes;

    @FindBy(xpath = "//ds-table[@class='fund-operations-table']")
    private WebElement tablaMovimientos;

    @FindBy(xpath = "//th[contains(.,'Serie')]")
    private WebElement columnaSerie;

    @FindBy(xpath = "//th[contains(.,'Movimiento')]")
    private WebElement columnaMovimiento;

    @FindBy(xpath = "//th//span[normalize-space()='Cuenta']")
    private WebElement columnaCuenta;

    @FindBy(xpath = "//span[contains(text(),'de cuenta')]")
    private WebElement columnaNumeroCuenta;

    @FindBy(xpath = "//span[contains(text(),'del fondo')]")
    private WebElement columnaCuentaFondo;

    @FindBy(xpath = "//span[contains(text(),'Fecha')]")
    private WebElement columnaFecha;

    @FindBy(xpath = "//span[contains(text(),'de cuotas')]")
    private WebElement columnaCantidadCuotas;

    @FindBy(xpath = "//span[contains(text(),'total')]")
    private WebElement columnaMontoTotal;

    @FindBy(xpath = "//td[contains(text(),'Serie')]")
    private WebElement tipoSerie;

    @FindBy(xpath = "//td[contains(text(),'Serie')]/following-sibling::td[1]")
    private WebElement tipoMovimiento;

    @FindBy(xpath = "//td[contains(text(),'Serie')]/following-sibling::td[2]")
    private WebElement tipoCuenta;

    @FindBy(xpath = "//td[contains(text(),'Serie')]/following-sibling::td[3]")
    private WebElement numeroCuenta;

    @FindBy(xpath = "//td[contains(text(),'Serie')]/following-sibling::td[4]")
    private WebElement cuentaFondo;

    @FindBy(xpath = "//td[contains(text(),'Serie')]/following-sibling::td[5]")
    private WebElement fecha;

    @FindBy(xpath = "//td[contains(text(),'Serie')]/following-sibling::td[6]")
    private WebElement cantidadCuotas;

    @FindBy(xpath = "//td[contains(text(),'$')]")
    private WebElement montoTotal;

    @FindBy(css = "svg-icon[fill^='dark-grey']")
    private WebElement btnToggle;

    @FindBy(xpath = "//h6[contains(text(),'Detalle del folio')]")
    private WebElement tituloDetalleFolio;

    @FindBy(css = "div[class*='detail-content']")
    private WebElement cardDetalleFolio;

    @FindBy(xpath = "//span[contains(text(),'Medio de pago')]")
    private WebElement medioDePago;

    @FindBy(xpath = "//p[contains(text(),'Gravámenes')]")
    private WebElement gravemesProhibiciones;

    @FindBy(xpath = "//span[contains(text(),'Tipo de bloqueo')]")
    private WebElement tipoBloqueo;

    @FindBy(xpath = "//p[contains(text(),'Transferencia de cuotas')]")
    private WebElement transferenciaCuotas;

    @FindBy(xpath = "//span[contains(text(),'Nombre')]")
    private WebElement nombre;

    @FindBy(xpath = "//span[contains(text(),'RUT')]")
    private WebElement rut;

    @FindBy(xpath = "//span[contains(text(),'Forma de transferencia')]")
    private WebElement formaTransferencia;

    @FindBy(xpath = "//P[contains(text(),'Esta operación se hizo')]")
    private WebElement horarioOperacion;

    @FindBy(xpath = "//p[contains(@class,'title') and contains(text(),'no tienes habilitada')]")
    private WebElement tituloNoTienesHabilitadaInversion;

    @FindBy(xpath = "//p[contains(@class,'subtitle') and contains(text(),'Contacta al administrador')]")
    private WebElement subtituloNoTienesHabilitadaInversion;

    @FindBy(xpath = "//h5[contains(text(),'Registro de')]")
    private WebElement tituloRegistroParticipesFondos;

    @FindBy(xpath = "//p[contains(text(),'Revisa tu actividad')]")
    private WebElement subtituloRegistroParticipesFondos;

    @FindBy(xpath = "//h5[contains(text(),'No hiciste movimientos')]")
    private WebElement tituloNoHicisteMovimientos;

    @FindBy(xpath = "//p[contains(text(),'invirtiendo en fondos')]")
    private WebElement subtituloNoHicisteMovimientos;

    @FindBy(xpath = "//button[contains(@class,'btn btn-primary')]//span[contains(text(),'Ir a Inicio')]")
    private WebElement btnIrAInicio;

    @FindBy(xpath = "//div[contains(text(),'Anterior')]")
    private WebElement btnAnterior;

    @FindBy(xpath = "//div[contains(text(),'Siguiente')]")
    private WebElement btnSiguiente;

    @FindBy(css = "svg-icon[fill^='dark-grey']")
    private List<WebElement> listaFlechaDetallesFondo;

    @FindBy(xpath = "//h6[contains(text(),'Detalle del folio')]")
    private List<WebElement> listaDetalleFolio;

    @FindBy(xpath = "//h6[contains(text(),'Movimientos')]")
    private WebElement txtMovimientosDelMes;

    @FindBy(xpath = "//ds-table[contains(@class,'fund-operations-table')]//th//svg-icon[@iconname='unfold-more']")
    private List<WebElement> listaFlechasDescendentes;

    @FindBy(xpath = "//ds-table[contains(@class,'fund-operations-table')]//tbody//tr/td[6]")
    private List<WebElement> listaFechasMovimientos;

    @FindBy(css = "svg-icon.header-icon svg")
    private WebElement flechaAscendente;

    @FindBy(xpath = "//ds-table/table/tbody/tr")
    private List<WebElement> listaFilasTablaMovimientos;

    @FindBy(xpath = "//div/div/div/p[contains(text(),'Serie Clásica')]")
    private WebElement serieClasica;

    @FindBy(xpath = "//lib-installment-info//p[normalize-space()='Serie Clásica']/following-sibling::p")
    private WebElement montoSerieClasica;

    @FindBy(xpath = "//div/div/div/p[contains(text(),'Serie Inversionista')]")
    private WebElement serieInversionista;

    @FindBy(xpath = "//lib-installment-info//p[normalize-space()='Serie Inversionista']/following-sibling::p")
    private WebElement montoSerieInversionista;

    @FindBy(xpath = "//p[contains(text(),'Hora')]")
    private List<WebElement> horasVistaMobile;

    @FindBy(xpath = "//p[contains(text(),'Hora')]//label")
    private List<WebElement> valoresHorasVistaMobile;

    @FindBy(xpath = "//span[contains(text(),'Más información')]")
    private List<WebElement> listaBonotesMasInformacionVistaMobile;


    public void abrirDropdownFondos() throws Exception {
        clickJs(eligeFondo);
    }

    public void elegirFondo(String fondo) throws Exception {
        clickElementInListByText(listaFondos, fondo);
    }

    public void clickEnFondo(String fondo) throws Exception {
        abrirDropdownFondos();
        elegirFondo(fondo);
    }

    public void clickBtnEligeMes() throws Exception {
        click(eligeMes);
    }

    public void presionoPrimerMes() throws Exception {
        clickJs(primerMesDesplegado);
    }

    public void presionoUltimoMes() throws Exception {
        clickJs(ultimoMesDesplegado);
    }

    public void clickBtnBuscar(){
        clickJs(btnBuscar);
    }

    public void clickBtnToggle() throws Exception {
        clickJs(btnToggle);
    }

    public void validarCantidadCuotasDesplegado(){
        assertElementDisplayed(tituloCantidadCuotas);
        assertElementDisplayed(totalCuotas);
        assertElementDisplayed(montoTotalCuotas);
    }

    public void validarColumnasTabla(){
        assertElementDisplayed(tablaMovimientos);
        assertElementDisplayed(columnaSerie);
        assertElementDisplayed(columnaMovimiento);
        assertElementDisplayed(columnaCuenta);
        assertElementDisplayed(columnaNumeroCuenta);
        assertElementDisplayed(columnaCuentaFondo);
        assertElementDisplayed(columnaFecha);
        assertElementDisplayed(columnaCantidadCuotas);
        assertElementDisplayed(columnaMontoTotal);
    }

    public void validarExisteResultadoTabla() throws Exception {
        assertElementDisplayed(tipoSerie);
        assertElementDisplayed(tipoMovimiento);
        assertElementDisplayed(tipoCuenta);
        assertElementDisplayed(numeroCuenta);
        assertElementDisplayed(cuentaFondo);
        assertElementDisplayed(fecha);
        assertElementDisplayed(cantidadCuotas);
        assertElementDisplayed(montoTotal);
    }

    public void validarExisteDetalleFolio() throws Exception {
        assertElementDisplayed(cardDetalleFolio);
        assertElementDisplayed(tituloDetalleFolio);
        assertElementDisplayed(medioDePago);
        assertElementDisplayed(gravemesProhibiciones);
        assertElementDisplayed(tipoBloqueo);
        assertElementDisplayed(transferenciaCuotas);
        assertElementDisplayed(nombre);
        assertElementDisplayed(rut);
        assertElementDisplayed(formaTransferencia);
        assertElementDisplayed(horarioOperacion);
    }

    public void validarTextoTagH5(String texto){
        assertElementDisplayedByTextContainsTag("h5",texto);
    }

    public void validarTextoTagP(String texto){
        assertElementDisplayedByTextContainsTag("p",texto);
    }

    public void validarElementosFormularioBusqueda() {
        assertElementDisplayed(eligeFondo);
        assertElementDisplayed(eligeMes);
        assertElementDisplayed(btnBuscar);
    }

    public void validarBotonIrAInicio(){
        assertElementDisplayed(btnIrAInicio);
    }

    public void elegirMesConParametro(String mes) throws Exception {
        clickElementInListByText(listaFondos, mes);
    }

    public void validarBotonesNavegacion() {
        assertElementDisplayed(btnAnterior);
        assertElementDisplayed(btnSiguiente);
    }

    public void clickBotonNavegacion(String boton) throws Exception {
        clickJSTagContains("div",boton);
    }

    public void clickPrimerChevronDetalleFolio(){
        click(listaFlechaDetallesFondo.getFirst());
        scrollCenterElement(listaDetalleFolio.getFirst());
    }

    public void clickSegundoChevronDetalleFolio(){
        click(listaFlechaDetallesFondo.get(1));
        scrollCenterElement(listaDetalleFolio.get(1));
    }

    public void validarYPresionarBtnFlechaAscendente() throws Exception {
        clickJs(listaFlechasDescendentes.getFirst());
        espera(Duration.ofSeconds(3));
    }

    public void validarYPresionarBtnFlechaDescendente() throws Exception {
        validarYPresionarBtnFlechaAscendente();
        validarYPresionarBtnFlechaAscendente();
        click(flechaAscendente);
        espera(Duration.ofSeconds(3));
    }

    public void validarFechasOrdenadasDeMasAntiguaAMasReciente() {
        validateDateOrderInElementList(true,listaFechasMovimientos, "Las fechas no están ordenadas de más antigua a más reciente.");
    }

    public void validarFechasOrdenadasDeMasRecienteAMasAntigua() {
        validateDateOrderInElementList(false, listaFechasMovimientos, "Las fechas no están ordenadas de más reciente a más antigua.");
    }

    public void validarCantidadFlechasDetalleFolioCoincideConFilasMovimientos() {
        assertTrue(!listaFlechaDetallesFondo.isEmpty(),
                "No se visualizan flechas para desplegar el Detalle del folio");
        assertTrue(!listaFilasTablaMovimientos.isEmpty(),
                "No se visualizan filas en la tabla de movimientos");
        scrollCenterElement(btnSiguiente);
        assertCuantityEquals(listaFlechaDetallesFondo.size(), listaFilasTablaMovimientos.size(),
                "La cantidad de flechas de Detalle del folio no coincide con la cantidad de filas en la tabla de movimientos");
    }

    public void validarSeriesOpcionalesSinFallo() {
        assertElementsDisplayedOptional("Serie Clasica", serieClasica);
        assertElementsDisplayedOptional("Monto Serie Clasica", montoSerieClasica);
        assertElementsDisplayedOptional("Serie Inversionista", serieInversionista);
        assertElementsDisplayedOptional("Monto Serie Inversionista", montoSerieInversionista);
        assertElementsDisplayedOptional("Serie Liquidez", serieLiquidez);
        assertElementsDisplayedOptional("Monto Serie Liquidez", montoSerieLiquidez);
    }

    public void validarHorasVistaMobileYValores() {
        assertTrue(!horasVistaMobile.isEmpty(),
                "No se visualizaron etiquetas de hora en vista mobile");
        assertTrue(!valoresHorasVistaMobile.isEmpty(),
                "No se visualizaron valores de hora en vista mobile");
        assertCuantityEquals(horasVistaMobile.size(), valoresHorasVistaMobile.size(),
                "La cantidad de etiquetas de hora no coincide con la cantidad de valores de hora en vista mobile");

        assertElementsListDisplayed(horasVistaMobile);
        assertElementsListDisplayed(valoresHorasVistaMobile);
    }

    public void presionarMasInformacionYValidarQueNoEsteLaHora() throws Exception {
        scrollCenterElement(listaBonotesMasInformacionVistaMobile.get(0));
        click(listaBonotesMasInformacionVistaMobile.get(0));
        espera(Duration.ofSeconds(3));
    }


}