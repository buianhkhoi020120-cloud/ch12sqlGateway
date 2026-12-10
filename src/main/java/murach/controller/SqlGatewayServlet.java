package murach.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import murach.dao.SqlGatewayDAO;
import murach.model.SqlResult;
import murach.service.SqlGatewayService;
import murach.util.SQLUtil;

import javax.sql.rowset.serial.SerialException;
import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/sqlGateway")
public class SqlGatewayServlet extends HttpServlet {
    private SqlGatewayDAO sqlGatewayDAO;
    @Override
    public void init () {
        this.sqlGatewayDAO = new SqlGatewayDAO();
    }
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {
        // Lấy dữ liệu từ form
        String sqlStatement = request.getParameter("sqlStatement");
        if (sqlStatement != null) {
            sqlStatement = sqlStatement.trim();
        }
        SqlResult sqlResult = null;
        try {
            sqlResult = sqlGatewayDAO.executeQuery(sqlStatement);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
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
