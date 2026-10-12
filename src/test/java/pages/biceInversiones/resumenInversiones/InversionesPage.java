package pages.biceInversiones.resumenInversiones;

import core.BasePage;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.time.Duration;
import java.util.List;

public class InversionesPage extends BasePage {


    @FindBy(xpath = "//lib-profile-header")
    private WebElement txtTituloInv;

    @FindBy(xpath = "//p[contains(@class,'titulo-informacion-tipo-cuenta')]")
    private WebElement txtSubTituloInv;

    @FindBy(xpath = "//app-header-inversiones//div[contains(.,'Activos')]")
    private WebElement lblContainerResumen;

    @FindBy(xpath = "//lib-informacion-tipo-cuenta//div[contains(@class,'detalle-cuenta')]")
    private List<WebElement> containerCuentasInversion;

    @FindBy(xpath = "//span[text()='Evolución de activos']")
    private WebElement tabEvolucionActivos;

    @FindBy(xpath = "//span[text()='Distribución por moneda'] || //span[@title='Distribución por moneda']")
    private WebElement tabDistribucionMoneda;

    @FindBy(xpath = "//section//app-grafico-distribucion-moneda")
    private WebElement seccionDistribucionMoneda;

    @FindBy(xpath = "//app-grafico-activos//ds-line-chart")
    private WebElement graficoEvolucionActivos;

    @FindBy(xpath = "//a[normalize-space()='Revisar indicadores']")
    private WebElement btnLinkMercadosEnLinea;

    @FindBy(xpath = "//a[normalize-space()='Acceder a más información']")
    private WebElement btnLinkInformateInvertir;

    @FindBy(xpath = "//lib-contact-center[contains(.,'Servicio al cliente BICE Inversiones')]")
    private WebElement seccionServicioCliente;

    @FindBy(xpath = "//footer-enterprise")
    private WebElement seccionFooter;

    @FindBy(xpath = "(//div[normalize-space()='Aclaraciones sobre la información'])[last()]")
    private WebElement btnAclaracionesInformacion;

    @FindBy(xpath = "//strong[contains(text(),'Fondos BICE')]")
    private WebElement subttloFondosBice;

    @FindBy(xpath = "//strong[contains(text(),'Depósitos a Plazo')]")
    private WebElement subttloDepositoPlazo;

    @FindBy(xpath = "//strong[contains(text(),'Acciones - ETF - CFI')]")
    private WebElement subttloAcciones;

    @FindBy(xpath = "//strong[contains(text(),'Cuenta BIA')]")
    private WebElement subttloCuentasBia;

    @FindBy(xpath = "//div[@class='text-box ng-tns-c232-1']")
    private WebElement lblMensajeSinContratos;

    @FindBy(xpath = "//div[@class='error-subtitle']")
    private WebElement txtMensajeSinInversiones;

    @FindBy(xpath = "//button[@class='z-button-container z-size-sm z-type-primary']")
    private WebElement btnIrAFFMMClienteSinInversiones;

    @FindBy(xpath = "//div[@class='tab-name active scoped ng-star-inserted']")
    private WebElement graficoEvolucionPatrimonio;

    @FindBy(xpath = "//div[@class='subheading ng-star-inserted']")
    private WebElement lblMensajeGeneralClienteSinNada;

    @FindBy(xpath = "//div[contains(@class,'title') and contains(text(),'Resumen')]")
    private WebElement lblResumen;

    @FindBy(xpath = "//p[normalize-space()='Cuentas en las que inviertes']")
    private WebElement lblCuentasEnLasQueInviertes;

    @FindBy(xpath = "//h5[contains(text(),'Aún no tienes habilitada la sección para revisar el resumen')]")
    private WebElement lblTituloNohabilitado;

    @FindBy(xpath = "//div[contains(text(),'Si quieres revisar esta sección, contacta a quien administra la cuenta')]")
    private WebElement lbltextoNohabilitado;

    @FindBy(css = "p.profile-prefix")
    private WebElement textoPerfilInversionista;

    @FindBy(xpath = "//lib-profile-header//ds-chip2/div")
    private WebElement lblPerfilInversionista;

    @FindBy(xpath = "//h6[@class=\"active_title\"]/..//svg-icon")
    private WebElement iconTooltipActivos;

    @FindBy(xpath = "//div[contains(@class,'amount-title')]//svg-icon")
    private WebElement iconTooltipRentabilidad;

