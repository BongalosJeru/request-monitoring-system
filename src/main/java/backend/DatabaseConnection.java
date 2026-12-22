package backend;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public final class DatabaseConnection {
    private DatabaseConnection() {}

    public static Connection getConnection() throws SQLException {
        String url = System.getenv().getOrDefault("RMS_DB_URL",
                "jdbc:mysql://localhost:3306/request_monitoring_db");
        String user = System.getenv("RMS_DB_USER");
        if (user == null || user.isBlank()) {
            throw new SQLException("Set RMS_DB_USER before starting the application.");
        }
        return DriverManager.getConnection(url, user, System.getenv().getOrDefault("RMS_DB_PASSWORD", ""));
    }
}
