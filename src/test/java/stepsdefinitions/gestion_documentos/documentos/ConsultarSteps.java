package stepsdefinitions.gestion_documentos.documentos;

import io.cucumber.java.en.And;
import pages.cuentas.lineaDeCredito.PagarPage;
import pages.gestion_documentos.documentos.ConsultarPage;

public class ConsultarSteps {

    ConsultarPage consultarPage = new ConsultarPage();

    @And("valido que la visualizacion de documentos cambie a {string} registros")
    public void validoCantidadRegistros(String linea) throws Exception {
        consultarPage.validarCantidadRegistros(linea);
    }

    @And("selecciono el filtro {string} en documentos")
    public void seleccionoFiltro(String filtro) throws Exception {
        consultarPage.seleccionoFiltro(filtro);
    }

    @And("valido mensaje de error {string} en la seccion documentos")
    public void validoDocumentosSinResultados(String mensaje) throws Exception {
        consultarPage.validoDocumentosSinResultado(mensaje);
    }

    @And("valido los resultados del filtro {string} en documentos")
    public void validoResultadosFiltro(String filtro) throws Exception {
        consultarPage.validoResultadosFiltro(filtro);
    }

    @And("valido que la pagina actual sea {string} en documentos")
    public void validoPaginaActual(String pagina) throws Exception {
        consultarPage.validoPaginaActual(pagina);
    }

    @And("valido que la seccion documentos se despliegue correctamente")
    public void validoSeccionDocumentos() throws Exception {
        consultarPage.validoSeccionDocumentos();
    }

    @And("realizo la busqueda de una fecha sin documentos")
    public void seleccionoFechaInvalida() throws Exception {
        consultarPage.seleccionoFechaInvalida();
    }

    @And("realizo la busqueda con {string} de documentos")
    public void realizoBusqueda(String busqueda) throws Exception {
        consultarPage.realizoBusqueda(busqueda);
    }

    @And("valido la correcta visualizacion del archivo pdf")
    public void validoVisualizacionPdf() throws Exception {
        consultarPage.validoVisualizacionPdf();
    }

    @And("ordeno los documentos por formato")
    public void ordenoFormatoDescendente() throws Exception {
        consultarPage.ordenoFormatoDescendente();
    }

    @And("valido la correcta descarga del archivo {string}")
    public void validoDescargaPdf(String formato) throws Exception {
        consultarPage.validoDescargaPdf(formato);
    }
}
