package pages.biceInversiones.fondosMutuos;

import core.BasePage;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;

import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

public class InvertirRescatarPage extends BasePage {

    @FindAll({
            @FindBy(xpath = "(//span[text()='Invertir más']/ancestor::button[not(contains(@class,'is-disabled'))])"),
            @FindBy(xpath = "(//ds-button[@label='Invertir' and not(contains(@class,'disabled-btn'))]//button)")
    })
    private WebElement btnInvertirPrimerFondo;

    @FindBy(xpath = "//ds-button[contains(@label, 'Invertir')]//button[contains(@class, 'is-disabled')]")
    private WebElement btnInvertirDeshabilitado;

    @FindBy(xpath = "//div[not(contains(text(),'Sobregiro'))]/following-sibling::div[@class=\"balance-container-subtitle-value\"]")
    private WebElement valorTotalDisponible;

    @FindBy(id = "Monto a invertir-field")
    private WebElement inputMontoInvertir;

    @FindBy(xpath = "//span[text()='Continuar']/ancestor::button")
    private WebElement btnContinuar;

    @FindBy(xpath = "//label[contains(text(),'Clave internet')]/..//input")
    private WebElement inputClaveInternet;

    @FindBy(xpath = "//span[text()='Confirmar']/ancestor::button[not(contains(@class,\"is-disabled\"))]")
    private WebElement btnConfirmar;

    @FindBy(xpath = "//ds-dropdown[@label=\"Elige una cuenta de inversión\"]")
    private WebElement dropdownEligeCtaInversion;

    @FindBy(xpath = "//h5[text()='La inversión está en proceso' and not(ancestor::ds-printer)]")
    private WebElement mensajeListoInvertiste;

    @FindBy(xpath = "//h2[@class=\"error__title\"]")
    private WebElement pagError;

    @FindBy(xpath = "//p[text()='Invertir y rescatar fondos mutuos']")
    private WebElement ttlInvertirRescatar;

    @FindBy(xpath = "//div[contains(text(),'Volver a intentar')]")
    private WebElement btnVolverIntentar;

    @FindBy(xpath = "//span[@title=\"Fondos en los que inviertes\"]")
    private WebElement ttlFondosInviertes;

    @FindBy(xpath = "ds-loader")
    private WebElement loader;

    @FindBy(xpath = "//span[text()='Rescatar']/ancestor::button")
    private List<WebElement> listaBtnRescatar;

    @FindBy(xpath = "//div[@class=\"text-monto\"]")
    private List<WebElement> listaMontos;

    @FindBy(xpath = "//div[@class=\"ffmm-nombre__main\"]")
    private List<WebElement> listaNombres;

    @FindBy(xpath = "//div[text()='Elige una cuenta']/ancestor::ds-dropdown")
    private WebElement ddlEligeCuenta;

    @FindBy(xpath = "//div[text()='Elige la serie']/ancestor::ds-dropdown")
    private WebElement ddlEligeSerieRescate;

    @FindBy(xpath = "//div[text()='Serie del fondo:']/following-sibling::div")
    private WebElement valorTipoSerieRescate;

    @FindBy(xpath = "//div[text()='¿Desde dónde?']")
    private WebElement ttlCuentaOrigen;

    @FindBy(xpath = "//div[@class='balance-container-title-name']")
    private WebElement titleTipoCuenta;

    @FindBy(xpath = "//ds-dropdown[@label=\"Elige una cuenta\"]")
    private WebElement dropdownCtaOrigenInversion;

    @FindBy(xpath = "//ds-dropdown[@toplabel='Serie de tu inversión']")
    private WebElement selectSerieInversion;

    @FindBy(xpath = "//ds-dropdown[@label='Elige una serie']//div[@class=\"ds-selector selected\"]")
    private WebElement dropdownEligeUnaSerie;

    @FindBy(xpath = "//p[@class='series']")
    private WebElement valorSerieInversion;

    @FindBy(xpath = "//ds-dropdown[@label=\"Tipo de rescate\"]")
    private WebElement ddlTipoRescate;

