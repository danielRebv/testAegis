package pages.transferencias.terceros;

import core.BasePage;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import pages.login.LoginPage;
import utils.database.DatabaseManager;

import java.time.Duration;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

public class RegistrarPage extends BasePage {

    @FindBy(xpath = "//h5[text()=' Registro de transferencia a terceros ']")
    private WebElement ttlRegistroTefTerceros;

    @FindBy(xpath = "//span[normalize-space(.)='Total disponible']/following-sibling::span[contains(@class,'value')]]")
    private WebElement valorMontoDisponible;

    @FindBy(xpath = "//div[normalize-space(.)='Cuenta de cargo']/ancestor::div[@class='ds-selector']")
    private WebElement selectorCuentaCargo;

    @FindBy(xpath = "//ul[contains(@class,'options')]//span[contains(text(),'Cuenta')]")
    private List<WebElement> listaCuentasCargo;

    @FindBy(xpath = "//p[normalize-space()='Total disponible:']")
    private WebElement lblTotalDisponibleUnicaCta;

    @FindBy(xpath = "//div[contains(text(),'Busca por nombre')]/ancestor::div[contains(@class,'ds-selector')]")
    private WebElement selectorBeneficiario;

    @FindBy(xpath = "//ds-dropdown[@id='beneficiario']//ul[contains(@class,'options')]//li")
    private List<WebElement> listaBeneficiarios;

    @FindBy(xpath = "//ds-dropdown[@id='beneficiario']//span[contains(@class,'suhheading')]")
    private List<WebElement> listaNombresBeneficiarios;

    @FindBy(xpath = "//span[contains(text(),'Nuevo beneficiario')]")
    private WebElement btnNuevoBeneficiario;

    @FindBy(xpath = "//h6[text()='Registrar a nuevo beneficiario']")
    private WebElement ttlRegistrarANuevoBeneficiario;

    @FindBy(css = "input[id='Nombre o razón social-field']")
    private WebElement inputNombreBeneficiario;

    @FindBy(css = "input[id='RUT-field']")
    private WebElement inputRutBeneficiario;

    @FindBy(xpath = "//ds-dropdown[@label='Banco']")
    private WebElement dropdownBancoBeneficiario;

    @FindBy(xpath = "//ds-dropdown[@label='Tipo de cuenta']")
    private WebElement dropdownTipoCuenta;

    @FindBy(css = "input[id='Número de cuenta-field']")
    private WebElement inputNumeroCuenta;

    @FindBy(css = "input[id='Email-field']")
    private WebElement inputEmailBeneficiario;

    @FindBy(xpath = "//ds-textfield[@label='RUT']//div[contains(@class,'input__helper-text--error')]")
    private WebElement txtErrorRutBeneficiario;

    @FindBy(xpath = "//ds-textfield[@label='Email']//div[contains(@class,'input__helper-text--error')]")
    private WebElement txtErrorEmailBeneficiario;

    @FindBy(xpath = "//button/span[contains(text(),'Agregar')]/..")
    private WebElement btnAgregarBeneficiario;

    @FindBy(xpath = "//button[@class='btn btn-secondary btn-fullwidth ng-star-inserted']")
    private WebElement btnVolver;

    @FindBy(xpath = "//div[@class=\"overlay drawer-closed\"]")
    private WebElement modalNuevoBeneficiarioCerrado;

    @FindBy(xpath = "//input[@id='emailClienteOrdenante']")
    private WebElement inputEmailOrdenante;

    @FindBy(xpath = "//input[@id='monto']")
    private WebElement inputMonto;

    @FindBy(xpath = "//ds-textfield[@label='Monto']//div[contains(@class,'input__helper-text--error')]")
    private WebElement txtErrorMonto;

    @FindBy(xpath = "//textarea[@placeholder='Mensaje']")
    private WebElement inputMensaje;

    @FindBy(xpath = "//span[contains(text(),'Registrar y firmar')]")
    private WebElement btnRegistrarYFirmar;

    @FindBy(xpath = "//span[text()='Registrar y firmar']/..")
    private WebElement btnRegistraryFirmar2;

    @FindBy(xpath = "//span[normalize-space(.)='Beneficiario']/following-sibling::span[contains(@class,'value')]")
    private WebElement valorNombreBeneficiarioEnResumen;

    @FindBy(xpath = "//span[normalize-space(.)='RUT']/following-sibling::span[contains(@class,'value')]")
    private WebElement valorRutBeneficiarioEnResumen;

    @FindBy(xpath = "//span[normalize-space(.)='Banco']/following-sibling::span[contains(@class,'value')]")
    private WebElement valorBancoBeneficiarioEnResumen;

