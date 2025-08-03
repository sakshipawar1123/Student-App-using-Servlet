package com.miniprojectservlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.miniproject.dao.StudentDAO;
import com.miniproject.model.Student;

@WebServlet("/SearchByID")
public class SearchByID extends HttpServlet {
	private static final long serialVersionUID = 1L;

	public SearchByID() {
		super();
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		PrintWriter out = response.getWriter();
		response.setContentType("text/html");

		try {
			int id = Integer.parseInt(request.getParameter("txtID"));
			Connection conn = (Connection) getServletContext().getAttribute("DBConnection");
			StudentDAO dao = new StudentDAO(conn);
			Student s = dao.searchById(id);

			if (s != null) {
				out.println("<h2>Student Found</h2>");
				out.println("<table border='1'>");
				out.println("<tr><th>ID</th><th>Name</th><th>Marks</th></tr>");
				out.println("<tr><td>" + s.getStudentRollNo() + "</td><td>" + s.getStudentname() + "</td><td>"
						+ s.getStudentmarks() + "</td></tr>");
				out.println("</table>");
			} else {
				out.println("<h3>No student found with ID: " + id + "</h3>");
			}
		} catch (Exception e) {
			e.printStackTrace();
			out.println("<h3>Error: " + e.getMessage() + "</h3>");
		}
	}
}
