package murach.dao;

import murach.config.DBConnection;
import murach.model.SqlResult;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SqlGatewayDAO {
    public SqlResult executeQuery(String query) throws SQLException {
        SqlResult sqlResult = new SqlResult();
        sqlResult.setSelect(true);
        try (
                Connection conn = DBConnection.getConnection();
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
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement()) {
            int affected = stmt.executeUpdate(query);
            sqlResult.setRowAffected(affected);
            sqlResult.setSuccess(true);
        }
        return sqlResult;
    }
}
