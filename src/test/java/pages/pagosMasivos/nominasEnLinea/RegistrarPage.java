package pages.pagosMasivos.nominasEnLinea;

import core.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.time.Duration;
import java.util.List;


public class RegistrarPage extends BasePage {

    ConsultarPage consultarPage = new ConsultarPage();

    @FindBy(xpath = "//span[text()='Ingresa datos de origen']")
    private WebElement ttlDatosOrigen;

    @FindBy(xpath = "//span[text()='Ingresa datos de la nómina']")
    private WebElement ttlDatosNomina;

    @FindBy(xpath = "//span[text()='Carga un archivo de nómina']")
    private WebElement ttlArchivoNomina;

    @FindBy(xpath = "//p[text()='Cuenta pesos']/..//span")
    private WebElement txtNumCtaPesos;

    @FindBy(id = "emailOrdenante")
    private WebElement inputEmailOrdenante;

    @FindBy(xpath = "//input[@id='nombreNomina']")
    private WebElement inputNombreNomina;

    @FindBy(css = "input[id=\"fileInput\"]")
    private WebElement inputFileHidden;

    @FindBy(xpath = "//div[contains(text(), 'Tipo de nómina')]/ancestor::div[contains(@class, 'ds-selector')]")
    private WebElement dropdownTipoNomina;

    @FindBy(xpath = "//ds-dropdown[contains(., 'Formato del archivo a cargar')]")
    private WebElement dropdownFormatoArchivo;

    @FindBy(xpath = "//span[contains(text(), 'Continuar')]/ancestor::button[not(contains(@class,'is-disabled'))]")
    private WebElement btnContinuarCargarArchivo;

    @FindBy(xpath = "//div[contains(@class,'alert-content')]")
    private WebElement msjAlertaError;

    @FindBy(xpath = "//ds-notification/descendant::button")
    private WebElement btnCerrarMsjAlertaError;

    @FindBy(xpath = "//table")
    private WebElement tablaRevisionNomina;

    @FindBy(xpath = "//div[text()=' Firmar en otro momento ']/ancestor::button")
    private WebElement btnFirmarOtroMomento;

    @FindBy(xpath = "//div[text()=' Firmar y Liberar ']/ancestor::button")
    private WebElement btnFirmarLiberar;

    @FindBy(xpath = "//div[text()=' Firmar ']/ancestor::button")
    private WebElement btnFirmar;

    @FindBy(xpath = "//div[text()=' Continuar ']/ancestor::button")
    private WebElement btnContinuarRevisarNomina;

    @FindBy(xpath = "//ds-response-message//h5")
    private WebElement ttlMensaje;

    @FindBy(xpath = "//span[text()='Ir a Nóminas en línea']/ancestor::button")
    private WebElement btnNominasEnLinea;

    @FindBy(xpath = "//span[text()='Registrar otra nómina']/ancestor::button")
    private WebElement btnRegistrarOtraNomina;

    @FindBy(xpath = "//button[contains(.,'Continuar') and contains(@class, 'is-disabled')]")
    private WebElement btnContinuarDisabled;

    @FindBy(xpath = "//button[contains(.,'Continuar') and not(contains(@class, 'disabled'))]")
    private WebElement btnContinuarHabilitado;

    @FindBy(xpath = "//a[contains(.,'Mostrar detalle')]")
    private WebElement btnMostrarDetalle;

    @FindBy(xpath = "//p[text()='Saldo en cuenta:']/./following-sibling::div/child::span[contains(text(),'CLP')]")
    private WebElement saldoCuenta;

    @FindBy(xpath = "//p[text()='Sobregiro disponible:']/./following-sibling::div/child::span[contains(text(),'CLP')]")
    private WebElement sobreGiroDisponible;

    @FindBy(xpath = "//p[text()='Total disponible:']/following-sibling::div/child::p[contains(text(),'CLP')]")
    private WebElement totalDisponible;

    @FindBy(xpath = "//div[text()='Por favor, ingresa un email válido.']")
    private WebElement msgAdvertenciaEmail;