    @FindBy(xpath = "//span[normalize-space(.)='Tipo de cuenta']/following-sibling::span[contains(@class,'value')]")
    private WebElement valorTipoCuentaBeneficiarioEnResumen;

    @FindBy(xpath = "//span[normalize-space(.)='Número de cuenta']/following-sibling::span[contains(@class,'value')]")
    private WebElement valorNumCuentaBeneficiarioEnResumen;

    @FindBy(xpath = "//span[normalize-space(.)='Email (Opcional)']/following-sibling::span[contains(@class,'value')]")
    private WebElement valorEmailBeneficiarioEnResumen;

    @FindBy(css = "ds-textfield[id='emailClienteOrdenante'] .input__helper-text")
    private WebElement textoAyudaEmailOrdenante;

    @FindBy(xpath = "//ds-textfield[@label='Número de cuenta']//div[contains(@class,'input__helper-text--error')]")
    private WebElement txtErrorNumeroCuenta;

    @FindBy(css = "ds-dropdown[label='Cuenta de cargo'] .ds-selector")
    private WebElement selectorCuentaOrigen;

    @FindBy(css = "ds-dropdown[label='Cuenta de cargo'] ul.options li")
    private List<WebElement> cuentasOrigen;

    public void iniciarSesionMigracion(String rut, String variableCredencial) {
        String password = System.getenv(variableCredencial);
        assertTrue(password != null && !password.isBlank(),
                "Falta la credencial de QA en la variable " + variableCredencial);
        new LoginPage().iniciarSesion(rut, password);
    }

    public void seleccionarCuentaOrigen() {
        validarPantallaTefTercero();
        // Una única cuenta se muestra como resumen, sin selector.
        if (!driver.findElements(By.cssSelector("ds-dropdown[label='Cuenta de cargo']")).isEmpty()) {
            click(selectorCuentaOrigen);
            assertTrue(waitElementsAreVisible(cuentasOrigen), "No hay cuentas de origen disponibles");
            click(cuentasOrigen.getFirst());
        } else {
            assertElementDisplayed(lblTotalDisponibleUnicaCta);
        }
    }

    public void validarPantallaTefTercero() {
        assertElementDisplayed(ttlRegistroTefTerceros, 20);
    }


    public void presionarBtnNuevoDestinatario() {
        allowClipboardPermission();
        clickJs(btnNuevoBeneficiario);
    }

    public void validarFormularioRegistrarANuevoBeneficiario() {
        assertElementDisplayed(ttlRegistrarANuevoBeneficiario);
    }

    public void ingresoDatosFormularioNuevoBeneficiario(String nombre, String rut, String banco,
                                                        String tipoCuenta, String numero, String email) {
        write(inputNombreBeneficiario, nombre);
        write(inputRutBeneficiario, rut);
        click(dropdownBancoBeneficiario);
        By opcionBanco = By.xpath("//ds-dropdown[@label='Banco']//li[.//span[normalize-space(.)='" + banco + "']]");
        waitUntilElement(opcionBanco, Duration.ofSeconds(15));
        click(driver.findElement(opcionBanco));
        click(dropdownTipoCuenta);
        By opcionTipoCuenta = By.xpath("//ds-dropdown[@label='Tipo de cuenta']//li[.//span[normalize-space(.)='" + tipoCuenta + "']]");
        waitUntilElement(opcionTipoCuenta, Duration.ofSeconds(15));
        click(driver.findElement(opcionTipoCuenta));
        write(inputNumeroCuenta, numero);
        write(inputEmailBeneficiario, email);
    }

    public void presionarBtnAgregarNuevoBeneficiario() {
        click(btnAgregarBeneficiario);
    }

    public void validarMensajeErrorRut(String mensajeEsperado) {
        assertElementDisplayed(txtErrorRutBeneficiario);
        assertElementTextEquals(txtErrorRutBeneficiario, mensajeEsperado);
    }

    public void validarMensajeErrorEmail(String mensajeEsperado) {
        assertElementDisplayed(txtErrorEmailBeneficiario);
        assertElementTextEquals(txtErrorEmailBeneficiario, mensajeEsperado);
    }

    public void validarBotonAgregarDeshabilitado() {
        assertElementDisplayed(btnAgregarBeneficiario);
        assertElementAttributeContains(btnAgregarBeneficiario, "class", "is-disabled");
    }

    public void cerrarFormularioAgregarNuevoBeneficiario() {
        click(btnVolver);
    }

    public void validarFormularioCerrado() {
        waitForLoaderToDisappear(ttlRegistrarANuevoBeneficiario, 5);
        assertTrue(waitElementIsEnabled(btnAgregarBeneficiario), "El formulario no se cerro correctamente");
    }

