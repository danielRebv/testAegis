package pages.transferencias.terceros;

import core.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import utils.database.DatabaseManager;

import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class FirmarPage extends BasePage {

    @FindBy(xpath = "//button[contains(text(),'Firmar')][1]")
    private WebElement btnFirmar;

    @FindBy(xpath = "//bice-table//span[contains(text(),'Para firmar')]")
    private List<WebElement> estadosParaFirmar;

    @FindBy(xpath = "//bice-table//button[contains(text(),'Firmar')]")
    private List<WebElement> botonesFirmar;

    @FindBy(xpath = "//*[normalize-space(text())='Panel de transferencias de bajo valor']")
    private WebElement tituloPanel;

    @FindBy(xpath = "//span[normalize-space(.)='Tus firmas pendientes']/following-sibling::span")
    private WebElement cantidadPendientes;

    @FindBy(xpath = "//p[normalize-space(.)='No tienes transferencias pendientes para firmar']")
    private WebElement mensajeSinPendientes;

    @FindBy(xpath = "//p[normalize-space(.)='Tus transferencias pendientes se verán reflejadas aquí.']")
    private WebElement detalleSinPendientes;

    @FindBy(css = "img[alt='empty operation']")
    private WebElement imagenSinPendientes;

    @FindBy(css = "bice-table .table-hader-cell")
    private List<WebElement> cabeceras;

    @FindBy(css = "bice-table .row-operation")
    private List<WebElement> operaciones;

    @FindBy(css = "li.right.next")
    private WebElement paginaSiguiente;

    @FindBy(css = "li.left.first")
    private WebElement primeraPagina;

    @FindBy(css = "li.page.active")
    private WebElement paginaActiva;

    @FindBy(css = "li.page")
    private List<WebElement> paginas;

    @FindBy(xpath = "//label[normalize-space(.)='Filas por página']")
    private WebElement filasPorPagina;

    @FindBy(css = "bice-ml-select .selector")
    private WebElement selectorFilas;

    @FindBy(xpath = "//button[.//span[normalize-space(.)='Registrar transferencia']]")
    private WebElement registrarTransferencia;

    @FindBy(css = ".flow-type-text")
    private WebElement tituloAutorizacion;

    @FindBy(css = ".flow-title")
    private WebElement metodoAutorizacion;

    @FindBy(css = ".banner-root .content-container")
    private WebElement bannerBicePass;

    @FindBy(css = ".banner-root .image-container")
    private WebElement logoBicePass;

    @FindBy(css = "p.tef-detail-text")
    private List<WebElement> detalleRegistro;

    @FindBy(css = "p.tef-monto-title")
    private WebElement montoRegistro;

    @FindBy(css = "p.operation-detail")
    private List<WebElement> detallePanel;

    @FindBy(css = "p.operation-detail__title")
    private WebElement montoPanel;

    @FindBy(xpath = "//*[normalize-space(text())='¿Quieres anular esta transferencia?']")
    private WebElement tituloAnulacion;

    @FindBy(xpath = "//button[normalize-space(.)='Sí, la quiero anular']")
    private WebElement confirmarAnulacion;

    @FindBy(xpath = "//button[normalize-space(.)='Volver']")
    private WebElement volver;

    @FindBy(xpath = "//*[normalize-space(text())='Anulaste la transferencia']")
    private WebElement tituloAnulada;

    @FindBy(xpath = "//button[normalize-space(.)='Ir al panel de transferencias']")
    private WebElement irAlPanel;

    @FindBy(css = "td")
    private List<WebElement> detalleAnulacion;

    @FindBy(xpath = "//h5[normalize-space(.)='¡Listo! Hicimos la transferencia a terceros']")
    private WebElement firmaCompleta;

    @FindBy(xpath = "//*[normalize-space(text())='Recibimos tu firma, pero aún quedan firmas pendientes']")
    private WebElement firmaParcial;

    @FindBy(xpath = "//*[normalize-space(text())='La transferencia a terceros será enviada una vez que firmen todos los apoderados.']")
    private WebElement mensajeFirmaParcial;

    @FindBy(xpath = "//*[normalize-space(text())='Comprobante de transferencia']")
    private WebElement tituloComprobante;

    @FindBy(xpath = "//p[normalize-space(.)='Monto']/following-sibling::h5")
    private WebElement montoComprobante;

    @FindBy(xpath = "(//span[normalize-space(.)='Nombre o razón social']/../following-sibling::span)[last()]")
    private WebElement beneficiarioComprobante;

    @FindBy(xpath = "(//span[normalize-space(.)='Mensaje']/../following-sibling::span)[last()]")
    private WebElement mensajeComprobante;

    @FindBy(xpath = "(//span[normalize-space(.)='Número de operación']/../following-sibling::span)[last()]")
    private WebElement numeroComprobante;

    private static final List<String> CAMPOS_FIRMA = List.of(
            "Nombre o razón social", "RUT", "Banco", "Tipo de cuenta", "Número de cuenta", "Email beneficiario");

    private final Set<String> operacionesPrevias = new HashSet<>();
    private Map<String, String> transferenciaRegistrada;

    public void presionarBtnFirmar() {
        click(btnFirmar);
    }

    public void validarTablaFirmaPerndientes() {
        validarPanelFirma();
        validarTablaPendientes("con pendientes");
    }

    public void validarPanelFirma() {
        assertElementDisplayed(tituloPanel);
        assertElementDisplayed(cantidadPendientes);
        assertElementDisplayed(registrarTransferencia);
        waitLoaderDisappear();
        wait.until(d -> getText(cantidadPendientes).matches("\\d+"));
    }

    public void validarTablaPendientes(String caso) {
        validarPanelFirma();
        if ("sin pendientes".equals(caso)) {
            assertElementTextEquals(cantidadPendientes, "0");
            assertElementDisplayed(mensajeSinPendientes);
            assertElementDisplayed(detalleSinPendientes);
            assertElementDisplayed(imagenSinPendientes);
            assertListEmpty(operaciones, "Hay operaciones en la empresa sin pendientes");
            assertListEmpty(botonesFirmar, "Hay acciones de firma en el estado vacío");
            return;
        }
        assertTextEquals("con pendientes", caso, "Caso de tabla no soportado");
        assertTrue(Integer.parseInt(getText(cantidadPendientes)) > 0, "Se esperaban firmas pendientes");
        assertTrue(waitElementsAreVisible(operaciones), "La tabla no contiene operaciones visibles");
        assertListEquals(List.of("N° Operación", "Fecha", "Beneficiario", "RUT", "Monto", "Cuenta cargo", "Estado"),
                getTexts(cabeceras), "Las cabeceras de firmas pendientes no coinciden");
        for (WebElement fila : operaciones) {
            List<WebElement> celdas = fila.findElements(By.cssSelector(".row-header > .cell:not(.check-cell):not(.menu-dropdown)"));
            assertIntEquals(7, celdas.size());
            assertTrue(getText(celdas.get(0)).matches("\\d+"), "Número de operación inválido");
            assertDatesValid(List.of(celdas.get(1)), "dd/MM/yyyy");
            assertElementTextNotEmpty(celdas.get(2));
            assertTrue(getText(celdas.get(3)).matches("\\d{1,3}(\\.\\d{3})*-[\\dkK]"), "RUT inválido");
            assertTrue(getText(celdas.get(4)).matches("CLP \\d{1,3}(\\.\\d{3})*"), "Monto inválido");
            assertTrue(normalizeAccountNumber(getText(celdas.get(5))).matches("\\d+"), "Cuenta de cargo inválida");
            assertElementTextEquals(celdas.get(6), "Para firmar");
            assertElementDisplayed(fila.findElement(By.xpath(".//button[normalize-space(.)='Firmar']")));
            assertElementDisplayed(fila.findElement(By.cssSelector("img[alt='goCancelTransfer']")));
            assertElementDisplayed(fila.findElement(By.cssSelector(".menu-dropdown")));
        }
        assertListNotEmpty(paginas);
        assertElementDisplayed(paginaSiguiente);
        assertElementDisplayed(filasPorPagina);
        assertElementDisplayed(selectorFilas);
    }

    // Captura todos los IDs antes de registrar: nunca se firma/anula una operación ajena
    // ni se confunde una transferencia histórica con otra de idénticos datos.
    public void guardarOperacionesPrevias() {
        assertElementDisplayed(tituloPanel);
        waitLoaderDisappear();
        operacionesPrevias.clear();
        if (!operaciones.isEmpty()) {
            irAPrimeraPagina();
            do {
                operaciones.forEach(fila -> operacionesPrevias.add(numeroOperacion(fila)));
            } while (avanzarPagina());
            irAPrimeraPagina();
        }
        storedBoolean = true;
    }

    private String numeroOperacion(WebElement fila) {
        return getText(fila.findElement(By.cssSelector(".numeroOperacion")));
    }

    private void irAPrimeraPagina() {
        if (!getText(paginaActiva).equals("1")) {
            cambiarPagina(primeraPagina);
        }
    }

    private boolean avanzarPagina() {
        if (paginaSiguiente.getAttribute("class").contains("disabled")) {
            return false;
        }
        cambiarPagina(paginaSiguiente);
        return true;
    }

    private void cambiarPagina(WebElement control) {
        String anterior = numeroOperacion(operaciones.getFirst());
        click(control);
        wait.until(d -> !operaciones.isEmpty() && !numeroOperacion(operaciones.getFirst()).equals(anterior));
        waitLoaderDisappear();
    }

    public void validarAutorizacionBicePass() {
        assertElementDisplayed(tituloAutorizacion);
        assertElementDisplayed(metodoAutorizacion);
        assertElementTextMatches(metodoAutorizacion,
                "(?s)Autoriza la transferencia con .*BICE Pass.*terminado en \\d{4}");
        assertElementDisplayed(bannerBicePass);
        assertElementTextContains(bannerBicePass, "¡Autoriza todas las transacciones de tu empresa desde la App BICE Pass!");
        assertElementTextContains(bannerBicePass,
                "Descárgala desde Google Play o App Store y actívala en tu dispositivo móvil con tu RUT y clave de internet.");
        assertElementDisplayed(logoBicePass);
    }

    private Map<String, String> crearDetalleTransferencia(String monto, String nombre,
                                                          String rutDestinatario, String banco,
                                                          String tipoCuenta, String numeroCuenta,
                                                          String mail) {
        Map<String, String> detalle = new LinkedHashMap<>();
        detalle.put("Nombre o razón social", nombre);
        detalle.put("RUT", rutDestinatario);
        detalle.put("Banco", banco);
        detalle.put("Tipo de cuenta", tipoCuenta);
        detalle.put("Número de cuenta", numeroCuenta);
        detalle.put("Email beneficiario", mail);
        detalle.put("Monto", monto);
        return detalle;
    }

    private Map<String, String> crearDetalleAnulacion(String monto, String nombre,
                                                      String rutDestinatario, String banco,
                                                      String tipoCuenta, String numeroCuenta,
                                                      String mail, String comentario) {
        Map<String, String> detalle = crearDetalleTransferencia(
                monto, nombre, rutDestinatario, banco,
                tipoCuenta, numeroCuenta, mail);
        detalle.put("Detalle", comentario);
        return detalle;
    }

    public void validarDetalleRegistro(String monto, String nombre, String rutDestinatario,
                                       String banco, String tipoCuenta, String numeroCuenta,
                                       String mail) {
        validarAutorizacionBicePass();
        Map<String, String> esperado = crearDetalleTransferencia(
                monto, nombre, rutDestinatario, banco, tipoCuenta, numeroCuenta, mail
        );
        transferenciaRegistrada = leerDetalleFirma(detalleRegistro, montoRegistro);
        assertMapEquals(
                normalizarDetalle(esperado),
                transferenciaRegistrada,
                "El detalle de firma no coincide con los datos registrados"
        );
    }

    public void validarFirmaBeneficiarioInscrito(String beneficiario, String monto) {
        validarAutorizacionBicePass();
        transferenciaRegistrada = leerDetalleFirma(detalleRegistro, montoRegistro);
        assertTextEquals(normalizeText(beneficiario), transferenciaRegistrada.get("Nombre o razón social"));
        assertTextEquals(normalizeCurrencyAmount(monto), transferenciaRegistrada.get("Monto"));
    }

    private Map<String, String> leerDetalleFirma(List<WebElement> detalle, WebElement monto) {
        assertTrue(waitElementsAreVisible(detalle), "No se visualiza el detalle de firma");
        assertIntEquals(CAMPOS_FIRMA.size(), detalle.size());
        Map<String, String> valores = new LinkedHashMap<>();
        for (int i = 0; i < CAMPOS_FIRMA.size(); i++) {
            String etiqueta = CAMPOS_FIRMA.get(i);
            String texto = getText(detalle.get(i));
            assertTrue(texto.startsWith(etiqueta + ":"), "Falta el campo de firma " + etiqueta);
            valores.put(etiqueta, texto.substring(etiqueta.length() + 1).trim());
            assertFalse(valores.get(etiqueta).isBlank(), "El detalle está vacío: " + etiqueta);
        }
        String textoMonto = getText(monto);
        assertTrue(textoMonto.matches("Monto:\\s*CLP \\d{1,3}(\\.\\d{3})*"), "Formato de monto de firma inválido");
        valores.put("Monto", textoMonto.substring(textoMonto.indexOf(':') + 1).trim());
        return normalizarDetalle(valores);
    }

    private Map<String, String> normalizarDetalle(Map<String, String> datos) {
        Map<String, String> valores = new LinkedHashMap<>();
        datos.forEach((campo, valor) -> valores.put(campo, normalizarValorDetalle(campo, valor)));
        return valores;
    }

    private String normalizarValorDetalle(String campo, String valor) {
        if ("RUT".equals(campo)) {
            return normalizeRutForDatabase(valor);
        }
        if ("Número de cuenta".equals(campo)) {
            return normalizeAccountNumber(valor);
        }
        if ("Monto".equals(campo)) {
            return normalizeCurrencyAmount(valor);
        }
        return normalizeText(valor);
    }

    private WebElement buscarOperacionRegistrada() {
        assertTrue(storedBoolean, "Guarda las operaciones del panel antes de registrar");
        assertTrue(transferenciaRegistrada != null, "Valida primero el detalle de la transferencia registrada");
        assertElementDisplayed(tituloPanel);
        waitLoaderDisappear();
        assertTrue(waitElementsAreVisible(operaciones), "No hay operaciones en el panel");
        irAPrimeraPagina();
        if (storedString == null) {
            Set<String> candidatas = new HashSet<>();
            do {
                for (WebElement fila : operaciones) {
                    String numero = numeroOperacion(fila);
                    if (!operacionesPrevias.contains(numero)
                            && normalizeText(getText(fila.findElement(By.cssSelector(".client-name"))))
                            .equals(transferenciaRegistrada.get("Nombre o razón social"))
                            && normalizeRutForDatabase(getText(fila.findElement(By.cssSelector(".rutAbono"))))
                            .equals(transferenciaRegistrada.get("RUT"))
                            && normalizeCurrencyAmount(getText(fila.findElement(By.cssSelector(".monto"))))
                            .equals(transferenciaRegistrada.get("Monto"))) {
                        candidatas.add(numero);
                    }
                }
            } while (avanzarPagina());
            assertIntEquals(1, candidatas.size());
            storedString = candidatas.iterator().next();
            irAPrimeraPagina();
        }
        do {
            for (WebElement fila : operaciones) {
                if (numeroOperacion(fila).equals(storedString)) {
                    return fila;
                }
            }
        } while (avanzarPagina());
        throw new AssertionError("No se encontró la operación recién registrada " + storedString);
    }

    public void abrirFirmaRegistrada() {
        WebElement fila = buscarOperacionRegistrada();
        click(fila.findElement(By.xpath(".//button[normalize-space(.)='Firmar']")));
    }

    public void validarDetalleFirmaDesdePanel() {
        validarAutorizacionBicePass();
        assertMapEquals(transferenciaRegistrada, leerDetalleFirma(detallePanel, montoPanel),
                "Los datos almacenados cambiaron entre el registro y la firma desde el panel");
    }

    public void iniciarAnulacionRegistrada() {
        storedBoolean2 = false;
        click(buscarOperacionRegistrada().findElement(By.cssSelector("img[alt='goCancelTransfer']")));
    }

    private void validarDetalleAnulacion(String monto, String nombre, String rutDestinatario,
                                         String banco, String tipoCuenta, String numeroCuenta,
                                         String mail, String comentario) {
        assertTrue(waitElementsAreVisible(detalleAnulacion), "No se visualiza el detalle de anulación");
        Map<String, String> esperado = crearDetalleAnulacion(monto, nombre, rutDestinatario, banco, tipoCuenta, numeroCuenta, mail, comentario);
        assertIntEquals(esperado.size() * 2, detalleAnulacion.size());
        Map<String, String> actual = new LinkedHashMap<>();
        for (int i = 0; i < detalleAnulacion.size(); i += 2) {
            String etiqueta = getText(detalleAnulacion.get(i));
            assertFalse(actual.containsKey(etiqueta), "Campo duplicado en la anulación: " + etiqueta);
            actual.put(etiqueta, getText(detalleAnulacion.get(i + 1)));
        }
        assertMapEquals(
                normalizarDetalle(esperado),
                normalizarDetalle(actual),
                "El detalle completo de anulación no coincide"
        );
        Map<String, String> detalleFirma = new LinkedHashMap<>(actual);
        detalleFirma.remove("Detalle");
        assertMapEquals(
                transferenciaRegistrada,
                normalizarDetalle(detalleFirma),
                "La anulación no corresponde a la transferencia registrada"
        );
    }

    public void validarConfirmacionAnulacion(String monto, String nombre, String rutDestinatario,
                                             String banco, String tipoCuenta, String numeroCuenta,
                                             String mail, String comentario) {
        assertElementDisplayed(tituloAnulacion);
        assertElementDisplayed(confirmarAnulacion);
        assertElementDisplayed(volver);
        validarDetalleAnulacion(monto, nombre, rutDestinatario, banco, tipoCuenta, numeroCuenta, mail, comentario);

        storedBoolean2 = true;
    }

    public void confirmarAnulacion() {
        assertTrue(storedBoolean2, "No se puede anular sin validar todos los datos de confirmación");
        click(confirmarAnulacion);
    }

    public void validarAnulacionExitosa(String monto, String nombre, String rutDestinatario,
                                        String banco, String tipoCuenta, String numeroCuenta,
                                        String mail, String comentario) {
        assertElementDisplayed(tituloAnulada);
        assertElementDisplayed(irAlPanel);
        validarDetalleAnulacion(monto, nombre, rutDestinatario, banco, tipoCuenta, numeroCuenta, mail, comentario);
    }

    public void autorizarConBicePass() {
        validarAutorizacionBicePass();
        failTest("BLOCKED_BICEPASS: el target no dispone de un proveedor seguro de autorización "
                + "BicePass ni de un dispositivo/control de QA aprobado. No se usa OTP fijo ni se simula éxito. "
                + "Completar esta integración es requisito para 355624 y 215031.");
    }

    public void validarResultadoFirma(String tipoUsuario) {
        switch (tipoUsuario) {
            case "Monoapoderado":
                assertElementDisplayed(firmaCompleta);
                assertElementDisplayed(tituloComprobante);
                break;
            case "Firma parcial":
                assertElementDisplayed(firmaParcial);
                assertElementDisplayed(mensajeFirmaParcial);
                break;
            default:
                throw new IllegalArgumentException("Tipo de firma no soportado: " + tipoUsuario);
        }
    }

    public void validarComprobanteExitoso(String beneficiario, String monto, String mensaje) {
        validarResultadoFirma("Monoapoderado");
        assertTextEquals(normalizeCurrencyAmount(monto), normalizeCurrencyAmount(getText(montoComprobante)));
        assertElementTextNormalizeEquals(beneficiarioComprobante, beneficiario);
        assertElementTextEquals(mensajeComprobante, mensaje);
        storedString = getText(numeroComprobante);
        assertTrue(storedString.matches("\\d+"), "Número de operación inválido en comprobante");
    }

    public void validarEstadoOperacionEnBD(int estado, int accion) {
        validateSavedData();
        assertTrue(storedString.matches("\\d+"), "Falta el número de operación del comprobante");
        String query = "SELECT COD_ESTADO, COD_ACCION FROM TBL_OPER_PROG WHERE NUM_OPER_PROG = '" + storedString + "'";
        List<Map<String, Object>> resultados = DatabaseManager.createClient().executeQuery(query).getRows();
        assertIntEquals(1, resultados.size());
        assertTextEquals(String.valueOf(estado), valorColumna(resultados.getFirst(), "COD_ESTADO"));
        assertTextEquals(String.valueOf(accion), valorColumna(resultados.getFirst(), "COD_ACCION"));
    }
}
