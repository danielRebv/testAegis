package pages.transferencias.monedaExtranjera;

import core.BasePage;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.time.Duration;
import java.util.List;

public class AdministrarBeneficiariosPage extends BasePage {

    @FindBy(xpath = "//div[@class='scroll-wrapper']")
    private WebElement lblAdministraTransferenciasRecibidas;

    @FindBy(xpath = "//h2[@class='lib-title']")
    private WebElement txtAdministracionBeneficiario;

    @FindBy(xpath = "//input[@ id ='input-text']")
    private WebElement searchNumCuenta;

    @FindBy(xpath = "//a[contains(@class,'btn-naked') and contains(@class,'options')]")
    private WebElement clicTresPuntosBeneficiarios;

    @FindBy(xpath = "//div[@class='cell bank-name ng-tns-c253-20']")
    private WebElement valPageSearchUnique;

    @FindBy(xpath = "//a[@class='delete-beneficiary']")
    private WebElement btnEliminarBeneficiario;

    @FindBy(xpath = "//h1[contains(normalize-space(),'Vas a eliminar a un beneficiario')]")
    private WebElement txtEliminarBeneficiario;

    @FindBy(xpath = "//button[contains(normalize-space(),'Continuar')]")
    private WebElement btnContinuar;

    @FindBy(xpath = "//mat-icon[contains(@class,'arrow')]")
    private WebElement clicDropDown;

    @FindBy(xpath = "//button[@class='btn btn-sm btn-naked']")
    private WebElement btnLinkEliminar;

    @FindBy(xpath = "//div[normalize-space(.)='Nombre']//*[name()='svg']")
    private WebElement btnOrdenNombreCuenta;

    @FindBy(xpath = "//div[normalize-space(.)='Número de cuenta']//*[name()='svg']")
    private WebElement btnOrdenNumeroCuenta;

    @FindBy(xpath = "//div[@class='filter-icon bice-ml-dropdown--trigger ng-star-inserted']")
    private WebElement dropMoneda;

    @FindBy(xpath = "//bice-table//div[@class='data-row flex-grow-1 ng-star-inserted']")
    private List<WebElement> lstNombreBeneficiarios;

    @FindBy(xpath = "//div[contains(@class,'acount-number')]")
    private List<WebElement> lstNumCuentas;

    @FindBy(xpath = "//bice-table//div[@class='data-row flex-grow-1 ng-star-inserted']")
    private WebElement lstNombreBeneficiariosUnique;

    @FindBy(xpath = "//*[normalize-space(.)='Dólar']//input")
    private WebElement chkDolar;

    @FindBy(xpath = "//*[normalize-space(.)='Euro']//input")
    private WebElement chkEuro;

    @FindBy(xpath = "//button[@class='btn btn-sm btn-naked']")
    private WebElement limpiarFiltros;

    @FindBy(xpath = "//button[@class='btn btn-sm btn-primary']")
    private WebElement btnAplicarFiltros;

    @FindBy(xpath = "//div[contains(@class,'cell currency')]")
    private List<WebElement> listaMonedas;

    public void txtAdministracionBeneficiario() {
        assertElementDisplayed(txtAdministracionBeneficiario);
    }

    public void clicSearchNumCuenta(String txt) {
        click(searchNumCuenta);
        write(searchNumCuenta, txt);
        pressEnter(searchNumCuenta);
    }

    public void eliminamosBeneficiarioTresPuntos() {
        click(clicTresPuntosBeneficiarios);
        click(btnEliminarBeneficiario);
    }

    public void validarMensajeYContinuarEliminacion() {
        assertElementDisplayed(txtEliminarBeneficiario);
        click(btnContinuar);
        espera(Duration.ofSeconds(2));
    }

    public void validoBusquedaBeneficario() {
        assertElementDisplayed(txtEliminarBeneficiario);
    }

    public void eliminoBeneficiarioLink() {
        click(clicDropDown);
        click(btnLinkEliminar);
    }

    public void ordenarBeneficiariosPorNombre() {
        click(btnOrdenNombreCuenta);
        espera(Duration.ofSeconds(1));
    }

    public void validarOrdenListaPorNombre() {
        assertTextListSorted(true,lstNombreBeneficiarios);
    }

    public void validarOrdenListaPorNumeroCuenta() {
        assertNumericListSorted(true, lstNumCuentas);
    }

    public void presionarBtnOrdenNumeroCuenta() {
        click(btnOrdenNumeroCuenta);
        espera(Duration.ofSeconds(1));
    }

    public void ordenarBeneficiariosPorMoneda(String moneda) {
        click(dropMoneda);
        switch (moneda.toLowerCase()) {
            case "euro":
            case "eur":
                click(chkEuro);
                break;
            case "dolar":
            case "dólar":
                click(chkDolar);
                break;
            default:
                failTest("Moneda no soportada en método: " + moneda);
        }
        click(btnAplicarFiltros);
    }

    public void validarFiltroPorMoneda(String moneda) {
        assertAllElementsTextEquals(listaMonedas, moneda);
    }

    public void visualizarResultadoBusquedaBeneficiario(String nombreEsperado, String numeroCuentaEsperado,
                                                        String monedaEsperada, String bancoEsperado) {
        assertElementDisplayed(lstNombreBeneficiariosUnique);
        assertElementTextContains(lstNombreBeneficiariosUnique, nombreEsperado);
        assertElementTextContains(lstNombreBeneficiariosUnique, numeroCuentaEsperado);
        assertElementTextContains(lstNombreBeneficiariosUnique, monedaEsperada);
        assertElementTextContains(lstNombreBeneficiariosUnique, bancoEsperado);
    }
}