    @FindBy(xpath = "//ds-radiobutton//input[@id='payments-D4']/following-sibling::span[@class=\"custom-radio\"]")
    private WebElement rbEnviarBiceOCaja;

    @FindBy(xpath = "//ds-radiobutton//input[@id='payments-TR']/following-sibling::span[@class=\"custom-radio\"]")
    private WebElement rbReInvertirFFMM;

    @FindBy(xpath = "//ds-checkbox")
    private WebElement cbkAceptoReinvertir;

    @FindBy(xpath = "//p[@class=\"info-mlt__desc\"]")
    private WebElement txtInfoMlt;

    @FindBy(xpath = "//input[@value='Fondos en los que invierto']/following-sibling::span[@class='custom-radio']")
    private WebElement rbFondosQueInvierto;

    @FindBy(xpath = "//input[@value='Otro fondo']/following-sibling::span[@class='custom-radio']")
    private WebElement rbOtroFondo;

    @FindBy(xpath = "//div[text()='Elige el Fondo']/ancestor::ds-dropdown[@type=\"filter-list\"]")
    private WebElement ddlEligeFondo;

    @FindBy(xpath = "(//ul[contains(@class,\"options\")]//span)[1]")
    private WebElement btnPrimeraOpcionEligeFondoSerie;

    @FindBy(xpath = "//ds-dropdown[@label=\"Elige el fondo\"]")
    private WebElement dropdownEligeFondo;

    @FindBy(xpath = "//span[text()='¿Dónde vas a recibir el rescate?']/../..//ds-dropdown[@label='Elige la serie']")
    private WebElement dropdownEligeSerie;

    @FindBy(xpath = "//ds-dropdown[@label=\"Elige una opción\"]")
    private WebElement ddlRecibirRescate;

    @FindBy(xpath = "//input[contains(@id,'Monto')]")
    private WebElement inputMontoRescatar;

    @FindBy(xpath = "//span[text()='Continuar']/ancestor::button")
    private WebElement btnContinuarRescate;

    @FindBy(xpath = "//span[text()='Continuar']/ancestor::button[contains(@class,'is-disabled')]")
    private WebElement btnContinuarRescateDesactivado;

    @FindBy(xpath = "//input[contains(@id,'Clave internet')]")
    private WebElement inputClaveInternetRescatar;

    @FindBy(xpath = "//h5[text()='Estamos procesando el rescate' and not(ancestor::ds-printer)]")
    private WebElement msjProcesandoRescate;

    @FindBy(xpath = "//div[contains(@class,'error')]/div")
    private WebElement msjErrorMonto;

    @FindBy(xpath = "//h2[@class=\"error__title\"]")
    private WebElement msjErrorRescate;

    @FindBy(xpath = "//h5[text()='Aún no tienes habilitada la sección de aporte y rescate de Fondos Mutuos.']")
    private WebElement ttlCuentaNoHabilitadaFFMM;

    @FindBy(xpath = "//span[@title=\"Fondos en los que inviertes\"]")
    private WebElement tabFondosQueInvierto;

    @FindBy(xpath = "//span[@title=\"Otros fondos para invertir\"]")
    private WebElement tabOtroFondos;

    @FindBy(id = "searchInput")
    private WebElement inputBuscarFondoMutuo;

    @FindBy(xpath = "//p[@class=\"series\"]")
    private WebElement txtSeries;

    @FindBy(xpath = "//div[@class=\"ds-selector selected\"]")
    private WebElement selectorFilasPag;

    @FindBy(xpath = "(//div[@class=\"ellipsis-container directionRow\"])[last()]")
    private WebElement opcionMaxFilas;

    @FindBy(xpath = "//td[5]/ds-button[1]")
    private List<WebElement> listaBtnInvertirMas;

    @FindBy(xpath = "//svg-icon[@class='btn-icon']")
    private List<WebElement> listaChevronDetalleFondo;

    @FindBy(xpath = "//h6[@class='semibold']")
    private WebElement tituloDetalleFondo;

    @FindBy(xpath = "//span[contains(text(),'Valor cuota')]")
    private WebElement txtValorCuota;

