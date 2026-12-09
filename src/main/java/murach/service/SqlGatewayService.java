package murach.service;

import murach.dao.SqlGatewayDAO;
import murach.model.SqlResult;

import java.sql.SQLException;
import java.util.Locale;

public class SqlGatewayService {
    private final SqlGatewayDAO sqlGatewayDAO;
    public SqlGatewayService() {
        this.sqlGatewayDAO = new SqlGatewayDAO();
    }
    public SqlResult executeSql(String rawSql) {
        SqlResult sqlResult = new SqlResult();
        if (rawSql == null || rawSql.trim().isEmpty()) {
            sqlResult.setSuccess(false);
            sqlResult.setErrorMessage("Empty SQL statement");
            return sqlResult;
        }
        String sql = rawSql.trim();
        try {
            if (sql.toLowerCase().startsWith("select")) {
                return sqlGatewayDAO.executeQuery(sql);
            } else {
                return sqlGatewayDAO.executeUpdate(sql);
            }
        } catch (SQLException e) {
            sqlResult.setSuccess(false);
            sqlResult.setErrorMessage(e.getMessage());
            return sqlResult;
        }
    }
}
