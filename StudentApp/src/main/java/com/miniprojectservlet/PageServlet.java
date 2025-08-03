package com.miniprojectservlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.miniproject.dao.StudentDAO;
import com.miniproject.model.Student;

@WebServlet("/PageServlet")
public class PageServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	public PageServlet() {
		super();
	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response)throws ServletException, IOException {

		response.setContentType("text/html");
		PrintWriter out = response.getWriter();

		try {
			Connection conn = (Connection) getServletContext().getAttribute("DBConnection");
			int pgNo = Integer.parseInt(request.getParameter("txtPage"));

			StudentDAO dao = new StudentDAO(conn);
			List<Student> list = dao.pgRec(pgNo);

			out.println("<h3>Student Data - Page " + pgNo + "</h3>");
			out.println("<ul>");
			for (Student s : list) {
				out.println("<li>" + s.getStudentRollNo() + " -- " + s.getStudentname() + " -- " + s.getStudentmarks() + "</li>");
			}
			out.println("</ul>");
			} catch (SQLException e) {
			e.printStackTrace();
			out.println("<p>Error: " + e.getMessage() + "</p>");
		} catch (NumberFormatException e) {
			out.println("<p>Invalid page number.</p>");
		}
		
	}
}