    @FindBy(xpath = "//span[text()='Por favor, elige un tipo de nómina.']")
    private WebElement msgAErrorTipoNomina;

    @FindBy(xpath = "//span[text()='Por favor, elige un formato de archivo.']")
    private WebElement msgErrorFormatoArchivo;

    @FindBy(xpath = "//ds-dropdown//li")
    private List<WebElement> opcionesDropdown;

    @FindBy(xpath = "//div[text()='El nombre de la nómina solo puede contener letras, números y espacios.']")
    private WebElement msgAlertNombreArchivo;

    @FindBy(xpath = "(//span[text()='Ingresa datos de origen']/following::span)[1]")
    private WebElement nroCuentaSeleccionada;

    @FindBy(xpath = "//ds-dropdown[contains(.,'Cuenta de cargo')]")
    private WebElement dropdownCuentaCargo;

    @FindBy(xpath = "//span[contains(text(),'Cuenta')]/ancestor::li")
    private List<WebElement> listaCuentasCargo;

    @FindBy(xpath = "//div[normalize-space()='El archivo supera el peso máximo permitido.']")
    private WebElement msjSuperaPeso;

    @FindBy(xpath = "//div[normalize-space()='El formato del archivo no es compatible']")
    private WebElement msjFormatoNoCompatible;

    @FindBy(xpath = "//ds-textfield[@id='nombreNomina']//child::span[contains(text(),'/')]")
    private WebElement contadorNombreNomina;

    @FindBy(xpath = "//span[normalize-space()='Revisar plantillas']/..")
    private WebElement btnRevisarPlantillas;

    @FindBy(xpath = "//ds-dropdown[contains(.,'Elegir plantilla')]")
    private WebElement dropdownElegirPlantilla;

    @FindBy(id = "searchInput")
    private WebElement inputBuscar;

    @FindBy(xpath = "//button[@aria-label='Cerrar buscador']")
    private WebElement btnLimpiarBusqueda;

    @FindBy(xpath = "//span[contains(text(),'Solo puedes ingresar letras')]")
    private WebElement msjAlertInputBuscar;

    @FindBy(xpath = "//h5[contains(text(),'No se encontraron resultados para')]")
    private WebElement msjSinResultados;

    @FindBy(xpath = "//tbody//tr[contains(@class,'table-content')]")
    private List<WebElement> filasResultadosTabla;

    @FindBy(xpath = "//tr//td")
    private List<WebElement> valoresTablaRevisarNomina;

    @FindBy(xpath = "//tbody//tr[contains(@class,'table-content')]")
    private WebElement columnaBeneficiario;

    @FindBy(xpath = "(//ds-skeleton)[1]")
    private WebElement skeletonTabla;

    @FindBy(xpath = "//td[contains(@class,'text-end') and contains(.,'CLP')]")
    private List<WebElement> montosTabla;

    @FindBy(xpath = "//span[normalize-space()='Monto']/../child::svg-icon")
    private WebElement btnOrdenMonto;

    @FindBy(xpath = "//span[contains(text(),'Estás ingresando') and contains(text(),'registros por un total de')]")
    private WebElement txtTotalizador;

    @FindBy(xpath = "//button[contains(.,'Volver al paso anterior')]")
    private WebElement btnVolverPasoAnterior;

    @FindBy(xpath = "//button[contains(.,'Siguiente') and not(contains(@class,'is-disabled'))]")
    private WebElement btnSiguiente;

    @FindBy(xpath = "//button[contains(.,'Anterior') and not(contains(@class,'is-disabled'))]")
    private WebElement btnAnterior;

    @FindBy(xpath = "//h2[text()='Resumen de registro']")
    private WebElement ttlComprobanteRegistro;

    @FindBy(xpath = "(//h4[text()='Datos de la nómina'])[1]")
    private WebElement subttlDatosNomina;

    @FindBy(xpath = "(//h4[text()='Datos de origen'])[1]")
    private WebElement subttlDatosOrigen;

    @FindBy(xpath = "(//h4[text()='Operación'])[1]")
    private WebElement subttlOperacion;

