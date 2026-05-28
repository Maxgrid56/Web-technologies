package servlet;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import dao.InstructorDAO;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    	request.setCharacterEncoding("UTF-8");
    	
    	String fio = request.getParameter("fio");
        String action = request.getParameter("action");

        if (fio == null || fio.trim().isEmpty()) {
            response.sendRedirect("register.jsp?error=empty");
            return;
        }

        HttpSession session = request.getSession();
        session.setAttribute("currentInstructor", fio);

        InstructorDAO dao = new InstructorDAO();
        if (!dao.tableExists(fio)) {
            dao.createTable(fio);
        }

        if ("units".equals(action)) {
            response.sendRedirect("units.jsp");
        } else if ("report".equals(action)) {
            response.sendRedirect("report.jsp");
        } else {
            response.sendRedirect("register.jsp");
        }
    }
}