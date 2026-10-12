package stepsdefinitions.transferencias.monedaExtranjeraCuentasBice;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import pages.transferencias.monedaExtranjeraCuentasBice.LiberarPage;

public class LiberarSteps {

    LiberarPage liberarPage = new LiberarPage();

    @Then("valido que con el {string} visualizo el numero de operaciones que contiene el tab liberar")
    public void validoQueElVisualiceElNumeroDeOperacionesQueContieneElTabLiberar(String rol) {
        liberarPage.validarOperacionesVisibles();
    }

    @And("visualizo la informacion asociada a las operaciones a liberar")
    public void visualizoLaInformaciónAsociadaALasOperacionesALiberar() {
        liberarPage.validarInfEnFilas();
    }

    @And("valido que el boton Liberar esta habilitado")
    public void validoQueElBotonLiberarEstaHabilitado() {
        liberarPage.validarBtnLiberarHabilitado();
    }

    @Then("valido que puedo ingresar a la pestana aunque no tenga operaciones a liberar")
    public void validoQuePuedoIngresarALaPestanaAunqueNoTengaOperacionesALiberar() {
        liberarPage.validarIngresoPestanaLiberar();
        liberarPage.validarTablaSinResultado();
    }
}