    @FindBy(xpath = "//tbody//tr[contains(@class,'table-content')]")
    private List<WebElement> tbFilas;

    @FindBy(xpath = "//tbody//tr[contains(@class,'table-content')]//td[2]")
    private List<WebElement> listaBeneficiarios;

    @FindBy(xpath = "//tbody//tr[contains(@class,'table-content')]//td[3]")
    private List<WebElement> listaRuts;

    @FindBy(xpath = "//tbody//tr[contains(@class,'table-content')]//td[4]")
    private List<WebElement> listaCuentas;

    @FindBy(xpath = "//tbody//tr[contains(@class,'table-content')]//td[5]")
    private List<WebElement> listaNumCuentas;

    @FindBy(xpath = "//tbody//tr[contains(@class,'table-content')]//td[6]")
    private List<WebElement> listaMontos;

    @FindBy(xpath = "//td//ds-button//svg-icon")
    private List<WebElement> listaBtnsDetalle;

    @FindBy(xpath = "//tr[not(contains(@style,'hidden'))]//ds-list[contains(.,'Beneficiario')]//span[contains(@class,'value ')]")
    private WebElement valorDetalleBeneficiario;

    @FindBy(xpath = "//tr[not(contains(@style,'hidden'))]//ds-list[contains(.,'RUT')]//span[contains(@class,'value ')]")
    private WebElement valorDetalleRut;

    @FindBy(xpath = "//tr[not(contains(@style,'hidden'))]//ds-list[contains(.,'Banco')]//span[contains(@class,'value ')]")
    private WebElement valorDetalleBanco;

    @FindBy(xpath = "//tr[not(contains(@style,'hidden'))]//ds-list[contains(.,'Número de cuenta')]//span[contains(@class,'value ')]")
    private WebElement valorDetalleNumeroCuenta;

    @FindBy(xpath = "//tr[not(contains(@style,'hidden'))]//ds-list[contains(.,'Tipo de cuenta')]//span[contains(@class,'value ')]")
    private WebElement valorDetalleTipoCuenta;

    @FindBy(xpath = "//tr[not(contains(@style,'hidden'))]//ds-list[contains(.,'Email')]//span[contains(@class,'value ')]")
    private WebElement valorDetalleEmail;

    @FindBy(xpath = "//tr[not(contains(@style,'hidden'))]//ds-list[contains(.,'Monto')]//span[contains(@class,'value ')]")
    private WebElement valorDetalleMonto;

    @FindBy(xpath = "//ds-status[@label='Error']/ancestor::tr//svg-icon")
    private List<WebElement> tbFilasEstadoError;

    @FindBy(xpath = "//div[contains(@class,'desktop-view')]//ds-notification//p[@class=\"ng-star-inserted\"]")
    private WebElement lblMsgMotivoError;

    @FindBy(xpath = "//tbody//tr[contains(@class,'details-row')]")
    private List<WebElement> tbFilasDetalle;

    @FindBy(xpath = "//ds-callout[@variant='warning']//strong[contains(text(),'registros con error')]")
    private WebElement bannerAdvertenciaRegistroError;

    @FindBy(xpath = "//button[contains(.,'Firmar')]")
    private List<WebElement> btnFirmarComprobante;

    public void validarPantallaRegistrarNominas() {
        assertElementsDisplayed(ttlDatosOrigen, ttlDatosNomina, ttlArchivoNomina);
    }

    public void seleccionarPrimeraCtaOrigen() {
        assertElementDisplayed(nroCuentaSeleccionada);
        if (isVisible(txtNumCtaPesos, 6)) {
            logInfo("Única cuenta de origen seleccionada");
            return;
        }
        click(dropdownCuentaCargo);
        click(listaCuentasCargo.getFirst());
    }

    public void seleccionarCtaOrigen(String ctaOrigen) {
        assertElementDisplayed(nroCuentaSeleccionada);
        if (!isElementNotDisplayed(txtNumCtaPesos, 10)) {
            assertElementTextEquals(txtNumCtaPesos, ctaOrigen);
            printSuccess("Cliente posee solo esa cuenta origen");
            return;
        }
        click(dropdownCuentaCargo);
        clickTagContainsDescendantText("li", ctaOrigen);
    }