    public void validarBeneficiarioCreado(String nombreBeneficiario) {
        assertElementDisplayed(modalNuevoBeneficiarioCerrado);
        waitElementContainsText(valorNombreBeneficiarioEnResumen, nombreBeneficiario);
        assertElementTextEquals(valorNombreBeneficiarioEnResumen, nombreBeneficiario);
        scrollCenterElement(valorNombreBeneficiarioEnResumen);
    }

    public void validarMensajeValidacion(String mensaje) {
        assertElementDisplayed(driver.findElement(By.xpath(("//*[normalize-space()='" + mensaje + "']"))));
    }

    public void validarCampoNumeroCuentaSoloContieneDigitos() {
        String valorActual = inputNumeroCuenta.getAttribute("value");
        assertTrue(Objects.requireNonNull(inputNumeroCuenta.getAttribute("value"))
                        .matches("[0-9]*"),
                "El campo numero de cuenta contiene caracteres no permitidos: '" + valorActual + "'");
    }

    public void ingresarEmailOrdenante(String correo) {
        type(inputEmailOrdenante, correo);
        pressTab(inputEmailOrdenante);
    }

    public void validarTextoAyudaEmailOrdenante(String mensaje) {
        waitElementContainsText(textoAyudaEmailOrdenante, mensaje);
        assertElementTextEquals(textoAyudaEmailOrdenante, mensaje);
    }

    public void validarMensajeErrorNumeroCuenta(String mensaje) {
        assertElementDisplayed(txtErrorNumeroCuenta);
        assertElementTextEquals(txtErrorNumeroCuenta, mensaje);
        validarFormularioRegistrarANuevoBeneficiario();
    }

    public void seleccionarBeneficiario(String beneficiario) {
        scrollCenterElement(selectorBeneficiario);
        clickJs(selectorBeneficiario);
        By opcion = By.xpath("//ds-dropdown[@id='beneficiario']//li//span[normalize-space(.)='" + beneficiario + "']");
        waitUntilElement(opcion, Duration.ofSeconds(15));
        click(driver.findElement(opcion));
    }

    public void ingresarMontoATransferir(String monto) {
        typeWithAction(inputMonto, monto);
        pressTab(inputMonto);
    }

    public void validarMensajeErrorMontoMaximo() {
        assertElementDisplayed(txtErrorMonto);
        assertElementTextMatches(txtErrorMonto,
                "Puedes transferir hasta CLP \\d+ a un beneficiario guardado.");
    }

    public void ingresarMontoMayorSaldo() {
        String montoMayorSaldo = addToValue(getText(valorMontoDisponible), 1);
        ingresarMontoATransferir(montoMayorSaldo);
    }

    public void validarMensajeErrorSaldoInsuficiente() {
        assertElementDisplayed(txtErrorMonto);
        assertElementTextEquals(txtErrorMonto, "Saldo Insuficiente");
    }

    public void ingresarMensaje(String comentario) {
        write(inputMensaje, comentario);
    }

    public void validarMensajeErrorMonto(String msjError) {
        assertElementDisplayed(txtErrorMonto);
        assertElementTextEquals(txtErrorMonto, msjError);
    }

    public void presionarBtnRegistrarYFirmar() {
        assertElementDisplayed(btnRegistrarYFirmar);
        visualizarEstadoBtnRegistrarYFirmar(true);
        assertFalse(Objects.requireNonNull(btnRegistraryFirmar2.getAttribute("class")).contains("is-disabled"),
                "Registrar y firmar está deshabilitado");
        clickJs(btnRegistrarYFirmar);
    }

    public void registrarBeneficiarioInscrito(String beneficiario, int monto, String mensaje) {
        assertTrue(monto > 0 && monto <= 1, "La aprobación legacy 215031 permite un máximo de CLP 1");
        validarPantallaTefTercero();
        seleccionarCuentaOrigen();
        seleccionarBeneficiario(beneficiario);
        ingresarMontoATransferir(String.valueOf(monto));
        ingresarMensaje(mensaje);
        presionarBtnRegistrarYFirmar();
    }

    public void visualizarEstadoBtnRegistrarYFirmar(boolean estado) {
        waitElementIsVisible(btnRegistraryFirmar2);
        if (estado) {
            assertElementEnabled(btnRegistraryFirmar2);
        } else {
            assertElementAttributeContains(btnRegistraryFirmar2, "class", "is-disabled");
        }
    }

    public void compararMontoEsperado(String monto) {
        assertTextEquals(inputMonto.getAttribute("value"), monto);
    }

