package exceptions.exception.checked;

import java.sql.SQLException;

public class SqlExceptionExample {
    public static void main(String[] args) {
        try {
            executeQuery("SELECT * FROM users");
        } catch (SQLException e) {
            System.out.println("Caught SQLException: " + e.getMessage());
        }
    }

    private static void executeQuery(String sql) throws SQLException {
        boolean databaseAvailable = false;

        if (!databaseAvailable) {
            throw new SQLException("The database is unavailable. SQL: " + sql);
        }
    }
}