    public void ingresarEmail(String email) {
        assertElementDisplayed(inputEmailOrdenante);
        typeWithAction(inputEmailOrdenante, email);
    }

    public void seleccionarTipoNomina(String tipoNomina) {
        assertElementDisplayed(dropdownTipoNomina);
        scrollCenterElement(dropdownTipoNomina);
        click(dropdownTipoNomina);
        clickTagNormalizeSpaceAncestor("span", tipoNomina.toUpperCase(), "li");
    }

    public void seleccionarFormatoArchivo(String formato) {
        assertElementDisplayed(dropdownFormatoArchivo);
        click(dropdownFormatoArchivo);
        clickTagNormalizeSpace("span", formato);
    }

    public void ingresarNombreNomina(String nombre) {
        assertElementDisplayed(inputNombreNomina);
        typeWithAction(inputNombreNomina, nombre);
    }

    public void cargarArchivoNomina(String archivo) {
        espera(Duration.ofSeconds(2));
        uploadResourceDocument(inputFileHidden, archivo);
    }

    public void presionoBtnContinuarCargarArchivo() {
        click(btnContinuarCargarArchivo);
        if (isVisible(msjAlertaError, 3)) {
            scrollElementPixel(msjAlertaError, 200);
            failTest("Error al intentar continuar registrando una nómina");
        }
    }

    public void validarTablaVisible() {
        assertElementDisplayed(tablaRevisionNomina);
    }

    public void presionarBtnFirmarEnOtroMomento() {
        click(btnFirmarOtroMomento);
    }

    public void presionoBtnFirmar() {
        assertElementDisplayed(btnFirmar);
        click(btnFirmar);
    }

    public void noVisualizarBtnFirmar() {
        assertTrue(isElementNotDisplayed(btnFirmar, 5),
                "Se visualiza botón firmar");
    }

    public void presionoBtnContinuarRevisarNomina() {
        assertElementDisplayed(btnContinuarRevisarNomina);
        click(btnContinuarRevisarNomina);
    }

    public void validarRegistroNominaCompletado() {
        assertElementDisplayed(ttlMensaje);
    }

    public void presionarBtnRedirigirYValidarPantalla(String btnRegiridir) {
        switch (btnRegiridir.toLowerCase()) {
            case "ir a nominas en linea" -> {
                click(btnNominasEnLinea);
                consultarPage.validarPantallaConsultarNominasApoderado();
            }
            case "registrar otra nomina" -> {
                click(btnRegistrarOtraNomina);
                validarPantallaRegistrarNominas();
            }
            default -> failTest(
                    "No se encontró la opción de botón: " + btnRegiridir
            );
        }
    }

    public void descargarPlantilla(String plantilla) {
        click(btnRevisarPlantillas);
        click(dropdownElegirPlantilla);
        clickTagContainsDescendantText("li", plantilla);
    }

    public void clickBtnMostrarDetalle() {
        clickJs(btnMostrarDetalle);
    }

    public void desplegarDropdown(String tipo) {
        if ("Tipo de nomina".equals(tipo)) {
            scrollCenterElement(dropdownTipoNomina);
            click(dropdownTipoNomina);
        } else if ("Formato del archivo a cargar".equals(tipo)) {
            scrollCenterElement(dropdownFormatoArchivo);
            click(dropdownFormatoArchivo);
        }
    }

    public void ingresarMaxPermitidoNombreNomina(String valor) {
        int cantidad = valor.equals("minimo") ? 1 : valor.equals("maximo") ? 70 : 0;
        typeWithAction(inputNombreNomina, "a".repeat(cantidad));
        doubleClick(dropdownTipoNomina);
    }

