package stepsdefinitions.database;

import io.cucumber.java.PendingException;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import org.junit.jupiter.api.Assertions;
import pages.login.LoginPage;
import utils.database.DatabaseClient;
import utils.database.DatabaseContext;
import utils.database.DatabaseManager;

public class DatabaseSteps {
    LoginPage loginPage = new LoginPage();

    @Given("ejecuto la query {string}")
    public void ejecutoLaQuery(String query) {
        DatabaseClient client = DatabaseManager.createClient();
        client.executeQuery(query);
    }

    @Then("valido que la columna {string} tenga el valor {string}")
    public void validoValorColumna(String column, String expected) {

        String actual = DatabaseContext.get()
                .getString(column);

        org.junit.jupiter.api.Assertions.assertEquals(
                expected,
                actual
        );
    }

    @Then("valido que la columna {string} contenga el valor {string}")
    public void validoQueLaColumnaContengaElValor(String column, String expected) {

        boolean exists = DatabaseContext.get()
                .getColumnValuesAsString(column)
                .contains(expected);

        Assertions.assertTrue(
                exists,
                "El valor " + expected + " no fue encontrado en la columna " + column
        );
    }

    @Then("valido que la cuenta visualizada corresponda al valor {string} de la columna {string}")
    public void validoCuentaContraBd(String expectedValue, String column) {

        boolean exists = DatabaseContext.get()
                .getColumnValuesAsString(column)
                .contains(expectedValue);

        Assertions.assertTrue(
                exists,
                "El valor " + expectedValue + " no existe en la columna " + column
        );

        loginPage.validarNumeroCuenta(expectedValue);
    }
}