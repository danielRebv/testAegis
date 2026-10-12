package pages.biceInversiones.informacionDocumentos;

import core.BasePage;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;


public class CertificadosTributariosPage extends BasePage {

    @FindBy(xpath = "//div[contains(@class,\"ds-selector\")]")
    private WebElement selectAnioTributario;

    @FindBy(xpath = "//div[normalize-space(.)='Pedir certificado']/ancestor::button")
    private WebElement btnPedirCertificado;

    @FindBy(xpath = "//div[normalize-space(.)='Pedir certificado']/ancestor::button[@disabled='true']")
    private WebElement btnPedirCertificadoDeshabilitado;

    @FindBy(xpath = "//ds-spinner")
    private WebElement loader;

    @FindBy(xpath = "//ds-callout//p")
    private WebElement txtMsjCertificadoTributario;

    @FindBy(xpath = "//div[text()='Ir a Resumen mensual']/ancestor::button")
    private WebElement btnIrResumenMensual;

    @FindBy(xpath = "//span[@class=\"label\" and contains(text(),'20')]")
    private List<WebElement> listaAniosTributarios;

    @FindBy(xpath = "//ds-response-message//h5")
    private WebElement ttlMensaje;

    @FindBy(xpath = "//ds-response-message//div[contains(@class,'subheading')]")
    private WebElement subTtlMensaje;

    @FindBy(xpath = "//p[text()='Certificados tributarios']")
    private WebElement menuCertificadosTributarios;

    public void validarOrdenAniosTributarios() {
        click(selectAnioTributario);
        assertTrue(isNumericListSortedDescending(listaAniosTributarios));
        click(selectAnioTributario);
    }

    public void presionarAnioTributario(String anio) {
        click(selectAnioTributario);
        clickTagNormalizeSpaceAncestor("span", anio, "li");
    }

    public void presionarBtnPedirCertificadoTributario() {
        click(btnPedirCertificado);
        waitUntilElementIsInvisible(loader);
    }

    public void validarTituloMensajeCertificadoTributario(String titulo) {
        assertElementTextEquals(ttlMensaje, titulo);
    }

    public void validarSubTituloMensajeCertificadoTributario(String texto) {
        assertElementTextEquals(subTtlMensaje, texto.replace("\n", " "));
    }

    public void presionarBtnIrResumenMensual() {
        click(btnIrResumenMensual);
    }

    public void visualizarMsjCertificadoTributario(String texto) {
        assertElementTextEquals(txtMsjCertificadoTributario, texto);
    }

    public void visualizarBtnPedirCertificadoDeshabilitado() {
        assertElementDisplayed(btnPedirCertificadoDeshabilitado);
    }

    public void solicitarNuevamenteCertificado(String anio) {
        click(menuCertificadosTributarios);
        presionarAnioTributario(anio);
        presionarBtnPedirCertificadoTributario();
    }

}