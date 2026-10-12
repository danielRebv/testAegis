package utils.database;

public interface DatabaseClient {

    QueryResult executeQuery(String query);

    int executeUpdate(String query);

    void close();
}