    public void validarListaTipoNomina(String dropdown) {
        desplegarDropdown(dropdown);
        switch (dropdown) {
            case "Tipo de nomina" -> assertListEquals(
                    List.of("PROVEEDORES", "REMUNERACIONES", "DIVIDENDOS", "OTROS"),
                    getTexts(opcionesDropdown));
            case "Formato del archivo a cargar" -> assertListEquals(
                    List.of("Nuevo Portal Empresas Formato nuevo.",
                            "Portal Clásico Formato anterior.",
                            "Banco Security Formato Banco Security."),
                    getTexts(opcionesDropdown));
        }
    }

    public void validarBtnContinuarDeshabilitado() {
        assertTrue(waitElementIsVisible(btnContinuarDisabled),
                "No se encontro boton continuar deshabilitado");
    }

    public void validarBtnContinuarHabilitado() {
        assertTrue(waitElementIsVisible(btnContinuarCargarArchivo),
                "No se encontro boton continuar habilitado");
    }

    public void validarDetalleSaldo() {
        assertElementsDisplayed(saldoCuenta, sobreGiroDisponible, totalDisponible);
    }

    public void validarMsgAdvertenciaInput(String input) {
        if ("Email ordenante".equals(input)) {
            doubleClick(inputNombreNomina);
            assertElementDisplayed(msgAdvertenciaEmail);
        } else if ("Nombre de la nomina".equals(input)) {
            doubleClick(inputEmailOrdenante);
            assertElementDisplayed(msgAlertNombreArchivo);
        }
    }

    public void validarMsgAdvertenciaEmailNoVisible() {
        doubleClick(inputNombreNomina);
        assertElementsNotDisplayed(msgAdvertenciaEmail);
    }

    public void validarMsgAdvertenciaDropdownNomina(String nombreCampo) {
        doubleClick(inputEmailOrdenante);
        if ("Tipo de nomina".equals(nombreCampo)) {
            assertTrue(waitElementIsVisible(msgAErrorTipoNomina),
                    "No se visualiza 'Por favor, elige un tipo de nómina.' en Tipo de nómina");
        } else if ("Formato del archivo a cargar".equals(nombreCampo)) {
            assertTrue(waitElementIsVisible(msgErrorFormatoArchivo),
                    "No se visualiza 'Por favor, elige un formato de archivo.' en Formato del archivo a cargar");
        }
    }

    public void validarContadorNombreNomina() {
        assertTextLengthEqualsCounter(
                inputNombreNomina.getAttribute("value"),
                getText(contadorNombreNomina));
    }

    public void validarMsjAlertCargaArchivo(String tipoNomina) {
        switch (tipoNomina.toLowerCase()) {
            case "peso maximo superado" ->
                    assertTrue(waitElementIsVisible(msjSuperaPeso),
                            "No se visualiza mensaje de alerta por " + tipoNomina);
            case "formato no compatible" ->
                    assertTrue(waitElementIsVisible(msjFormatoNoCompatible),
                            "No se visualiza mensaje de alerta por " + tipoNomina);
            default -> failTest("Tipo de alerta no soportado: " + tipoNomina);
        }
    }

    public void validarDescargaZip(String nombre) {
        assertFileDownloadContains(nombre);
    }

    public void buscarEnRevisarNomina(String txt) {
        typeWithAction(inputBuscar, txt);
        waitElementIsVisible(skeletonTabla);
    }

    public void limpiarInputBusqueda() {
        click(btnLimpiarBusqueda);
    }

    public void validarMsjAlertInputBuscar() {
        assertElementDisplayed(msjAlertInputBuscar);
    }

    public void validarMsjSinResultadosBusqueda() {
        assertElementDisplayed(msjSinResultados);
    }

    public void validarResultadosEnTabla() {
        waitElementIsVisible(columnaBeneficiario);
        assertListNotEmpty(filasResultadosTabla, "No se encontraron resultados en tabla");
    }

    public void validarResultadoBusqueda(String valor, String categoria) {
        buscarEnRevisarNomina(valor);
        validarResultadosEnTabla();
        if ("rut".equals(categoria)) {
            boolean encontrado = false;
            for (WebElement element : valoresTablaRevisarNomina) {
                if (normalizeRut(getText(element)).toLowerCase().contains(valor.toLowerCase())) {
                    encontrado = true;
                    break;
                }
            }
            assertTrue(encontrado, "No se encontro " + valor + " en el resultado desplegado");
        } else {
            assertSearchValueOnElementListIgnoreCase(valoresTablaRevisarNomina, valor);
        }
    }

