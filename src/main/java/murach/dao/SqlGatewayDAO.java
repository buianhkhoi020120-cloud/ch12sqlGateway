package murach.dao;

import murach.model.SqlResult;
import java.sql.DriverManager;

import java.net.URI;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SqlGatewayDAO {
    private static final String dbURL = "jdbc:postgresql://localhost:5432/postgres";
    private static final String username = "postgres";
    private static final String password = "postgres@123";
    private Connection getConnection(String dbURL, String username, String password) throws SQLException {
        try {
            Class.forName("org.postgresql.Driver");
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("Không tìm thấy PostgreSQL JDBC Driver", e);
        }
        return DriverManager.getConnection(dbURL, username, password);
    }
    public SqlResult executeQuery(String query) throws SQLException {
        SqlResult sqlResult = new SqlResult();
        sqlResult.setSelect(true);
        try (
                Connection conn = getConnection(dbURL, username, password);
                PreparedStatement ps = conn.prepareStatement(query);
                ResultSet rs = ps.executeQuery();
        ) {
            ResultSetMetaData metaData = rs.getMetaData();
            int columnCount = metaData.getColumnCount();
            List<String> columnNames = new ArrayList<>();
            for (int i = 1; i <= columnCount; i++) {
                columnNames.add(metaData.getColumnName(i));
            }
            sqlResult.setColumns(columnNames);
            List<List<String>> rows = new ArrayList<>();
            while (rs.next()) {
                List<String> row = new ArrayList<>();
                for (int i = 1; i <= columnCount; i++) {
                    String value = rs.getString(i);
                    row.add(value != null ? value : "NULL");
                }
                rows.add(row);
            }
            sqlResult.setRows(rows);
            sqlResult.setSuccess(true);
        }
        return sqlResult;
    }
    public SqlResult executeUpdate(String query) throws SQLException {
        SqlResult sqlResult = new SqlResult();
        sqlResult.setSelect(false);
        try (Connection conn = getConnection(dbURL, username, password);
             Statement stmt = conn.createStatement()) {
            int affected = stmt.executeUpdate(query);
            sqlResult.setRowAffected(affected);
            sqlResult.setSuccess(true);
        }
        return sqlResult;
    }
}
