package pages.pagosMasivos.nominasEnLinea;

import core.BasePage;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import pages.home.HomePage;

import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class ConsultarPage extends BasePage {

    HomePage homePage = new HomePage();

    @FindBy(xpath = "//lib-fe-nomina-instantanea-lib//div//h5")
    private WebElement titulo;

    @FindBy(xpath = "//div/h6[contains(text(),'Datos de la nómina')]")
    private WebElement ttlDatosNomina;

    @FindBy(xpath = "//div/h5[contains(text(),'Datos de origen')]")
    private WebElement ttlDatosOrigen;

    @FindBy(xpath = "//div/h5[contains(text(),'Información adicional')]")
    private WebElement ttlInfoAdicional;

    @FindBy(xpath = "//div/h6[contains(text(),'Resumen de registros')]")
    private WebElement ttlResumenRegistros;

    @FindBy(xpath = "//div[@aria-label=\" Consultar\"]")
    private WebElement tabConsultar;

    @FindBy(xpath = "//div[@aria-label=\" Firmar\"]")
    private WebElement tabFirmar;

    @FindBy(xpath = "//div[@aria-label=\" Liberar\"]")
    private WebElement tabLiberar;

    @FindBy(xpath = "//button[contains(.,'Registrar nómina en línea')]")
    private WebElement btnRegistrarNominasEnLinea;

    @FindBy(xpath = "//p[text()='Cuenta pesos']/..//span")
    private WebElement txtNumCtaPesos;

    @FindBy(xpath = "//div/ds-table/table/tbody/tr")
    private List<WebElement> listadoNominas;

    @FindBy(xpath = "//td/div/ds-button/button/span[contains(text(),'Anular')]")
    private WebElement btnAnular;

    @FindBy(xpath = "//tr[not(contains(@style,'display:none'))]//button[.='Detalle de registros']")
    private WebElement btnDetalleRegistros;

    @FindBy(xpath = "//div/h5[contains(text(),'Detalle de registros')]")
    private WebElement ttlDetalleRegistros;

    @FindBy(xpath = "//div//span[contains(text(),'Nombre de nómina:')]")
    private WebElement lblNombreNomina;

    @FindBy(xpath = "//p[text()='Para firmar']/ancestor::tr//ds-button[normalize-space()='Anular']")
    private List<WebElement> listaBtnAnularNominar;

    @FindBy(xpath = "//tr[.//p[normalize-space()='Rechazada']]//ds-button[@label='Revisar registros']")
    private List<WebElement> listaBtnRevisarRegistros;

    @FindBy(xpath = "//tr[.//p[contains(normalize-space(),'Rechazado')]]//ds-button[@type='iconButton']")
    private List<WebElement> listaDetalleRegistrosRechazado;

    @FindBy(xpath = "//ds-button[@type='iconButton' and not(ancestor::div[@class='drop-list'])]")
    private List<WebElement> btnMasDetalleLista;

    @FindBy(xpath = "//table/thead[@class='table-header']/tr")
    private WebElement headerRegistrosDeNominas;

    @FindBy(xpath = "//tbody[@class='table-body']/tr[contains(@class,'table-content')]")
    private List<WebElement> registrosDeNomina;

    @FindBy(xpath = "//ds-checkbox//span[@class='customCheck']")
    private List<WebElement> chkRegistrosFirmar;

    @FindBy(xpath = "(//span[normalize-space()='Detalle']/following::span)[1]")
    private WebElement campoDetalle;

    @FindBy(xpath = "(//span[normalize-space()='Número de cuenta']/following::span)[1]")
    private WebElement campoNroCuenta;

    @FindBy(xpath = "//span[normalize-space(text())='Tipo']/ancestor::ds-header-item//svg-icon")
    private WebElement filtroTipo;

    @FindBy(xpath = "//span[normalize-space(text())='Estado']/ancestor::ds-header-item//svg-icon")
    private WebElement filtroEstado;

    @FindBy(xpath = "//button[@aria-label=\"Open calendar\"]")
    private WebElement btnAbrirCalendario;

    @FindBy(xpath = "//div[@class=\"month-selector\"]//ds-droplist")
    private WebElement droplistMeses;

    @FindBy(xpath = "//div[@class=\"year-selector\"]//ds-droplist")
    private WebElement droplistAnios;

    @FindBy(xpath = "//input[@id='searchInput']")
    private WebElement inputBusqueda;

    @FindBy(xpath = "//tr[contains(@class,'table-content')]/td")
    private List<WebElement> listaCeldas;

    @FindBy(xpath = "//tr[contains(@class,'table-content')]/td[2]")
    private List<WebElement> listaCeldasNombreNomina;

    @FindBy(xpath = "//tr[contains(@class,'table-content')]/td[3]")
    private List<WebElement> listaCeldasTipo;

    @FindBy(xpath = "//tr[contains(@class,'table-content')]/td[6]//p")
    private List<WebElement> listaCeldasEstado;

    @FindBy(xpath = "//span[contains(@class,'ds-tooltip')]")
    private WebElement tooltipNombreNomina;

    @FindBy(xpath = "//ds-response-message/div/h5")
    private WebElement tituloSinResultados;

    @FindBy(xpath = "//ds-response-message/div/div")
    private WebElement subtituloSinResultados;

    @FindBy(className = "month-selector")
    private WebElement selectorMes;

    @FindBy(className = "year-selector")
    private WebElement selectorAnio;

    @FindBy(xpath = "//div[contains(@class,'desktop-view')]//ds-response-message//response-message-icon")
    private WebElement iconoSinRegistroNomina;

    @FindBy(xpath = "//div[contains(@class,'desktop-view')]//ds-response-message//h5")
    private WebElement tituloSinRegistroNomina;

    @FindBy(xpath = "//div[contains(@class,'desktop-view')]//ds-response-message/div/div")
    private WebElement subtituloSinRegistroNomina;

    @FindBy(xpath = "//tr[not(contains(@class,'details-row'))]//td[1]")
    private List<WebElement> fechaNominas;

    @FindBy(xpath = "//tr//p[contains(normalize-space(),'Enviada con rechazos')]/ancestor::td//svg-icon")
    private WebElement tooltipEstadoEnviadaConRechazos;

    @FindBy(xpath = "//ds-callout[@variant='default']//svg-icon/div")
    private WebElement iconHorario;

    @FindBy(xpath = "//ds-callout//h6")
    private WebElement lblHorarioFuncionamiento;

    @FindBy(xpath = "//ds-callout[@variant='default']//p")
    private WebElement lblHorarioServicio;

    @FindBy(xpath = "//p[@class='white']")
    private WebElement lblTextoTooltip;

    @FindBy(xpath = "//tr//span[contains(normalize-space(),'Descargar')]/ancestor::td//ds-droplist//ds-button")
    private List<WebElement> menuAccionesDescargar;

    @FindBy(xpath = "(//button[@class='btn btn-iconButton ng-star-inserted'])[1]")
    private WebElement tableTimeline;

    @FindBy(xpath = "(//h6[contains(text(),' Firma ')])[1]")
    private WebElement firmaNominaTimeline;

    @FindBy(xpath = "//span[text()='Tipo']/../child::div//li")
    private List<WebElement> opcionesFiltroTipo;

    @FindBy(xpath = "//span[text()='Estado']/../child::div//li")
    private List<WebElement> opcionesFiltroEstado;

    @FindBy(xpath = "//button[contains(.,'Aplicar filtros')]")
    private WebElement btnAplicarFiltro;

    @FindBy(xpath = "//button[contains(.,'Limpiar filtros')]")
    private WebElement btnLimpiarFiltro;

    @FindBy(xpath = "//div[contains(@class,'desktop-view')]//ds-response-message")
    private WebElement lblNoTienesResultados;

    @FindBy(xpath = "//div[contains(@class,'desktop-view')]//ds-response-message/..")
    private WebElement contenedorLblNoTienesResultados;

    @FindBy(xpath = "//ds-response-message/div/h5")
    private WebElement tituloModal;

    @FindBy(xpath = "//ds-response-message/div/div")
    private WebElement subtituloModal;

    @FindBy(xpath = "//div[contains(@class,'subheading')]")
    private WebElement textoValoresModal;

    @FindBy(xpath = "//span[text()='¡listo! Anulaste la nómina.']")
    private WebElement msjAnulasteNomina;

    @FindBy(xpath = "//button[@class='close-button']")
    private WebElement btnCerrarModal;

    @FindBy(xpath = "//span[normalize-space()='Fecha']/following-sibling::svg-icon")
    private WebElement btnOrdenFecha;

    @FindBy(xpath = "//span[text()='Exportar']/..")
    private WebElement btnExportar;

    @FindBy(xpath = "//span[text()='Estado']/../child::div//li")
    private List<WebElement> opcionesExportar;

    @FindBy(xpath = "//p[.='Filas por página']/following-sibling::ds-dropdown")
    private WebElement ddlPaginacion;

    @FindBy(xpath = "//tr[contains(@class,'table-content ')]")
    private List<WebElement> listaMovimientos;

    @FindBy(xpath = "//td[contains(.,'Rechazado')]/preceding-sibling::td[contains(.,'-')]")
    private List<WebElement> listaRutEstadoRechazado;

    @FindBy(xpath = "//td[contains(.,'Rechazado')]/preceding-sibling::td[contains(.,'CLP')]")
    private List<WebElement> listaMontoEstadoRechazado;

    @FindBy(xpath = "//td[contains(.,'En proceso')]/preceding-sibling::td[contains(.,'-')]")
    private List<WebElement> listaRutEstadoEnProceso;

    @FindBy(xpath = "//td[contains(.,'En proceso')]/preceding-sibling::td[contains(.,'CLP')]")
    private List<WebElement> listaMontoEstadoEnProceso;

    @FindBy(xpath = "//td[contains(.,'Pendiente')]/preceding-sibling::td[contains(.,'-')]")
    private List<WebElement> listaRutEstadoPendiente;

    @FindBy(xpath = "//td[contains(.,'Pendiente')]/preceding-sibling::td[contains(.,'CLP')]")
    private List<WebElement> listaMontoEstadoPendiente;

    @FindBy(xpath = "//td[contains(.,'Abonado')]/preceding-sibling::td[contains(.,'-')]")
    private List<WebElement> listaRutEstadoAbonado;

    @FindBy(xpath = "//td[contains(.,'Abonado')]/preceding-sibling::td[contains(.,'CLP')]")
    private List<WebElement> listaMontoEstadoAbonado;

    @FindBy(xpath = "//td[contains(.,'Reversada')]/preceding-sibling::td[contains(.,'-')]")
    private List<WebElement> listaRutEstadoReservada;

    @FindBy(xpath = "//td[contains(.,'Reversada')]/preceding-sibling::td[contains(.,'CLP')]")
    private List<WebElement> listaMontoEstadoReservada;

    @FindBy(xpath = "//button[normalize-space(.)='Siguiente' and not(contains(@class,'is-disabled'))]")
    private WebElement btnSiguientePaginador;

    @FindBy(xpath = "//button[normalize-space(.)='Anterior' and not(contains(@class,'is-disabled'))]")
    private WebElement btnAnteriorPaginador;

    @FindBy(xpath = "//button[normalize-space(.)='Última' and not(contains(@class,'is-disabled'))]")
    private WebElement btnUltimaPagina;

    @FindBy(xpath = "//button[normalize-space(.)='Primera' and not(contains(@class,'is-disabled'))]")
    private WebElement btnPrimeraPagina;

    @FindBy(xpath = "//ds-button[contains(@class,'active')]//span")
    private WebElement numPaginaActivo;

    @FindBy(xpath = "//span[text()='Anterior']/ancestor::button[contains(@class,'is-disabled')]")
    private WebElement btnAnteriorDeshabilitado;

    @FindBy(xpath = "//span[text()='Primera']/ancestor::button[contains(@class,'is-disabled')]")
    private WebElement btnPrimeraDeshabilitado;

    @FindBy(xpath = "//span[text()='Siguiente']/ancestor::button[contains(@class,'is-disabled')]")
    private WebElement btnSiguienteDeshabilitado;

    @FindBy(xpath = "//span[text()='Última']/ancestor::button[contains(@class,'is-disabled')]")
    private WebElement btnUltimaDeshabilitado;

    public void validarPestanias(String pestanas) {
        assertElementDisplayed(titulo);
        assertElementTextEquals(titulo, "Nóminas en línea");
        for (String pestana : pestanas.split(",")) {
            switch (pestana.trim().toLowerCase()) {
                case "consultar" ->
                        assertElementDisplayed(tabConsultar);
                case "firmar" ->
                        assertElementDisplayed(tabFirmar);
                case "liberar" ->
                        assertElementDisplayed(tabLiberar);
                default ->
                        failTest("Pestaña no soportada: " + pestana);
            }
        }
    }

    public void validarPantallaConsultarNominas() {
        assertElementsDisplayed(titulo, tabConsultar);
        assertElementsListDisplayed(listaCeldas);
        assertElementTextEquals(titulo, "Nóminas en línea");
    }

    public void validarPantallaConsultarNominasApoderado() {
        assertElementsDisplayed(titulo, tabConsultar, tabFirmar, tabLiberar);
        assertElementTextEquals(titulo, "Nóminas en línea");
    }

    public void validarPantallaConsultarNominasDelegado() {
        assertElementsDisplayed(titulo, tabConsultar, tabFirmar);
        assertElementsNotDisplayed(tabLiberar);
        assertElementTextEquals(titulo, "Nóminas en línea");
    }

    public void validarPestanaPantalla(String pestana) {
        assertTagNormalizeSpaceDisplayed("span", pestana);
    }

    public void validarBtnRegistrarNomina() {
        assertElementDisplayed(btnRegistrarNominasEnLinea);
    }

    public void seleccionoMasDetalleNomina() {
        assertElementDisplayed(btnMasDetalleLista.getFirst());
        clickJs(btnMasDetalleLista.getFirst());
    }

    public void visualizoDetalleNomina() {
        assertElementsDisplayed(ttlDatosNomina, ttlDatosOrigen, ttlInfoAdicional, ttlResumenRegistros);
    }

    public void presionarBtnDetalleRegistros() {
        click(btnDetalleRegistros);
    }

    public void visualizarBtnesAnularNominasParaFirmar() {
        assertListNotEmpty(listaBtnAnularNominar);
        logInfo("Se visualizan " + listaBtnAnularNominar.size() +
                " nominas para firmar con boton anular");
    }

    public void presionarPrimerBtnAnularEnLista() {
        homePage.cerrarMenuLateral();
        assertListNotEmpty(listaBtnAnularNominar);
        scrollCenterElement(listaBtnAnularNominar.getFirst());
        click(listaBtnAnularNominar.getFirst());
    }

    public void visualizoRegistrosDeNomina() {
        assertElementsDisplayed(ttlDetalleRegistros, lblNombreNomina);
        scrollDownElement(ttlDetalleRegistros);
        assertElementsDisplayed(headerRegistrosDeNominas, registrosDeNomina.getFirst());
    }

    public void seleccionoPestania(String pestania) {
        clickTagNormalizeSpace("span", pestania);
    }

    public void seleccionoPrimerRegistroFirmas() {
        assertElementDisplayed(chkRegistrosFirmar.getFirst());
        clickJs(chkRegistrosFirmar.getFirst());
    }

    public void seleccionarPrimerRevisarRegistroEstadoRechazado() {
        assertListNotEmpty(listaBtnRevisarRegistros, "No se visualizan nominas rechazadas");
        clickJs(listaBtnRevisarRegistros.getFirst());
        espera(Duration.ofSeconds(2));
    }

    public void seleccionarDetalleRegistroEstado(String estado, String boton) {
        clickButtonInRow(estado, boton);
    }

    public void seleccionarDetallePrimerRegistroNomina(String estado) {
        assertTagNormalizeSpaceDisplayed("ds-status", estado);
        clickTagNormalizeSpace("//ds-button", estado);
    }

    public void seleccionarDetallePrimerRegistroNominaRechazado() {
        click(listaDetalleRegistrosRechazado.getFirst());
    }

    public void validarDetalleNoVacio() {
        assertElementDisplayed(campoDetalle);
        assertElementTextNotEmpty(campoDetalle);
    }

    public void seleccionarSiguientePaginador() {
        scrollDownElement(btnSiguientePaginador);
        click(btnSiguientePaginador);
    }

    public void seleccionarAnteriorPaginador() {
        scrollDownElement(btnAnteriorPaginador);
        click(btnAnteriorPaginador);
    }

    public void seleccionarUltimaPagina() {
        scrollDownElement(btnUltimaPagina);
        clickJs(btnUltimaPagina);
        assertElementsDisplayed(btnSiguienteDeshabilitado, btnUltimaDeshabilitado);
    }

    public void seleccionarPrimeraPagina() {
        scrollDownElement(btnPrimeraPagina);
        clickJs(btnPrimeraPagina);
        assertElementsDisplayed(btnAnteriorDeshabilitado, btnPrimeraDeshabilitado);
    }

    public void seleccionarNumeroPagina(String numeroPagina) {
        clickTagNormalizeSpace("button",numeroPagina);
        assertElementTextEquals(numPaginaActivo,numeroPagina);
    }

    public void ingresarBusqueda(String busqueda) {
        write(inputBusqueda, busqueda);
        espera(Duration.ofSeconds(2));
    }

    public void validarResultadoBusqueda(String valor) {
        assertSearchValueOnElementList(listaCeldas, valor);
    }

    public void validarResultadoFiltroTipo(String resultadoEsperado) {
        assertAllElementsTextEquals(listaCeldasTipo, resultadoEsperado.toLowerCase());
    }

    public void validarBusquedaSinResultados(String mensaje, String valor) {
        assertElementDisplayed(tituloSinResultados);
        assertElementTextEquals(tituloSinResultados, appendQuotedValue(mensaje, valor));
        assertElementDisplayed(subtituloSinResultados);
    }

    public void validarNroDeCuenta(String cuenta) {
        assertElementDisplayed(campoNroCuenta);
        assertElementTextEquals(campoNroCuenta, cuenta,
                "El numero de cuenta no coincide con el ingresado");
    }

    public void seleccionarFiltro(String filtro) {
        switch (filtro.toLowerCase()) {
            case "tipo" -> {
                assertElementDisplayed(filtroTipo);
                scrollCenterElement(filtroTipo);
                espera(Duration.ofSeconds(1));
                clickJs(filtroTipo);
            }
            case "estado" -> {
                assertElementDisplayed(filtroEstado);
                scrollCenterElement(filtroEstado);
                espera(Duration.ofSeconds(1));
                clickJs(filtroEstado);
            }
            default -> failTest("El filtro a seleccionar no es válido: " + filtro);
        }
    }

    public void seleccionarOpcionFiltro(String opcion) {
        espera(Duration.ofSeconds(1));
        clickTagNormalizeSpace("label", opcion);
    }

    public void presionarBtnAplicarFiltros() {
        click(btnAplicarFiltro);
    }

    public void validarResultadoFiltroEstado(String estado) {
        assertAllElementsTextEquals(listaCeldasEstado, estado);
    }

    public void visualizoPantallaConsultarSinNominas() {
        assertElementDisplayed(iconoSinRegistroNomina);
        assertElementTextEquals(tituloSinRegistroNomina,
                "Aún no tienes nóminas en línea registradas");
        assertElementTextEquals(subtituloSinRegistroNomina,
                "Cuando registres una nómina, aparecerá en esta sección");
    }

    public void validarFechasOrdenadasAscendente() {
        assertListNotEmpty(fechaNominas);
        assertDateListSortedWithPattern(true, fechaNominas, "dd-MM-uuuu");
    }

    public void validarFechasOrdenadasDescendente() {
        assertListNotEmpty(fechaNominas);
        assertDateListSortedWithPattern(false, fechaNominas, "dd-MM-uuuu");
    }

    public void validoTooltipEstadoEnviadaConRechazos(String msjInformativo) {
        assertTooltipText(tooltipEstadoEnviadaConRechazos, lblTextoTooltip, msjInformativo);
    }

    public void visualizoCalloutHorarioFuncionamiento() {
        assertElementDisplayed(iconHorario);
        assertElementTextEquals(lblHorarioFuncionamiento,
                "Hora de funcionamiento");
        assertElementTextEquals(lblHorarioServicio,
                "Este servicio funciona las 24 horas del día");
    }

    public void abrirMenuAccionesPrimeraNomina() {
        clickJs(menuAccionesDescargar.getFirst());
    }

    public void seleccionarOpcionMenuNomina(String opcion) {
        clickTagNormalizeSpace("li", opcion);
        espera(Duration.ofSeconds(2));
    }

    public void validoDescargaArchivo() {
        assertRecentFileDownloaded(getCurrentDateFormatted("dd-MM-yyyy"), ".csv");
    }

    public void seleccionarFechasEnCalendario(String fechaDesde, String fechaHasta) {
        clickJs(btnAbrirCalendario);

        selectCalendarMonth(droplistMeses, fechaDesde);
        selectCalendarYear(droplistAnios, fechaDesde);
        clickCalendarDay("td", fechaDesde);

        selectCalendarMonth(droplistMeses, fechaHasta);
        selectCalendarYear(droplistAnios, fechaHasta);
        clickCalendarDay("td", fechaHasta);

        espera(Duration.ofSeconds(2));
    }

    public void seleccionarFechasMesActualEnCalendario() {
        LocalDate hoy = LocalDate.now();
        String fechaDesde = hoy.withDayOfMonth(1)
                .format(DateTimeFormatter.ofPattern("dd MM uuuu"));
        String fechaHasta = hoy
                .format(DateTimeFormatter.ofPattern("dd MM uuuu"));
        seleccionarFechasEnCalendario(
                fechaDesde,
                fechaHasta
        );
    }

    public void validoResultadosDesdePrimerDiaMes() {
        assertDatesAfter(fechaNominas, LocalDate.now().withDayOfMonth(1), "dd-MM-uuuu");
    }

    public void validarResultadosEnRangoFechas(String fechaDesde, String fechaHasta) {
        assertDatesBetween(fechaNominas, fechaDesde, fechaHasta, "dd-MM-uuuu");
    }

    public void validarFirmaEnTimeline() {
        if (!isVisible(tableTimeline, 15)) {
            failTest("No se encontró objeto: " + tableTimeline);
        } else {
            clickJs(tableTimeline);
        }
        if (!isVisible(firmaNominaTimeline, 15)) {
            failTest("No se encontró objeto: " + firmaNominaTimeline);
        }
    }

    public void validoDespliegueModalAnulacion() {
        assertElementTextEquals(tituloModal, "¿Quieres anular esta nómina?");
        assertTrue(waitElementDisplayed(subtituloModal), "No se visualiza un subtitulo");
    }

    public void seleccionarBotonModal(String boton) {
        storedString = getSplitValue(getText(textoValoresModal),"-", 0);
        System.out.println("Nombre nomina a anular: " + storedString);
        clickJsTagNormalizeSpace("button", boton);
        if (boton.equals("Si, la quiero anular")) {
            assertElementDisplayed(msjAnulasteNomina);
        }
    }

    public void validarNominaAnulada() {
        storedString = "Prueba automatizada e26641ca";
        ingresarBusqueda(storedString);
        espera(Duration.ofSeconds(2));
        assertListNotEmpty(listaCeldasNombreNomina);
        System.out.println(getTextOnHover(listaCeldasNombreNomina.getFirst(),tooltipNombreNomina));
        assertTextOnHover(listaCeldasNombreNomina.getFirst(),tooltipNombreNomina, storedString);
        assertElementTextEquals(listaCeldasEstado.getFirst(),"Anulada");
    }


    public void seleccionarOrdenFechaAscendente() {
        assertElementDisplayed(btnOrdenFecha);
        clickUntilAttributeValue(btnOrdenFecha,
                "iconname",
                "expand-less"
        );
        espera(Duration.ofSeconds(2));
    }

    public void seleccionarOrdenFechaDescendente() {
        clickUntilAttributeValue(btnOrdenFecha,
                "iconname",
                "expand-more"
        );
        espera(Duration.ofSeconds(2));
    }

    public void validarOrdenFilaFiltro(String filtro) {
        List<WebElement> list;
        switch (filtro.toLowerCase()) {
            case "tipo" -> list = opcionesFiltroTipo;
            case "estado" -> list = opcionesFiltroEstado;
            default -> throw new AssertionError(
                    "Filtro no soportado: " + filtro);
        }

        assertElementsDisplayedVertically(list,
                "Las opciones del filtro '" + filtro
                        + "' no están desplegadas una debajo de otra.");
    }

    public void validarBtnsFiltroDesplegado() {
        assertElementsDisplayed(btnLimpiarFiltro, btnAplicarFiltro);
    }

    public void validarEspaciadoContenedorMsg() {
        assertTrue(waitElementIsVisible(lblNoTienesResultados),
                "No se visualiza mensaje 'No se encontraron resultados para...'");
        assertElementTextContains(lblNoTienesResultados, "No se encontraron resultados");
        assertElementCssValueContains(contenedorLblNoTienesResultados,
                "padding-top", "24px");
    }

    public void exportarPorEstado(String estado) {
        click(btnExportar);
        seleccionarOpcionMenuNomina(estado);
    }

    public void obtenerRutMontoEnDetalleRegistroPorEstado(String estado) {
        assertElementDisplayed(btnExportar);
        switch (estado.toLowerCase()) {
            case "rechazado" -> {
                storedListString.addAll(getTexts(listaRutEstadoRechazado));
                storedListString.addAll(getTexts(listaMontoEstadoRechazado));
            }
            case "en proceso" -> {
                storedListString.addAll(getTexts(listaRutEstadoEnProceso));
                storedListString.addAll(getTexts(listaMontoEstadoEnProceso));
            }
            case "pendiente" -> {
                storedListString.addAll(getTexts(listaRutEstadoPendiente));
                storedListString.addAll(getTexts(listaMontoEstadoPendiente));
            }
            case "abonado" -> {
                storedListString.addAll(getTexts(listaRutEstadoAbonado));
                storedListString.addAll(getTexts(listaMontoEstadoAbonado));
            }
            case "reversada" -> {
                storedListString.addAll(getTexts(listaRutEstadoReservada));
                storedListString.addAll(getTexts(listaMontoEstadoReservada));
            }
            default -> failTest("Estado en detalle de registro no soportado: " + estado);
        }
    }

    public void validarCsvContengaTxt() {
        for (String value : storedListString) {
            assertCsvContainsText(value);
        }
    }

    public void validarCsvVacio() {
        assertCsvNotContainsText("202");
        assertCsvNotContainsText("CLP");
        assertCsvNotContainsText("-");
        assertCsvNotContainsText(".");
    }

    public void cambiarVisualizacionRegistros(String cantidad) {
        assertElementDisplayed(ddlPaginacion);
        scrollDownElement(ddlPaginacion);
        click(ddlPaginacion);
        espera(Duration.ofSeconds(2));
        clickTagNormalizeSpace("li",cantidad);
    }

    public void validarCantidadRegistros(String cantidadEsperada) {
        assertElementsListDisplayed(listaMovimientos);
        scrollDownElement(listaMovimientos.getLast());
        assertIntEquals(getInt(cantidadEsperada), listaMovimientos.size());
        scrollDownActions(5);
    }

    public void visualizoPantallaSinNominas(String solapa) {
        String[] mensajes = switch (solapa.toLowerCase()) {
            case "consultar" -> new String[]{
                    "Aún no tienes nóminas en línea registradas",
                    "Cuando registres una nómina, aparecerá en esta sección"
            };
            case "firmar" -> new String[]{
                    "No tienes nóminas pendientes para firmar",
                    "Las nóminas pendientes de firma se verán reflejadas aquí."
            };
            case "liberar" -> new String[]{
                    "No tienes nóminas pendientes para liberar",
                    "Las nóminas pendientes de liberación se verán reflejadas aquí."
            };
            default -> throw new IllegalArgumentException(
                    "Solapa no válida: " + solapa
            );
        };

        assertElementDisplayed(iconoSinRegistroNomina);
        assertElementTextEquals(tituloSinRegistroNomina, mensajes[0]);
        assertElementTextEquals(subtituloSinRegistroNomina, mensajes[1]);
    }

}