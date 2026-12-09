package murach.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import murach.model.SqlResult;
import murach.service.SqlGatewayService;
import murach.util.SQLUtil;

import javax.sql.rowset.serial.SerialException;
import java.io.IOException;

@WebServlet("/sqlGateway")
public class SqlGatewayServlet extends HttpServlet {
    private SqlGatewayService sqlGatewayService;
    @Override
    public void init () {
        this.sqlGatewayService = new SqlGatewayService();
    }
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {
        // Lấy dữ liệu từ form
        String sqlStatement = request.getParameter("sqlStatement");
        if (sqlStatement != null) {
            sqlStatement = sqlStatement.trim();
        }
        // Gọi Service thực thi SQL & Util chuyển sang HTML
        SqlResult sqlResult = sqlGatewayService.executeSql(sqlStatement);
        String sqlResultHtml = SQLUtil.toHtml(sqlResult);
        // Lưu kết quả vào Session để JSP hiển thị
        HttpSession session = request.getSession();
        session.setAttribute("sqlStatement", sqlStatement);
        session.setAttribute("sqlResult", sqlResultHtml);
        // Chuyển tiếp về index.jsp
        getServletContext().getRequestDispatcher("/index.jsp").forward(request, response);
    }
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        getServletContext()
                .getRequestDispatcher("/index.jsp")
                .forward(request, response);
    }
}
