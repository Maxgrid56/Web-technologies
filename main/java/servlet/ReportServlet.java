package servlet;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import dao.InstructorDAO;

@WebServlet("/report")
public class ReportServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    	 request.setCharacterEncoding("UTF-8");
    	
    	HttpSession session = request.getSession();
        String fio = (String) session.getAttribute("currentInstructor");
        if (fio == null) {
            response.sendRedirect("register.jsp");
            return;
        }

        String startDate = request.getParameter("startDate");
        String endDate = request.getParameter("endDate");

        if (startDate != null && endDate != null && !startDate.isEmpty() && !endDate.isEmpty()) {
            InstructorDAO dao = new InstructorDAO();
            int total = dao.sumUnitsForPeriod(fio, startDate, endDate);
            request.setAttribute("totalUnits", total);
            request.setAttribute("startDate", startDate);
            request.setAttribute("endDate", endDate);
        }
        request.getRequestDispatcher("report.jsp").forward(request, response);
    }
}