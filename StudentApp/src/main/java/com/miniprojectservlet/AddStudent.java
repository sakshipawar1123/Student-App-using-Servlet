package com.miniprojectservlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.miniproject.dao.StudentDAO;
import com.miniproject.model.Student;
import java.sql.Connection;


@WebServlet("/AddStudent")
public class AddStudent extends HttpServlet {
	private static final long serialVersionUID = 1L;
   
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		PrintWriter out = response.getWriter();
		Connection conn = (Connection)getServletContext().getAttribute("DBConnection");
		StudentDAO dao = new StudentDAO((java.sql.Connection) conn);
		Student s = new Student();
		
		s.setStudentname(request.getParameter("txtName"));
		s.setStudentmarks(Integer.parseInt((request.getParameter("txtMarks"))));
		try {
			dao.addStudent(s);
			out.println("Student added to database");
			}
		catch(SQLException e) {
				e.printStackTrace();
		}
		
		}

}
