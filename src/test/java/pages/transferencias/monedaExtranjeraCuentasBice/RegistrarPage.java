package pages.transferencias.monedaExtranjeraCuentasBice;

import core.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.Rectangle;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.time.Duration;
import java.util.List;


public class RegistrarPage extends BasePage {

    @FindBy(xpath = "//h5[text()='Registro de transferencia en moneda extranjera a cuentas BICE']")
    private WebElement h5TituloRegistro;

    @FindBy(xpath = "//p[normalize-space()='Total disponible:']")
    private WebElement lblTotalDisponibleUnicaCta;

    @FindBy(xpath = "//ds-dropdown[@label=\"Cuenta de cargo\"]")
    private WebElement drpdwnCuentadeCargo;

    @FindBy(xpath = "(//div[@class='ellipsis-container directionRow'])")
    private WebElement primeraOpdrpdwnCuentadeCargo;

    @FindBy(xpath = "//input[@name=\"Email ordenante-field\"]")
    private WebElement inputEmailOrdenante;

    @FindBy(xpath = "//div[@class='filter-container ng-star-inserted']")
    private WebElement lblRutNombre;

    @FindBy(xpath = "//div[text()='Busca por nombre, RUT o N° de cuenta']//following-sibling::input")
    private WebElement inputBuscaNombreRUT;

    @FindBy(xpath = "(//li[@class='li-filter ng-star-inserted'])")
    private WebElement liPrimeraOpBeneficiario;

    @FindBy(xpath = "//input[@name='Monto-field']")
    private WebElement lblMontoaTransferir;

    @FindBy(xpath = "//button[contains(.,'Registrar y firmar')]")
    private WebElement btnRegistrarFirmar;

    @FindBy(xpath = "//div[@class='flow-title']")
    private WebElement lblTituloBICEPass;

    @FindBy(xpath = "//h5[normalize-space()='Cerramos la sesión por seguridad']")
    private WebElement msgCerramosSesion;

    @FindBy(xpath = "(//div[contains(@class,'container-fluid card')])[last()]")
    private WebElement contenedorSkeleton;

    @FindBy(xpath = "((//div[contains(@class,'container-fluid card')])[last()]//ds-skeleton)[last()]")
    private WebElement ultSkeletonCuentas;

    @FindBy(xpath = "//porCompletarPostBicePass")
    private WebElement loading;

    @FindBy(xpath = "//h6[normalize-space()='Resumen del archivo']")
    private WebElement lblResumenArchivo;

    @FindBy(xpath = "//li[.//span[normalize-space()='Transferencias']]//span[contains(text(),'transferencias')]")
    private WebElement lblTotalTransferencias;

    @FindBy(xpath = "//label[text()='Elige o arrastra']")
    private WebElement lblEligeArrastra;

    @FindBy(xpath = "//input[@type='file']")
    private WebElement inputArchivo;

    @FindBy(xpath = "//b[normalize-space()='Motivo del error']")
    private WebElement lblMotivoError;

    @FindBy(xpath = "//input[@name='Nombre o razón social-field']")
    private WebElement inputNombreRazonSocialBeneficiario;

    @FindBy(xpath = "//input[@name='RUT-field']")
    private WebElement inputRutBeneficiario;

    @FindBy(xpath = "//input[@name='Número de cuenta-field']")
    private WebElement inputNumeroCuentaBeneficiario;

    @FindBy(xpath = "//input[@name='Email-field']")
    private WebElement inputEmailBeneficiario;

    @FindBy(xpath = "//div[contains(@class,'ds-selector')]//span[normalize-space()='Cuenta de cargo']")
    private WebElement selectorCuentaCargo;

    @FindBy(xpath = "//p[normalize-space()='Los datos que ingresaste pertenecen a un beneficiario guardado']")
    private WebElement lblMensajeBeneficiarioGuardado;

    @FindBy(xpath = "//p[normalize-space()='Las transferencias quedaron registradas y pendientes de firmas']")
    private WebElement msjTefRegistradasPendientes;

