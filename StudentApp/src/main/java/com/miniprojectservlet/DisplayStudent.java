package com.miniprojectservlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.SQLException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.miniproject.dao.StudentDAO;
import com.miniproject.model.Student;
import java.sql.Connection;


@WebServlet("/DisplayStudent")
public class DisplayStudent extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    
    public DisplayStudent() {
        super();
        
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	
		response.getWriter().append("Served at: ").append(request.getContextPath());
		PrintWriter out = response.getWriter();
		response.setContentType("text/html");
		Connection conn = (Connection)getServletContext().getAttribute("DBConnection");
		StudentDAO dao = new StudentDAO(conn);
		String table = "<table>"
				+ "<thead>"
				+ "<tr>"
				+ "<th> ID </th>"
				+ "<th> Name </th>"
				+ "<th> Marks </th>"
				+ "</tr>"
				+ "</thead>"
				+ "<tbody>";
		
			List<Student> list;
			try {
				list = dao.getAll();

			String str ="";
			for(Student x : list) {
//				str+= "<li>"+x.getStudentRollNo()+"---"+x.getStudentname()+"---"+x.getStudentmarks()+"</li>";
				str+= "<tr>"
					  + "<td>"+x.getStudentRollNo()+"</td>"
					  + "<td>"+x.getStudentname()+"</td>"
					  + "<td>"+x.getStudentmarks()+"</td>"
					  +"</tr>";
			}
			String tableData = table + str+"</tbody></table>";
			out.println(tableData);
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
	}

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		doGet(request, response);
	}

}
