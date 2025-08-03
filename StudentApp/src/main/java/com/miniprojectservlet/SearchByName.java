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


@WebServlet("/SearchByName")
public class SearchByName extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    
    public SearchByName() {
        super();
        
    }

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		PrintWriter out = response.getWriter();
		response.setContentType("text/html");
		try {
			String name = request.getParameter("txtName");
			Connection conn = (Connection) getServletContext().getAttribute("DBConnection");
			StudentDAO dao = new StudentDAO(conn);
			Student s = dao.searchByName(name);
			if(s != null) {
				out.println("Student Found");
				out.println("<table border = 1");
				out.println("<tr><th>ID</th><th>Name</th><th>Marks</th></tr>");
				out.println("<tr><td>"+s.getStudentRollNo()+"</td><td>"+s.getStudentname()+"</td><td>"+s.getStudentmarks()+"</td></tr>");
				out.println("</table");
			}
			else {
				out.println("Student Not found");
			}
			
		}
		catch(Exception e) {
			
		}
		
	}

}
