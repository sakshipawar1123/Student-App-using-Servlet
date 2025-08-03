package com.miniprojectservlet;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

/**
 * Servlet implementation class MenuServlet
 */
@WebServlet("/Menu")
public class Menu extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.setContentType("text/html");
		HttpSession session = request.getSession(false);
		PrintWriter out = response.getWriter();
		
		if(session != null && session.getAttribute("user") != null) {
			out.println("Operation on Student Database.!<br>");
			out.println("<a href='readData.html'>Add Student</a><br>");
			out.println("<a href='readData.html'> Display Student </a> <br>");
			out.println("<a href='readData.html'> Update Student </a> <br>");
			out.println("<a href='readData.html'> Delete Student </a> <br>");
			out.println("<a href='readData.html'> Search By ID </a> <br>");
			out.println("<a href='readData.html'> Pagination </a> <br>");
			out.println("<a href='readData.html'> Sort Students by Marks in Descending Order </a> <br>");
			out.println("<a href='readData.html'> Sort Students by Marks in Ascending Order </a> <br>");
			out.println("<a href='readData.html'> Search By Name </a> <br>");
			out.println("<a href='Logout'>Logout</a>");
			
		}
		else {
			response.sendRedirect("./index.html");
		}
	}

}
