package com.miniprojectservlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
//import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.miniproject.dao.StudentDAO;



@WebServlet("/UpdateStudent")
public class UpdateStudent extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
   
    public UpdateStudent() {
        super();
        // TODO Auto-generated constructor stub
    }
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		PrintWriter out = response.getWriter();

        response.setContentType("text/html");
        try {
        		int rollno = Integer.parseInt(request.getParameter("rollno"));
        		int marks = Integer.parseInt(request.getParameter("marks"));
            Connection conn = (Connection) getServletContext().getAttribute("DBConnection");
            StudentDAO dao = new StudentDAO(conn);
            boolean success = dao.updateStudent(rollno, marks);
            if (success) {
            		out.println(" Student marks updated successfully.");
            } else {
            		out.println("Student not found or update failed.");
            }
        		} 
        		catch (Exception e) {
        			e.printStackTrace();
        			out.println( e.getMessage());
        		}
			}
		
		}	
	

