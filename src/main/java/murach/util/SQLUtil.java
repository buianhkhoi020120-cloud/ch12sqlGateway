package murach.util;

import murach.model.SqlResult;

import java.util.List;

public class SQLUtil {
    public static String toHtml(SqlResult sqlResult) {
        if (sqlResult == null) {
            return "";
        }
        if (!sqlResult.isSuccess()) {
            return "<p>Error executing the SQL statement: <br>" + escapeHtml(sqlResult.getErrorMessage()) + "</p>";
        }
        if (sqlResult.isSelect()) {
            StringBuilder html = new StringBuilder();
            html.append("<table>");
            html.append("<tr>");
            for (String col : sqlResult.getColumns()) {
                html.append("<th>").append(escapeHtml(col)).append("</th>");
            }
            html.append("</tr>");
            for (List<String> row : sqlResult.getRows()) {
                html.append("<tr>");
                for (String cell : row) {
                    html.append("<td>").append(escapeHtml(cell)).append("</td>");
                }
                html.append("</tr>");
            }
            html.append("</table>");
            return html.toString();
        }
        int rowsAffected = sqlResult.getRowAffected();
        if (rowsAffected == 0) {
            return "<p>The statement executed successfully.</p>";
        }
        return "<p>The statement executed successfully.<br>"
                + rowsAffected + " row(s) affected.</p>";
    }
    private static String escapeHtml(String text) {
        if (text == null) {
            return "";
        }
        return text.replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;");
    }
}