    @FindBy(xpath = "//lib-total-active-passive-balance-month")
    private WebElement contenedorActivosTotales;

    @FindBy(css = ".container-detail-month")
    private WebElement seccionDetalleMes;


    @FindBy(xpath = "//h5[@class=\"error-title\"]")
    private WebElement concContratoSinInversion;

    @FindBy(xpath = "//h2[contains(text(),'Evolución')]")
    private WebElement cardEvolucion;

    @FindBy(xpath = "//div[@class=\"ds-chart-line__svg-wrapper\"]")
    private WebElement cardDistribucion;

    @FindBy(css = "p.mb-0")
    private WebElement msgSinDatos;

    @FindBy(xpath = "//app-grafico-activos//p[contains(text(),'datos')]")
    private List<WebElement> listaMensajesDatos;

    @FindBy(css = ".currency-conversions .chart-detail-row")
    private List<WebElement> listaMonedas;

    @FindBy(css = ".activos-value")
    private WebElement valorActivosEvolucion;

    @FindBy(xpath = "//div[contains(@class,'tab-name active') and @aria-label=\" Distribución por moneda\"]")
    private WebElement tabActivoDistribucionMoneda;

    @FindBy(css = ".investments-title")
    private WebElement breadcrum;

    @FindBy(css = ".online_market h6")
    private WebElement cardenLinea;

    @FindBy(xpath = "//h6[contains(normalize-space(),'Infórmate')]")
    private WebElement cardInformateInvertir;

    @FindBy(xpath = "//h5[contains(text(),'Servicio')]")
    private WebElement bannerServicioCliente;

    @FindBy(xpath = "(//lib-extra-redirect-card)[1]//a")
    private WebElement btnRevisarIndicadores;

    @FindBy(xpath = "(//lib-extra-redirect-card)[2]//a")
    private WebElement btnAccederInformate;

    @FindBy(css = "app-terminos-condiciones svg")
    private WebElement iconoDesplegableAclaraciones;

    @FindBy(css = "//app-root/div[3]/ds-loader/ng-lottie/div")
    private WebElement loaderLocator;

    @FindBy(css = "//span[contains(@class, 'tooltip') or contains(@class, 'ds-tooltip')]")
    private WebElement txtTooltip;


    private static final String MENSAJE_CLIENTE_SIN_INVERSIONES = "Contamos con productos a medida, según el perfil de inversionista y los objetivos de inversión.";

    public void validaPantallaInversionesExpress() throws Exception {
        assertElementDisplayed(txtTituloInv);
        assertElementDisplayed(txtTituloInv);
        assertElementDisplayed(lblContainerResumen);
        assertElementDisplayed(txtSubTituloInv);
        assertTrue(!containerCuentasInversion.isEmpty(), "No se muestran cuentas de inversion");
    }

    public void presionarBtnEnlace(String seccion) throws Exception {
        scrollDownElement(btnLinkMercadosEnLinea);
        clickTagNormalizeSpace("a", seccion);
    }

    public void seleccionarTabGraficos(String tab) throws Exception {
        clickJSTagContains("span", tab);
    }

    public void validarTabGraficos(String tab) {
        assertElementDisplayed(tab.equals("Distribución por moneda") ? seccionDistribucionMoneda : graficoEvolucionActivos);
    }


    public void validarUrl(String url) throws Exception {
        assertTextNormalizeEquals(driver.getCurrentUrl(), url);
    }

    public void validarSeccionCuentasEnLasQueInviertes(){
        scrollCenterElement(containerCuentasInversion.get(0));
        assertListNotEmpty(containerCuentasInversion,"No se muestran cuentas de inversion");
    }

    public void validarSeccionServicioAlClienteBICE(){
        scrollCenterElement(seccionServicioCliente);
        assertElementDisplayed(seccionServicioCliente);
    }

    public void validarSeccionAclaracionesSobreLaInformacion(){
        scrollCenterElement(seccionFooter);
        clickJs(btnAclaracionesInformacion);
        assertElementDisplayed(subttloFondosBice);
        assertElementDisplayed(subttloDepositoPlazo);
        assertElementDisplayed(subttloAcciones);
        assertElementDisplayed(subttloCuentasBia);
    }

    public void validarSeccionFooterBANCOBICE(){
        scrollCenterElement(seccionFooter);
        assertElementDisplayed(seccionFooter);
    }

