package com.miniprojectservlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.miniproject.dao.StudentDAO;
import com.miniproject.model.Student;

@WebServlet("/SortByMarks")
public class SortByMarks extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    
    public SortByMarks() {
        super();
       
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
    }
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		PrintWriter out = response.getWriter();
		response.setContentType("text/html");

		Connection conn = (Connection) getServletContext().getAttribute("DBConnection");
		StudentDAO dao = new StudentDAO(conn);

		try {
			List<Student> sortedList = dao.sortByMarks();
			out.println("<h2>Sorted Students By Marks</h2>");
			out.println("<table border='1'><tr><th>ID</th><th>Name</th><th>Marks</th></tr>");
			for (Student s : sortedList) {
				out.println("<tr><td>" + s.getStudentRollNo() + "</td><td>" + s.getStudentname()
						+ "</td><td>" + s.getStudentmarks() + "</td></tr>");
			}
			out.println("</table>");
		} catch (SQLException e) {
			e.printStackTrace();
			
		}
	}
}
   
	

		
	