    @FindBy(xpath = "//span[contains(text(),'Rentabilidad del fondo')]")
    private WebElement txtRentabilidadDelFondo;

    @FindBy(xpath = "//span[contains(text(),'Costos y condiciones')]")
    private WebElement txtCostosYCondiciones;

    @FindBy(xpath = "//ds-button[@class='pr-24 ng-star-inserted']/button[@type='button']/span[contains(text(),'Rescatar')]")
    private WebElement btnRescatarEnDetalle;

    @FindBy(xpath = "//ds-button[@class='ng-star-inserted']/button[@type='button']/span[contains(text(),'Invertir más')]")
    private WebElement btnInvertirMasEnDetalle;

    @FindBy(xpath = "//button[@class='close-button']")
    private WebElement btnCerrarDetalle;

    @FindBy(xpath = "//ds-button[@label='Invertir']")
    private List<WebElement> listaBtnInvertir;

    @FindBy(xpath = "//ds-button[@class='ng-star-inserted']/button[@type='button']/span[contains(text(),'Invertir')]")
    private WebElement btnInvertirEnDetalle;

    @FindBy(xpath = "//span[contains(text(),'Nivel de riesgo')]")
    private WebElement filtroNivelDeRiesgo;

    @FindBy(xpath = "//label[@title='Riesgo alto']")
    private WebElement filtroRiesgoAlto;

    @FindBy(xpath = "//div[contains(text(),' Aplicar filtros ')]")
    private WebElement btnAplicarFiltro;

    @FindBy(xpath = "//span[contains(text(),'Copiar datos')]")
    private WebElement btnCopiarDatos;

    @FindBy(xpath = "//div[contains(text(),'La clave es incorrecta')]")
    private WebElement txtClaveIncorrecta;

    @FindBy(xpath = "//ds-dropdown[@label='Elige el fondo']")
    private WebElement dropDownEligeFondo;

    @FindBy(xpath = "//span[contains(text(),'Serie del fondo:')]")
    private WebElement txtSerieDelFondo;

    @FindBy(xpath = "//div[@class='selector-mmff__selected-mmff--one-serie d-flex justify-content-between ng-star-inserted']/span[2]")
    private WebElement txtValorSerieDelFondo;

    @FindBy(xpath = "//ds-voucher/ds-response-message/div/h5[contains(text(),'Estamos procesando el rescate')]")
    private WebElement txtEstamosProcesandoRescate;

    @FindBy(xpath = "//ds-voucher/div/div/ds-callout/div/div/p[contains(text(),'El rescate')]")
    private WebElement txtElRescateSeraEfectivo;

    @FindBy(xpath = "//ds-voucher/div/div/p[@class='paragraph text-center voucher-date']")
    private WebElement txtFechaRescate;

    @FindBy(xpath = "//span[contains(text(),'Ir a fondos mutuos')]")
    private WebElement btnIrAFondosMutuos;

    @FindBy(xpath = "//span[contains(text(),'Descargar ficha del fondo')]")
    private WebElement btnDescargarFicha;

    @FindBy(xpath = "//button[contains(text(),' Revisar detalle del fondo ')]")
    private WebElement btnRevisarDetalleDelFondo;

    @FindBy(xpath = "//p[contains(text(),'elige otra serie.')]")
    private WebElement txtSerieNoDisponible;

    @FindBy(xpath = "//div[contains(text(),'Monto supera el disponible en cuenta')]")
    private WebElement txtMontoSuperaDisponible;

    @FindBy(xpath = "//span[contains(normalize-space(.), 'Copiaste los datos')]")
    private WebElement txtCopiasLosDatos;


    public void validarPantallaInvertirRescatar() {
        assertElementsDisplayed(tabFondosQueInvierto,tabOtroFondos);
    }

    public void seleccionarTabInvertir(String tab) {
        clickByTitle(tab);
    }

    public void seleccionarMaximoFilas() {
        click(selectorFilasPag);
        click(opcionMaxFilas);
        scrollToTop();
    }

    public void seleccionarPrimerFondoInvertir() {
        assertElementsDisplayed(btnInvertirPrimerFondo);
        click(btnInvertirPrimerFondo);
    }

