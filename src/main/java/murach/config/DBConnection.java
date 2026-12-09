package murach.config;

import java.net.URI;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    private static final String dbURL = "jdbc:postgresql://localhost:5432/postgres";
    private static final String username = "postgres";
    private static final String password = "postgres@123";
    static {
        try {
            Class.forName("org.postgresql.Driver");
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("Không tìm thấy PostgreSQL JDBC Driver", e);
        }
    }
    public static Connection getConnection() throws SQLException {
        String databaseUrl = System.getenv("DATABASE_URL");
        if (databaseUrl != null && !databaseUrl.trim().isEmpty()) {
            URI uri = URI.create(databaseUrl.trim());
            String[] userInfo = uri.getUserInfo() != null ? uri.getUserInfo().split(":", 2) : new String[0];
            String user = userInfo.length > 0 ? userInfo[0] : username;
            String pass = userInfo.length > 1 ? userInfo[1] : password;
            String port = uri.getPort() > 0 ? ":" + uri.getPort() : "";
            String query = uri.getQuery() != null ? "?" + uri.getQuery() : "";
            String jdbcUrl = "jdbc:postgresql://" + uri.getHost() + port + uri.getPath() + query;
            return DriverManager.getConnection(jdbcUrl, user, pass);
        }
        return DriverManager.getConnection(dbURL, username, password);
    }
}
