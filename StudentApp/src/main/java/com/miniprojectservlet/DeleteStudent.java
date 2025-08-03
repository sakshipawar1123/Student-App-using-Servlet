package com.miniprojectservlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
//import java.sql.PreparedStatement;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.miniproject.dao.StudentDAO;


@WebServlet("/DeleteStudent")
public class DeleteStudent extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    
    public DeleteStudent() {
        super();
       
    }

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	}

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		PrintWriter out = response.getWriter();

        response.setContentType("text/html");
        	try {

            int rollno = Integer.parseInt(request.getParameter("rollno"));
            Connection conn = (Connection) getServletContext().getAttribute("DBConnection");
            StudentDAO dao = new StudentDAO(conn);
            boolean deleted = dao.deleteStudent(rollno);
            if (deleted) {
            	out.println("Student deleted successfully.");
            } else {
            	out.println("Something wrong.");

            }
            } catch (Exception e) {
            	e.printStackTrace();
            	out.println("Error: " + e.getMessage());
            }

    }
}