    @FindBy(xpath = "//h6[normalize-space()='Registrar a nuevo beneficiario']")
    private WebElement modalNuevoBeneficiario;

    @FindBy(xpath = "//button[.//span[normalize-space()='Agregar']]")
    private WebElement btnAgregarBeneficiario;

    @FindBy(id = "beneficiaryTemplate")
    private WebElement selectorBeneficiario;

    @FindBy(xpath = "//span[contains(@class,'suhheading')]")
    private WebElement nombreBeneficiario;

    @FindBy(xpath = "//span[normalize-space()='RUT']/following-sibling::strong")
    private WebElement rutBeneficiario;

    @FindBy(xpath = "//span[normalize-space()='Número de cuenta']/following-sibling::strong")
    private WebElement cuentaBeneficiario;

    @FindBy(xpath = "//span[normalize-space()='Email']/following-sibling::strong")
    private WebElement emailBeneficiario;

    public void validarPantallaRegistro() {
        assertElementDisplayed(h5TituloRegistro);
        assertTextEquals(getText(h5TituloRegistro),
                "Registro de transferencia en moneda extranjera a cuentas BICE");
    }

    public void seleccionarPrimeraCuentaCargo() {
        if (isVisible(lblTotalDisponibleUnicaCta, 5)) {
            logInfo("Única cuenta para transferir seleccionada");
            return;
        }
        assertElementEnabled(drpdwnCuentadeCargo);
        click(drpdwnCuentadeCargo);
        click(primeraOpdrpdwnCuentadeCargo);
    }

    public void ingresarEmailOrdenante(String email) {
        waitElementIsEnabled(inputEmailOrdenante);
        typeWithAction(inputEmailOrdenante, email);
    }

    public void escribirBusquedaRutNombre(String busqueda) {
        click(lblRutNombre);
        scrollCenterElement(lblRutNombre);
        write(inputBuscaNombreRUT, busqueda);
        click(liPrimeraOpBeneficiario);
    }

    public void presionarBtnRegistrarFirmar() {
        click(btnRegistrarFirmar);
    }

    public void validarPantallaTranferenciaBICEPass() {
        assertElementDisplayed(lblTituloBICEPass);
        String titulo = lblTituloBICEPass.getText().replace("\n", " ").trim();
        assertTextEquals(titulo, "Autoriza la transferencia con BICE Pass");
    }

    public void validarMsgSesionCerrada(String txtEsperadp) {
        assertTextEquals(getText(msgCerramosSesion), txtEsperadp);
    }

    public void validarSkeletonNoDesborda() {
        waitElementIsVisible(contenedorSkeleton);
        Rectangle contenedor = contenedorSkeleton.getRect();
        seleccionarPrimeraCuentaCargo();
        waitElementIsVisible(ultSkeletonCuentas);
        Rectangle skeleton = ultSkeletonCuentas.getRect();
        assertTrue(contenedor.getX() + contenedor.getWidth() >= skeleton.getX() + skeleton.getWidth(),
                "Skeleton se deborda por la derecha");
    }

    public void validarLaodingAlAutorizar() {
        assertTrue(waitElementIsVisible(loading));
    }

    public void seleccionarDatosGuardadosImportar(String opcion) {
        clickTagNormalizeSpace("span", opcion);
    }

    public void subirArchivoPlano(String nombreArchivo) {
        uploadResourceDocument(inputArchivo,nombreArchivo);
    }

    public void validarPantallaResumenArchivo() {
        assertElementsDisplayed(lblResumenArchivo);
    }

    public void presionarBotonDinamico(String nombreBoton) {
        clickTagNormalizeSpace("button", nombreBoton);
    }

    public void ingresarRazonSocialBeneficiario(String razonSocialBeneficiario) {
        write(inputNombreRazonSocialBeneficiario, razonSocialBeneficiario);
    }

    public void ingresarRutBeneficiario(String rutBeneficiario) {
        write(inputRutBeneficiario, rutBeneficiario);
    }

