package pages.biceInversiones.cajaInversiones;

import core.BasePage;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import static org.junit.jupiter.api.Assertions.fail;


public class SaldosPage extends BasePage {

    @FindBy(xpath = "//h5[@class='semibold wrapper__title']")
    private static WebElement titulo;

    @FindBy(xpath = "//a[@class='link d-flex align-items-center']")
    private static WebElement linkQuieresSaberMas;

    @FindBy(xpath = "//h6[text()='¿Quieres saber más de la caja de inversiones?']")
    private static WebElement tituloModalQuieresSaberMas;

    @FindBy(xpath = "//p[text()='¿Qué es la caja de inversiones?']")
    private static WebElement subTituloModalQueEsCajaInv;

    @FindBy(xpath = "//p[text()='¿Qué significa abonar a la caja?']")
    private static WebElement subTituloModalQueSignificaAbonar;

    @FindBy(xpath = "//p[text()='¿Qué significa retirar de la caja?']")
    private static WebElement subTituloModalQueSignificaRetirar;

    @FindBy(xpath = "//button[@class='close-button']")
    private static WebElement btnCerrarModal;

    @FindBy(xpath = "//div[@class='dropdown-section']")
    private static WebElement dropdownCaja;

    @FindBy(xpath = "//div[@class='dropdown-section']//p")
    private static WebElement textoCaja;

    public void validarPantallaSaldos() {
        assertElementsDisplayed(titulo);
    }

    public void validarModalQuieresSaberMas() {
        waitElementIsVisible(linkQuieresSaberMas);
        click(linkQuieresSaberMas);
        assertElementsDisplayed(tituloModalQuieresSaberMas);
        assertElementsDisplayed(subTituloModalQueEsCajaInv);
        assertElementsDisplayed(subTituloModalQueSignificaAbonar);
        assertElementsDisplayed(subTituloModalQueSignificaRetirar);
        click(btnCerrarModal);
    }

    public void validarCuentasCaja(String cuentaCaja) {
        switch (cuentaCaja) {
            case "multiples" -> { assertElementsDisplayed(dropdownCaja); click(dropdownCaja); }
            case "unica"     -> assertElementsDisplayed(textoCaja);
            default          -> fail("No se encuentra opcion, revisar");
        }
    }

}