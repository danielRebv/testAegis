package pages.home;

import core.BasePage;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.time.Duration;
import java.util.List;

public class HomePage extends BasePage {

    @FindBy(xpath = "//p[@class='balance-text']")
    private WebElement balanceText;

    @FindBy(xpath = "//p[normalize-space()='Inicio']")
    private WebElement inicioButton;

    @FindBy(xpath = "//p[@class='balance-text']/following-sibling::svg-icon")
    private WebElement eyeButton;

    @FindBy(xpath = "(//span[contains(text(),'Ir a revisar')])")
    private List<WebElement> opPendientes;

    @FindBy(xpath = "//div[@class='app-title']")
    private WebElement panelTefBajoValor;

    @FindBy(xpath = "//h2[normalize-space()='Panel de transferencias de alto valor']")
    private WebElement panelTefAltoValor;

    @FindBy(xpath = "//h2[normalize-space()='Transferencias en moneda extranjera']")
    private WebElement panelTefMonedaExtranjera;

    @FindBy(xpath = "//svg-icon//parent::div[@class='tooltip-container']")
    private WebElement iconoCircularInformativoSaldoDisponible;

    @FindBy(xpath = "//span[@class='tooltip-text']")
    private WebElement txticonoCircularInformativoSaldo;

    @FindBy(xpath = "//z-button[@tooltipposition='BOTTOM']//button[@role='button']")
    private WebElement selectorEmpresas;

    @FindBy(xpath = "//li[contains(@class,'droplist-li')]")
    private List<WebElement> listadoEmpresas;

    @FindBy(xpath = "//button[@class='circle-open']")
    private WebElement btnSelectorCuentas;

    @FindBy(xpath = "//span[normalize-space()='Revisar saldos']")
    private WebElement btnSelectorRevisarSaldo;

    @FindBy(xpath = "//span[normalize-space()='Cartola provisoria']")
    private WebElement btnSelectorCartola;

    @FindBy(xpath = "//div[normalize-space()='Consulta de saldos']")
    private WebElement titleConsultaSaldos;

    @FindBy(xpath = "//h5[normalize-space()='Cartola provisoria']")
    private WebElement titleCartola;

    @FindBy(xpath = "//div[@class='accounts']")
    private WebElement accountDiv;

    @FindBy(xpath = "//ds-loader/parent::div")
    private WebElement spinnerCarga;

    @FindBy(xpath = "//div[@class='menu-icon ng-star-inserted']//svg-icon//div")
    private WebElement menuHamburguesaVistaMobile;

    @FindBy(xpath = "//img[@class=\"flip\"]")
    private WebElement menuAbierto;

    @FindBy(xpath = "//p[@class='balance-text']/following-sibling::svg-icon")
    private WebElement iconoOjo;

    @FindBy(xpath = "//svg-icon/following-sibling::span[text()=\"Es el monto de dinero que hay en tu cuenta.\"]")
    private WebElement textoInformativoSaldoDisponible;

    @FindBy(xpath = "//span[text()='Cartola provisoria']/parent::button")
    private WebElement btnCartolaProvisoria;

    @FindBy(xpath = "//span[text()='Revisar saldos']/parent::button")
    private WebElement btnRevisarSaldos;

    @FindBy(xpath = "//p[text()='Sobregiro disponible:']/following-sibling::p")
    private WebElement textMontoSobreGiroDisponible;

    @FindBy(xpath = "//p[contains(text(),'Saldo Disponible')]")
    private WebElement txtSaldosHme;
    @FindBy(xpath = "//ds-droplist[@id='config']//svg-icon")
    private WebElement btnAdministrarPerfiles;

    @FindBy(xpath = "//p[text()='Usuarios y permisos']")
    private WebElement opcUsuariosYPermisos;


    public void validoSaldo() {
        assertTrue(!isMasked(balanceText));
    }

    public void clickBtnMostrar() {
        revealValue(balanceText, eyeButton);
    }

    public void validoFuncionamientoOfuscadoSaldos() {
        maskValue(balanceText, eyeButton);
    }

    public void validoAccesoACadaOperacionHome() {
        validatePendingOperations(opPendientes, inicioButton, panelTefBajoValor, panelTefAltoValor, panelTefMonedaExtranjera);

    }

    public void validoMensajeDeTooltipHomeCardSaldos() {
        hoverToElement(iconoCircularInformativoSaldoDisponible);
        assertElementsDisplayed(txticonoCircularInformativoSaldo);
    }

    public void validoSaldosDeTodasLasEmpresas() {
        espera(Duration.ofSeconds(5));
        loopThroughCompanies(selectorEmpresas);
    }

    public void validoCambioEntreCuentasCardHome() {
        espera(Duration.ofSeconds(5));
        loopThroughAccounts(btnSelectorCuentas);
        espera(Duration.ofSeconds(5));

    }

    public void validoFuncionamientoDeLinksRevisarSaldoHome() {
        click(btnSelectorRevisarSaldo);
        assertElementsDisplayed(titleConsultaSaldos);
        click(inicioButton);
        click(btnSelectorCartola);
        assertElementsDisplayed(titleCartola);
    }

    public void validarDivAccountVisible() {
        assertElementsDisplayed(accountDiv);
    }

    public void seleccionarEmpresa(String empresa) {
        empresa = formatCompanyText(empresa);
        waitElementDisappear(spinnerCarga, 30);
        clickJs(selectorEmpresas);
        clickTagNormalizeSpace("p", empresa);
    }

    public void clickMenu(String menu) {
        espera(Duration.ofSeconds(10));
        clickTagNormalizeSpace("p", menu);
    }

    public void clickOpcionMenu(String opcion, String menu) {
        espera(Duration.ofSeconds(10));
        clickTagNormalizeSpace("p", menu);
        espera(Duration.ofSeconds(5));
        clickTagNormalizeSpace("p", opcion);
    }

    public void seleccionoOpcionMenu(String opcion, String submenu, String menu) {
        espera(Duration.ofSeconds(15));
        clickTagNormalizeSpace("p", menu);
        espera(Duration.ofSeconds(5));
        clickSubMenuOption(submenu, opcion);
    }

    public void validarDespligueConsultaSaldo() {
        espera(Duration.ofSeconds(10));
        assertElementsDisplayed(titleConsultaSaldos);
    }

    public void abrirNuevaPestanaPortal(String url) {
        openUrlInNewTab(url);
    }

    public void presionarMenuHamburguesaVistaMobile() {
        waitElementIsVisible(menuHamburguesaVistaMobile);
        click(menuHamburguesaVistaMobile);
    }

    public void redirigirAUrl(String url) {
        navigateTo(url);
    }

    public void cerrarMenuLateral() {
        if (isVisible(menuAbierto, 3)) {
            clickJs(menuAbierto);
            espera(Duration.ofSeconds(2));
        }
    }

    public void validoCardDeSaldo() throws Exception {
        click(iconoOjo);
        assertElementsDisplayed(iconoCircularInformativoSaldoDisponible,
                textoInformativoSaldoDisponible,
                btnCartolaProvisoria,
                btnRevisarSaldos,
                textMontoSobreGiroDisponible);
    }

    public void comprobarCargaHome(){
        assertElementDisplayed(txtSaldosHme,20);
    }

    public void ingresoAdministrarPerfiles() throws Exception {
        clickJs(btnAdministrarPerfiles);
        clickJs(opcUsuariosYPermisos);
    }
}