    public void seleccionarFondoInvertir(String fondoMutuo, String btnInventir) {
        clickDynamicDinamicTextDsButton(fondoMutuo, btnInventir);
    }

    public void seleccionarTipoCuentaInvertir(String tipoCuenta) {
        waitElementIsVisible(ttlCuentaOrigen);
        if (waitElementDisplayed(dropdownCtaOrigenInversion)) {
            click(dropdownCtaOrigenInversion);
            clickByTextContains(tipoCuenta);
        } else {
            assertElementTextEquals(titleTipoCuenta, tipoCuenta);
        }
    }

    public void seleccionarTipoSerieInvertir(String tipoSerie) {
        if (waitElementDisplayed(selectSerieInversion)) {
            click(selectSerieInversion);
            clickByTextContains(tipoSerie);
        } else {
            assertElementTextEquals(valorSerieInversion, tipoSerie);
        }
    }

    public void ingresarMontoInvertir(String montoInvertir) {
        write(inputMontoInvertir, montoInvertir);
    }

    public void ingresarMontoSuperiorAlDisponible() {
        long monto = Long.parseLong(valorTotalDisponible.getText().replaceAll("[^0-9]", ""));
        write(inputMontoInvertir, String.valueOf(monto + 1));
    }

    public void seleccionarCuentaInversion(String cuentaInversion) {
        click(dropdownEligeCtaInversion);
        clickByTextContains(cuentaInversion);
    }

    public void presionarBtnContinuarInvertir() {
        scrollCenterElement(btnContinuar);
        click(btnContinuar);
    }


    public void validarDocumentoDescarga(String documento) {
        Set<String> ventanasAntes = driver.getWindowHandles();
        clickButtonByText(documento);
        waitForAndSwitchToNewWindow(ventanasAntes, 8);
    }

    public void ingresarClaveInternet(String clave) {
        write(inputClaveInternet, clave);
        scrollToTop();
    }

    public void presionarBtnConfirmar() {
        scrollCenterElement(btnConfirmar);
        click(btnConfirmar);
    }

    public void validarInversionLista() {
        scrollToTop();
        assertElementsDisplayed(mensajeListoInvertiste);
    }

    public void seleccionarPrimerFondoMutuoRescatar() {
        click(listaBtnRescatar.getFirst());
    }

    public void seleccionarFondoRescatar(String fondoMutuo) {
        clickDynamicDinamicTextDsButton(fondoMutuo, "Rescatar");
    }

    public void seleccionarTipoSerieRescatar(String tipoSerie) {
        if (!valorTipoSerieRescate.getText().toLowerCase().contains(
                tipoSerie.toLowerCase().replace("serie", "").trim())) {
            click(ddlEligeSerieRescate);
            clickTagNormalizeSpace("span",tipoSerie);
        }
    }

    public void seleccionartipoRescate(String tipoRescate) {
        waitElementIsVisible(ddlTipoRescate);
        waitElementDisplayed(ddlRecibirRescate);
        click(ddlTipoRescate);
        clickByTextContains(tipoRescate);
    }

    public void ingresarMontoRescate(String montoRescatar) {
        write(inputMontoRescatar, montoRescatar);
    }

    public void seleccionarOpcionQueHacerConRescate(String enviarRescate) {
        clickRadioByTextContains(enviarRescate);
    }

    public void seleccionarOpcionDondeRecibirRescate(String recibirRescate) {
        click(ddlRecibirRescate);
        clickByTextContains(recibirRescate);
    }

    public void seleccionarFondoDondeRecibirRescate(String fondo) {
        espera(Duration.ofSeconds(3));
        click(dropdownEligeFondo);
        clickByTextContains(fondo);
    }

    public void seleccionarSerieDondeRecibirRescate(String serie) {
        click(dropdownEligeSerie);
        clickByTextContains(serie);
    }

    public void seleccionarPrimerFondoDondeRecibirRescate() {
        espera(Duration.ofSeconds(3));
        click(dropdownEligeFondo);
        click(btnPrimeraOpcionEligeFondoSerie);
    }