    public void validarOrdenMonto(String orden) {
        scrollDownElement(montosTabla.getFirst());
        if (orden.equals("ASCENDENTE")) {
            assertNumericListSorted(true, montosTabla);
            return;
        }
        assertNumericListSorted(false, montosTabla);
    }

    public void presionarBtnOrdenMonto() {
        clickJs(btnOrdenMonto);
        espera(Duration.ofSeconds(1));
        clickJs(btnOrdenMonto);
    }

    public void validarTotalizador() {
        assertTrue(waitElementIsVisible(txtTotalizador),
                "No se visualiza el totalizador en paso 2, revisar nomina");
    }

    public void clickBtnVolverPaso() {
        clickJs(btnVolverPasoAnterior);
    }

    public void navegarPagina(String paso) {
        if (paso.equals("anterior")) {
            clickJs(btnAnterior);
        } else {
            clickJs(btnSiguiente);
        }
    }

    public void validarPaginacion(String paso) {
        navegarPagina(paso);
        if (paso.equals("anterior")) {
            assertTrue(waitElementIsVisible(btnSiguiente));
        } else {
            assertTrue(waitElementIsVisible(btnAnterior));
        }
    }

    public void validarComprobanteFirmado() {
        assertElementsDisplayed(ttlComprobanteRegistro, subttlDatosNomina,
                subttlDatosOrigen, subttlOperacion);
    }

    public void validarColumasNominaCsv(String archivo) {
        scrollDownElement(listaBeneficiarios.getFirst());
        assertListTextsExistInCsv(getTexts(listaBeneficiarios), archivo);
        assertListTextsExistInCsv(normalizeRuts(getTexts(listaRuts)), archivo);
        assertListTextsExistInCsv(getTexts(listaNumCuentas), archivo);
        assertListTextsExistInCsv(extractDigits(getTexts(listaMontos)), archivo);
    }

    public void validarValoresDetallePrimeraNominaCsv(String archivo) {
        click(listaBtnsDetalle.getFirst());
        assertElementDisplayed(valorDetalleBeneficiario);
        scrollCenterElement(valorDetalleBeneficiario);
        assertTextsExistInCsv(archivo,
                getText(valorDetalleBeneficiario),
                normalizeRut(getText(valorDetalleRut)),
                getText(valorDetalleNumeroCuenta),
                getText(valorDetalleEmail),
                extractDigit(getText(valorDetalleMonto)));
    }

    public void validarBannerAdvertenciaRegistroErrorEnNomina() {
        assertElementDisplayed(bannerAdvertenciaRegistroError);
    }

    public void validarDvMotivoDeError(String error) {
        scrollDownElement(tbFilasEstadoError.getFirst());
        clickJs(tbFilasEstadoError.getFirst());
        assertElementTextContains(lblMsgMotivoError, error);
    }

    public void validarNoExisteBtnFirmarComprobante() {
        waitElementIsVisible(btnRegistrarOtraNomina);
        assertTrue(btnFirmarComprobante.isEmpty(), "Se encontro boton firmar en comprobante");
    }

    public void registrarYFirmarNomina(String cuenta, String tipoNomina, String formatoArchivo, String
            nombreNomina, String archivo, String firma) {
        seleccionarCtaOrigen(cuenta);
        ingresarEmail("automated@bice.cl");
        seleccionarTipoNomina(tipoNomina);
        seleccionarFormatoArchivo(formatoArchivo);
        ingresarNombreNomina(nombreNomina);
        cargarArchivoNomina(archivo);
        presionoBtnContinuarCargarArchivo();
        if (firma.equalsIgnoreCase("firmo")) {
            presionoBtnFirmar();
        } else {
            presionarBtnFirmarEnOtroMomento();
        }
    }

}