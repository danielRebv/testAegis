package utils.database;

import java.util.List;
import java.util.Map;
import java.util.Objects;

public class QueryResult {

    private final List<Map<String, Object>> rows;

    public QueryResult(List<Map<String, Object>> rows) {
        this.rows = rows;
    }

    public List<Map<String, Object>> getRows() {
        return rows;
    }

    public Object getValue(String column) {

        if (rows.isEmpty()) {
            throw new IllegalStateException(
                    "La consulta no retornó resultados"
            );
        }

        return rows.get(0).get(column);
    }

    public String getString(String column) {
        Object value = getValue(column);
        return value != null ? value.toString() : null;
    }

    public List<Object> getColumnValues(String column) {

        return rows.stream()
                .map(row -> row.get(column))
                .filter(Objects::nonNull)
                .distinct()
                .toList();
    }

    public List<String> getColumnValuesAsString(String column) {

        return getColumnValues(column).stream()
                .map(Object::toString)
                .toList();
    }
}