    public void seleccionarPrimeraSerieDondeRecibirRescate(String serie) {
        click(dropdownEligeSerie);
        click(btnPrimeraOpcionEligeFondoSerie);
    }

    public void seleccionarCheckMandatoQueHacerConRescate() {
        click(cbkAceptoReinvertir);
    }

    public void validarMsjReinvertirWebSinBeneficioTributario() {
        click(rbReInvertirFFMM);
        waitElementIsVisible(txtInfoMlt);
    }

    public void noValidarMsjReinvertirWebSinBeneficioTributario() {
        click(rbEnviarBiceOCaja);
        assertElementsNotDisplayed(txtInfoMlt);
    }

    public void validarContinuarRescateConCasillaMarcada() {
        assertElementsDisplayed(btnContinuarRescate);
    }

    public void validarNoContinuarRescateConCasillaDesmarcada() {
        assertElementsDisplayed(btnContinuarRescateDesactivado);
    }


    public void presionarBtnContinuarRescate() {
        click(btnContinuarRescate);
    }

    public void ingresarClaveInternetRescate(String clave) {
        waitElementIsVisible(inputClaveInternetRescatar);
        scrollToTop();
        scrollCenterElement(inputClaveInternetRescatar);
        write(inputClaveInternetRescatar, clave);
    }

    public void validarIngresoRescarte() {
        scrollToTop();
        waitElementIsVisible(msjProcesandoRescate);
    }

    public void validarBtnInvertirDeshabilitado() {
        assertElementDisplayed(btnInvertirDeshabilitado);
    }

    public void validarMsjErrorMonto(String msjEsperado) {
        assertElementDisplayed(msjErrorMonto);
        assertElementTextEquals(msjErrorMonto, msjEsperado);
    }

    public void validarMsjCuentaNoHabilitadaFFMM() {
        assertElementDisplayed(ttlCuentaNoHabilitadaFFMM);
    }

    public void validarBotonesHabilitados(String boton) {

        Map<String, List> mapaBotones = Map.of(
                "Rescatar", listaBtnRescatar,
                "Invertir más", listaBtnInvertirMas,
                "Invertir", listaBtnInvertir
        );
        List<WebElement> listaSeleccionada = mapaBotones.get(boton.trim());

        assertElementsListNotDisplayed(listaSeleccionada);
        listaSeleccionada.forEach(this::assertElementDisplayed);

    }


    public void presionarPrimerChevronDetalleFondo() {
        assertElementsListDisplayed(listaChevronDetalleFondo);
        click(listaChevronDetalleFondo.getFirst());
    }

    public void validarDetalleFondo(String origen) {
        assertElementsDisplayed(tituloDetalleFondo);
        storedString = tituloDetalleFondo.getText();
        assertElementsDisplayed(txtValorCuota,txtRentabilidadDelFondo,txtCostosYCondiciones);

        List<WebElement> botonesAValidar = origen.trim().toLowerCase().contains("otros fondos")
                ? List.of(btnInvertirEnDetalle)
                : List.of(btnRescatarEnDetalle, btnInvertirMasEnDetalle);

        botonesAValidar.forEach(btn -> {
            assertElementsDisplayed(btn);
            waitElementIsEnabled(btn);
        });

    }


    public void presionarBtnCerrarDetalle() {
        assertElementsDisplayed(btnCerrarDetalle);
        click(btnCerrarDetalle);
    }

    public void seleccionarYAplicarFiltroRiesgoAlto() {
        click(filtroNivelDeRiesgo);
        assertElementsDisplayed(filtroRiesgoAlto);
        click(filtroRiesgoAlto);
        assertElementsDisplayed(btnAplicarFiltro);
        waitElementIsEnabled(btnAplicarFiltro);
        click(btnAplicarFiltro);
    }

    public void validarBotonNoExiste(String nombre) {
        assertElementsNotDisplayed(tabFondosQueInvierto);
    }

    public void validarFiltroVacio() {
        click(filtroNivelDeRiesgo);
        espera(Duration.ofSeconds(3));
    }


