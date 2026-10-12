package utils.database;

public final class DatabaseContext {

    private static final ThreadLocal<QueryResult> result =
            new ThreadLocal<>();

    private DatabaseContext() {
    }

    public static void set(QueryResult queryResult) {
        result.set(queryResult);
    }

    public static QueryResult get() {
        return result.get();
    }

    public static void clear() {
        result.remove();
    }
}