    public void validarMensajeClienteSinContrato(String mensaje) throws Exception {
        waitElementDisplayed(lblMensajeSinContratos);
        assertElementTextNormalizeEquals(lblMensajeSinContratos, mensaje, "El texto ingresado no es el mismo, testo ingresado: " + mensaje + " : : mensaje mostrado en el banner: " + lblMensajeSinContratos.getText());
    }

    public void validarClienteSinInversiones(String txt) {
        waitElementDisplayed(txtMensajeSinInversiones);
        assertElementTextNormalizeEquals(txtMensajeSinInversiones, txt, "El mensaje no coincide con el agregado por figma");
        click(btnIrAFFMMClienteSinInversiones);
    }

    public void validarGraficoPatrimonio(String txt) {
        waitElementDisplayed(graficoEvolucionPatrimonio);
        assertElementTextNormalizeEquals(graficoEvolucionPatrimonio, txt, "El tab seleccionado que muestra no es el de partimonio");
    }

    public void validarMensajeClienteSinContratosEInversiones(String mensaje) throws Exception {
        waitElementDisplayed(lblMensajeGeneralClienteSinNada);
        assertElementTextNormalizeEquals(lblMensajeGeneralClienteSinNada, mensaje);
    }

    public void validoTitulosResumenInversion(String faculty) {
        waitForLoaderToDisappear(loaderLocator, 30);
        boolean isSi = faculty.equalsIgnoreCase("si");

        assertElementDisplayed(isSi ? lblResumen : lblTituloNohabilitado);
        assertElementDisplayed(isSi ? lblCuentasEnLasQueInviertes : lbltextoNohabilitado);
    }


    public void validarPerfilInversionista() throws Exception {
        waitElementIsVisible(textoPerfilInversionista);
    }

    public void validarCargaPerfilInversionista() throws Exception {
        assertElementDisplayed(lblPerfilInversionista);
    }

    public void validarTooltipActivos() throws Exception {
        espera(Duration.ofSeconds(10));
        scrollCenterElement(iconTooltipActivos);
        clickJs(iconTooltipActivos);
        assertElementDisplayed(txtTooltip);
    }

    public void validarTooltipRentabilidad() throws Exception {
        espera(Duration.ofSeconds(10));
        scrollCenterElement(iconTooltipRentabilidad);
        clickJs(iconTooltipRentabilidad);
    }

    public void validarTablaResumenCompleta() throws Exception {
        waitElementIsVisible(contenedorActivosTotales);
        waitElementIsVisible(seccionDetalleMes);
    }

    public void validarEventoPageView() throws Exception {
        validateEventJS("page_view");
    }

    public void visibilidadCard(String mensajeEsperado) throws Exception {
        assertElementTextNormalizeEquals(concContratoSinInversion, mensajeEsperado);
    }

    public void validarVisibilidadEvolucion() {
        scrollPixel(300);
        waitAnyElementDisplayed(5,cardEvolucion,valorActivosEvolucion);
    }

    public void validarVisibilidadDistribucion() {
        waitElementIsVisible(cardDistribucion);
        assertElementDisplayed(cardDistribucion);
    }

    public void validarMonedaEnTabla(String moneda) throws Exception {
        click(tabDistribucionMoneda);
        waitElementsAreVisible(listaMonedas);
        assertSearchValueOnElementList(listaMonedas, moneda);
    }


    public void validarBreadcrum() {
        assertElementDisplayed(breadcrum);
    }

    public void validoMercadoEnLinea() {
        assertElementDisplayed(cardenLinea);
    }

    public void validoSeccionInformateInvertir() {
        waitElementIsVisible(cardInformateInvertir);
        scrollCenterElement(cardInformateInvertir);
        assertElementDisplayed(cardInformateInvertir);
    }

    public void validoBannerClienteBice() {
        assertElementDisplayed(bannerServicioCliente);
    }

    public void presionoRevisarIndicadores() {
        clickJs(btnRevisarIndicadores);
    }

    public void presionoMercadoEnLinea() {
        clickJs(btnAccederInformate);
    }

    public void validarBotonMasMenos() {
        waitElementIsVisible(iconoDesplegableAclaraciones);
        scrollCenterElement(iconoDesplegableAclaraciones);
        doubleClick(iconoDesplegableAclaraciones);
    }
}
