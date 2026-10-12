package utils.database;

import config.ConfigLoader;
import utils.database.oracle.OracleDatabaseClient;

public final class DatabaseManager {

    private DatabaseManager() {
    }

    public static DatabaseClient createClient() {

        String type = ConfigLoader.getConfig()
                .getDatabase()
                .getType();

        DatabaseType databaseType =
                DatabaseType.valueOf(type.toUpperCase());

        return switch (databaseType) {
            case ORACLE -> new OracleDatabaseClient();
        };
    }
}