    public void validartxtCopiado() {
        click(btnCopiarDatos);
        assertElementsDisplayed(txtCopiasLosDatos);
    }

    public void validarTxtClaveIncorrecta(String textoEsperado) {
        assertElementsDisplayed(txtClaveIncorrecta);
        assertElementTextEquals(txtClaveIncorrecta, textoEsperado);
    }

    public void validarBtnContinuarRescateDeshabilitado() {
        assertElementsDisplayed(btnContinuarRescateDesactivado);
    }

    public void validarSerieDelFondoVisible() {
        assertElementsDisplayed(txtSerieDelFondo,txtValorSerieDelFondo);
    }

    public void validarPasoDosRescate(String monto, String fondoMutuo, String tipoCuenta) {
        assertElementDisplayedByTextNormalizeOrTag("span", "h5", monto);
        String fondoMutuoEsperado = fondoMutuo.trim().toLowerCase().startsWith("fondo mutuo ")
                ? fondoMutuo.trim()
                : "Fondo Mutuo " + fondoMutuo.trim();
        assertElementDisplayedByTextNormalizeTag("div", fondoMutuoEsperado);
        assertElementDisplayedByTextNormalizeTag("span",tipoCuenta);
    }

    public void validarComprobanteRescate(String texto) {
        assertElementTextEquals(txtEstamosProcesandoRescate, texto);
        assertElementsDisplayed(txtElRescateSeraEfectivo);
        validarFechaRescateActual();
        espera(Duration.ofSeconds(2));
    }

    public void validarFechaRescateActual() {
        assertElementsDisplayed(txtFechaRescate);

        String fechaRescate = cleanDateText(txtFechaRescate.getText().split(" - ")[0]);

        String fechaActual = cleanDateText(LocalDate.now()
                .format(DateTimeFormatter.ofPattern("d MMM yyyy", new Locale("es", "CL"))));

        assertTextNormalizeEquals(fechaRescate, fechaActual);

    }

    public void presionarRescatarEnDetalleFondo() {
        click(btnRescatarEnDetalle);
    }

    public void presionarBtnIrAFondosMutuosEnComprobante() {
        scrollCenterElement(btnIrAFondosMutuos);
        click(btnIrAFondosMutuos);
    }

    public void validoBtnDescargarFicha() {
        assertElementsDisplayed(btnDescargarFicha);
    }

    public void validarTituloNuevaPestanaAlDescargarFicha() {
        validateSavedData();

        String tituloDetalleEsperado = cleanPrefixesAtStart(storedString, "FICHA INFORMATIVA DEL", "FONDO MUTUO");

        Set<String> ventanasAntes = driver.getWindowHandles();

        click(btnDescargarFicha);

        waitForAndSwitchToNewWindow(ventanasAntes, 8);

        String tituloNuevaPestana = cleanPrefixesAtStart(getTabTitle(), "FICHA INFORMATIVA DEL", "FONDO MUTUO");

        assertTextNormalizeEquals(tituloNuevaPestana, tituloDetalleEsperado);
        printSuccess("Se valida titulo de la nueva pestaña contra tituloDetalleFondo.");

    }

    public void presionarRevisarDetalleFondo() {
        click(btnRevisarDetalleDelFondo);
    }

    public void validarDetalleFondoEnRescate() {
        assertElementsDisplayed(tituloDetalleFondo);
        storedString = tituloDetalleFondo.getText();
        assertElementsDisplayed(txtValorCuota,txtRentabilidadDelFondo,txtCostosYCondiciones);
    }

    public void validarMsjSerieNoDisponible(String textoEsperado) {
        assertElementsDisplayed(txtSerieNoDisponible);
        assertElementTextEquals(txtSerieNoDisponible, textoEsperado);
    }

    public void validarMsjMontoSuperaElDisponible(String textoEsperado) {
        assertElementsDisplayed(txtMontoSuperaDisponible);
        assertElementTextEquals(txtMontoSuperaDisponible, textoEsperado);
    }

    public void validarListaBtnInvertirHabilitados() {
        assertElementsListEnable(listaBtnInvertir);
    }

}
