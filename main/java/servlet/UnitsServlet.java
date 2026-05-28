package servlet;

import java.io.IOException;
import java.time.LocalDate;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import dao.InstructorDAO;

@WebServlet("/units")
public class UnitsServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    	 request.setCharacterEncoding("UTF-8");
    	
    	HttpSession session = request.getSession();
        String fio = (String) session.getAttribute("currentInstructor");
        if (fio == null) {
            response.sendRedirect("register.jsp");
            return;
        }

        String unitsStr = request.getParameter("units");
        if (unitsStr != null && !unitsStr.isEmpty()) {
            try {
                int units = Integer.parseInt(unitsStr);
                String today = LocalDate.now().toString();
                InstructorDAO dao = new InstructorDAO();
                dao.insertUnits(fio, today, units);
                request.setAttribute("message", "Введено " + units + " единиц");
            } catch (NumberFormatException e) {
                request.setAttribute("error", "Введите целое число");
            }
        }
        request.getRequestDispatcher("units.jsp").forward(request, response);
    }
}