package utils.database.oracle;

import config.ConfigLoader;
import config.DatabaseConfig;
import utils.database.DatabaseClient;
import utils.database.DatabaseContext;
import utils.database.QueryResult;
import java.sql.*;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class OracleDatabaseClient implements DatabaseClient {

    private final DatabaseConfig config;

    public OracleDatabaseClient() {
        this.config = ConfigLoader.getConfig().getDatabase();
    }

    @Override
    public QueryResult executeQuery(String query) {

        String password = System.getenv("DB_ORAWQA_POR_EXP_PASSWORD");

        if (password == null || password.isBlank()) {
            throw new IllegalStateException(
                    "Variable de entorno DB_ORAWQA_POR_EXP_PASSWORD no encontrada"
            );
        }

        List<Map<String, Object>> rows = new ArrayList<>();

        try (
                Connection connection = DriverManager.getConnection(
                        config.getUrl(),
                        config.getUsername(),
                        password
                );
                Statement statement = connection.createStatement();
                ResultSet resultSet = statement.executeQuery(query)
        ) {

            ResultSetMetaData metadata = resultSet.getMetaData();
            int columns = metadata.getColumnCount();

            while (resultSet.next()) {

                Map<String, Object> row = new LinkedHashMap<>();

                for (int i = 1; i <= columns; i++) {
                    row.put(
                            metadata.getColumnLabel(i),
                            resultSet.getObject(i)
                    );
                }

                rows.add(row);
            }

            QueryResult result = new QueryResult(rows);

            DatabaseContext.set(result);

            return result;

        } catch (SQLException e) {
            throw new RuntimeException(
                    "Error ejecutando query en Oracle",
                    e
            );
        }
    }

    @Override
    public int executeUpdate(String query) {

        String password = System.getenv("DB_ORAWQA_POR_EXP_PASSWORD");

        if (password == null || password.isBlank()) {
            throw new IllegalStateException(
                    "Variable de entorno DB_ORAWQA_POR_EXP_PASSWORD no encontrada"
            );
        }

        try (
                Connection connection = DriverManager.getConnection(
                        config.getUrl(),
                        config.getUsername(),
                        password
                );
                Statement statement = connection.createStatement()
        ) {

            return statement.executeUpdate(query);

        } catch (SQLException e) {
            throw new RuntimeException(
                    "Error ejecutando update en Oracle",
                    e
            );
        }
    }

    @Override
    public void close() {
        // Por ahora no mantenemos conexiones persistentes.
    }


}