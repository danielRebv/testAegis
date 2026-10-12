package pages.home;

import core.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

public class NavegacionMenuPage extends BasePage {

    @FindBy(xpath = "//div[contains(@class,'sections-menu')]//p[contains(@class,'subheading')]")
    private List<WebElement> sections;

    @FindBy(xpath = "//p[contains(@class,'category')]")
    private List<WebElement> categories;

    @FindBy(xpath = "//p[contains(@class,'name-service')]")
    private List<WebElement> services;

    @FindBy(xpath = "//div[@tooltip='Mi perfil']//div[contains(@class,'user-name')]")
    private WebElement selectorEmpresa;

    @FindBy(xpath = "//ds-droplist[@id='config']")
    private WebElement btnAdminPerfiles;

    @FindBy(xpath = "//p[text()='Aún no tienes contratado este producto']")
    private WebElement titleHireProduct;

    @FindBy(xpath = "//p[text()='Usuarios y permisos']")
    private WebElement btnUsuariosPermisos;

    @FindBy(xpath = "//p[contains(string(),'usted no presenta productos habilitados')]")
    private WebElement msjSinProductos;

    @FindBy(xpath = "//p[contains(text(),'Saldo Disponible')]")
    private WebElement divSaldosHme;

    public void visualizarAdmPerfiles() {
        click(btnAdminPerfiles);
        assertElementDisplayed(btnUsuariosPermisos,15);
    }

    public void noVisualizarAdmPerfiles() {
        assertElementsNotDisplayed(btnAdminPerfiles);
    }

    public void validarBotonDeOpcionActivo(String opciones, String categoria) {
        for (String opcion : opciones.split("\\s*,\\s*")) {
            clickTagFollowingTagByText("p",opcion,"p",categoria);
            espera(Duration.ofSeconds(3));
            assertElementAncestorContainsClass("div", "p", opcion, "active-item-menu");
        }
    }

    public void validarOpcionesPorCategorias(String seccion, String categorias) {
        clickTagContainsOwnText("p", seccion);

        for (String categoria : categorias.split("\\s*,\\s*")) {
            assertElementDisplayedByTextContainsTag("p", categoria);
        }
    }

    public void validarOpcionMenuLateral(String opcion) {
        Arrays.stream(opcion.split(","))
                .map(String::trim)
                .forEach(op ->
                        assertElementDisplayedByTextContainsTag("p", op)
                );
    }

    public void comprobarCargaHomeSinProductos() {
        assertElementDisplayed(msjSinProductos,20);
        assertElementsNotDisplayed(divSaldosHme);
    }

}
