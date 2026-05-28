package servlet;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import dao.InstructorDAO;

@WebServlet("/delete")
public class DeleteServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    	 request.setCharacterEncoding("UTF-8");
    	
    	String fio = request.getParameter("fio");
        if (fio != null && !fio.trim().isEmpty()) {
            InstructorDAO dao = new InstructorDAO();
            dao.deleteTable(fio);
        }
        response.sendRedirect("delete.jsp");
    }
}