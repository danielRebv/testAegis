package stepsdefinitions.features.gestionDocumentos.historialDeOperaciones;

import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import pages.features.gestionDocumentos.historialDeOperaciones.ConsultarPage;

import java.util.List;
import java.util.Map;
import java.util.Objects;

public class ConsultarSteps {

    ConsultarPage consultarPage = new ConsultarPage();
    
    @Then("valido que se muestran los movimientos en historico de transferencias y pagos")
    public void validoQueSeMuestranLosMovimientosEnHistoricoDeTransferenciasYPagos() {
        consultarPage.validoTablaDeMovimientos();
    }

    @Then("valido que los movimientos contienen fecha documento descripcion y monto")
    public void validoQueLosMovimientosContienenFechaDocumentoDescripcionYMonto() {
        consultarPage.validarColumnasConValores();
    }

    @And("selecciono fechas desde {string} hasta {string} en el calendario y presiono boton buscar")
    public void seleccionoFechasDesdeHastaEnElCalendarioYPresionoBotonBuscar(String fechaDesde, String fechaHasta) {
        consultarPage.seleccionarFechasEnCalendario(fechaDesde, fechaHasta);
    }

    @Then("valido que los movimientos estan ordenados del mas reciente al mas antiguo por fecha registro")
    public void validoQueLoMovimientosEstanOrdenadosDelMasRecienteAlMasAntiguoPorFechaRegistro() {
        consultarPage.validoOrdenFechasRegistroDescendente();
    }

    @Then("valido las transferencias a terceros de la empresa {string} en el historico de pagos coincidan con la base de datos")
    public void validoLasTransferenciasATercerosDeLaEmpresaEnElHistoricoDePagosCoincidanConLaBaseDeDatos(String nomEmpresa) {
        consultarPage.validarTransferenciasEnBd(nomEmpresa);
    }

    @And("selecciono periodo {string} en portal express")
    public void seleccionoPeriodoEnPortalExpress(String rangoFechas) {
        consultarPage.seleccionarRangoFecha(rangoFechas);
    }

    @And("valido que los movimientos recibidos se clasifican como abonos")
    public void validoQueLosMovimientosRecibidosDelPortalExpressSeClasificanComoAbonos() {
        consultarPage.validoClasificacionAbonos();
    }

    @Then("valido que los movimientos enviados se clasifican como cargos")
    public void validoQueLosMovimientosEnviadosDelPortalExpressSeClasificanComoCargos() {
        consultarPage.validoClasificacionCargos();
    }
}