    public void ingresarNumctaBeneficiario(String numCtaBeneficiario) {
        write(inputNumeroCuentaBeneficiario, numCtaBeneficiario);
    }

    public void ingresarEmailBeneficiario(String emailBeneficiario) {
        write(inputEmailBeneficiario, emailBeneficiario);
    }

    public void ingresarMontoTransferencia(String monto) {
        typeWithAction(lblMontoaTransferir, monto);
        scrollCenterElement(lblMontoaTransferir);
    }

    public void validarTotalRegistroTransferencias() {
        scrollCenterElement(lblTotalTransferencias);
        waitElementDisplayed(lblTotalTransferencias);
        String texto = lblTotalTransferencias.getText().trim();
        String cantidad = texto.replaceAll("[^0-9]", "");
        assertFalse(cantidad.isEmpty(), "No se encontró la cantidad de transferencias");
        assertTrue(Integer.parseInt(cantidad) > 0, "La cantidad de transferencias debe ser mayor a 0");
    }

    public void validarAlertaFilasConError() {
        assertElementDisplayed(lblMotivoError);
        scrollCenterElement(lblMotivoError);
    }

    public void validarMensajeBeneficiarioGuardado() {
        assertElementsDisplayed(lblMensajeBeneficiarioGuardado);
    }

    public void validarMensajeErrorBeneficiario(String mensaje) {
        assertElementDisplayedByTextNormalizeOrTag("div", "span", mensaje);
    }

    public void validarBotonAgregarBeneficiarioDeshabilitado() {
        String clases = btnAgregarBeneficiario.getAttribute("class");
        boolean deshabilitado = !btnAgregarBeneficiario.isEnabled()
                || (clases != null && clases.contains("is-disabled"));
        assertTrue(deshabilitado, "El botón Agregar debería estar deshabilitado");
    }

    public void seleccionarBeneficiario(String nombre) {
        assertTrue(waitElementDisappear(modalNuevoBeneficiario, 10),
                "El modal de nuevo beneficiario no se cerró después de agregar el beneficiario");
        click(selectorBeneficiario);
        write(inputBuscaNombreRUT, nombre);
        click(liPrimeraOpBeneficiario);
    }

    public void validarDatosBeneficiario(String nombre, String rut, String cuenta, String email) {
        assertElementTextEquals(nombreBeneficiario, nombre);
        assertElementTextEquals(rutBeneficiario, rut);
        assertElementTextEquals(cuentaBeneficiario, cuenta);
        assertElementTextEquals(emailBeneficiario, email);
    }

    public void validarBeneficiarioNoDuplicado(String nombre, String rut, String cuenta, String email) {
        assertTrue(waitElementDisappear(modalNuevoBeneficiario, 10),
                "El modal de nuevo beneficiario no se cerró después de agregar el beneficiario");
        click(selectorBeneficiario);
        write(inputBuscaNombreRUT, normalizeAccountNumber(cuenta));

        By opcionesBeneficiario = By.cssSelector("li.li-filter");
        wait.until(d -> d.findElements(opcionesBeneficiario).stream().anyMatch(WebElement::isDisplayed));
        List<WebElement> coincidencias = driver.findElements(opcionesBeneficiario).stream()
                .filter(WebElement::isDisplayed)
                .toList();
        assertTrue(coincidencias.size() == 1,
                "Se esperaba un único beneficiario para la cuenta '" + cuenta + "', pero se encontraron "
                        + coincidencias.size());
        click(coincidencias.getFirst());
        validarDatosBeneficiario(nombre, rut, cuenta, email);
    }

    public void agregarBeneficiarioConDobleClic() {
        doubleClick(btnAgregarBeneficiario);
    }

    public void validarModalNuevoBeneficiarioAbierto() {
        assertElementDisplayed(modalNuevoBeneficiario);
    }

    public void validarModalNuevoBeneficiarioCerrado() {
        assertTrue(isElementNotDisplayed(modalNuevoBeneficiario, 5),
                "El modal de nuevo beneficiario continúa visible");
    }

}