    public void cargarValidarListaBeneficiariosDesdeContexto(String rut) {
        scrollCenterElement(selectorBeneficiario);
        click(selectorBeneficiario);

        assertFalse(rut.isEmpty(), "El RUT viene vacío");

        List<Map<String, String>> beneficiariosFront = obtenerListaBeneficiarios();
        storedStringObject = obtenerCuentasAbonoPorRutsUsuarioEnBd(rut);

        validarBeneficiariosFrontContraBD(beneficiariosFront, storedStringObject);
    }

    public List<Map<String, String>> obtenerListaBeneficiarios() {
        assertListNotEmpty(listaBeneficiarios, "No se encontraron beneficiarios visibles en el dropdown");
        return listaBeneficiarios.stream()
                .map(this::getBeneficiaryCardValues)
                .collect(Collectors.toList());
    }


    public List<Map<String, Object>> obtenerCuentasAbonoPorRutsUsuarioEnBd(String rutUsuario) {
        printBD("Obtengo clientes por rut usuario en bd");
        List<String> rutsCliente = obtenerClientesEnBd(normalizeRutForDatabase(rutUsuario));
        if (rutsCliente.isEmpty()) {
            throw new IllegalStateException("No se encontraron RUT_CLIENTE para RUT_USUARIO: " + rutUsuario);
        }

        printBD("Obtengo cuentas abono por rut cliente en bd");
        return obtenerCuentasEnBd(rutsCliente.getFirst());
    }

    public List<String> obtenerClientesEnBd(String rutUsuario) {
        String query = readSql("select_clientes.sql").formatted(rutUsuario);
        List<Map<String, Object>> resultados = DatabaseManager.createClient().executeQuery(query).getRows();
        printQueryResults(query, resultados);

        return resultados.stream()
                .map(fila -> fila.get("RUT_CLIENTE"))
                .filter(Objects::nonNull)
                .map(valor -> normalizeRut(String.valueOf(valor)))
                .filter(valor -> !valor.isEmpty() && !"NULL".equalsIgnoreCase(valor))
                .distinct()
                .collect(Collectors.toList());
    }

    public List<Map<String, Object>> obtenerCuentasEnBd(String rutCliente) {
        String query = readSql("select_cuentas_abono.sql").formatted(rutCliente);
        List<Map<String, Object>> resultados = DatabaseManager.createClient().executeQuery(query).getRows();
        printQueryResults(query, resultados);

        return resultados;
    }

    public void validarBeneficiariosFrontContraBD(List<Map<String, String>> beneficiariosFront,
                                                  List<Map<String, Object>> cuentasAbonoDB) {

        Set<String> uiOwners = beneficiariosFront.stream()
                .map(b -> normalizeText(b.get("nombre")))
                .filter(nombre -> !nombre.isBlank())
                .collect(Collectors.toSet());

        Set<String> dbOwners = cuentasAbonoDB.stream()
                .map(row -> normalizeText(
                        valorColumna(row, "titular_cta_abono")))
                .filter(text -> !text.isBlank())
                .collect(Collectors.toSet());

        Assertions.assertEquals(dbOwners, uiOwners, "Los titulares mostrados en front no coinciden con los obtenidos desde la BD");
    }

    public void validarBeneficiarioBuscado(String rutBeneficiario) {
        clickTagNormalizeSpace("span", rutBeneficiario);
        seleccionarBeneficiario(rutBeneficiario);
        assertElementTextEquals(valorRutBeneficiarioEnResumen, rutBeneficiario);
        validarRecuadroBeneficiarioContraQueryCuentaAbono(storedStringObject);
    }

    public void validarRecuadroBeneficiarioContraQueryCuentaAbono(List<Map<String, Object>> cuentasAbonoDB) {
        Map<String, String> front = Map.of(
                "nombre", getText(valorNombreBeneficiarioEnResumen),
                "rut", normalizeRutForDatabase(getText(valorRutBeneficiarioEnResumen)),
                "numero_cuenta", normalizeAccountNumber(getText(valorNumCuentaBeneficiarioEnResumen)),
                "tipo_cuenta", getText(valorTipoCuentaBeneficiarioEnResumen)
        );

        Map<String, Object> filaBd = obtenerBeneficiarioBd(cuentasAbonoDB,
                normalizeRutForDatabase(getText(valorRutBeneficiarioEnResumen)));

        Map<String, String> bd = Map.of(
                "nombre", valorColumna(filaBd, "titular_cta_abono"),
                "rut", valorColumna(filaBd, "rut_cta_abono"),
                "numero_cuenta",valorColumna(filaBd, "numero_prod_abo"),
                "tipo_cuenta", valorColumna(filaBd, "nom_producto")
        );

        assertMapEquals(bd, front, "Los datos del beneficiario no coinciden entre Front y BD");

    }

}