package com.miniproject.dao;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

import com.miniproject.model.Student;
import java.sql.Connection;
import java.util.List;


public class StudentDAO {
	private Connection conn;
	
	public StudentDAO(Connection conn) {
		
		this.conn = conn;
	}
	public void addStudent(Student s) throws SQLException{
		try {
			String sql = "INSERT INTO stud(name, marks) VALUES(?,?)";
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setString(1, s.getStudentname());
			ps.setInt(2, s.getStudentmarks());
			ps.executeUpdate();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	
	public List<Student> getAll() throws SQLException{
		List<Student> list = new ArrayList<>();
		String sql = "SELECT * FROM stud";
		
		try {
			Statement st = conn.createStatement();
			ResultSet rs = st.executeQuery(sql);
			while(rs.next()) {
				Student s = new Student();
				s.setStudentRollNo(rs.getInt("id"));
				s.setStudentname(rs.getString("name"));
				s.setStudentmarks(rs.getInt("marks"));
				list.add(s);
			}
		}
		catch(SQLException e) {
			e.printStackTrace();
		}
		
		return list;
	}
	
	public boolean updateStudent(int rollno, int marks) throws SQLException {
	    String sql = "UPDATE stud SET marks = ? WHERE id = ?";
	    try (PreparedStatement ps = conn.prepareStatement(sql)) {
	        ps.setInt(1, marks);
	        ps.setInt(2, rollno);
	        int rowsUpdated = ps.executeUpdate();
	        return rowsUpdated > 0;
	    }
	}

	
	public boolean deleteStudent(int rollno) throws SQLException {
		String sql = "DELETE FROM stud WHERE id = ?";
		try (PreparedStatement ps = conn.prepareStatement(sql)) {
			ps.setInt(1, rollno);
			int rowsDeleted = ps.executeUpdate();
			return rowsDeleted > 0;
			}
		}
	public Student searchById(int id) throws SQLException {
	    String sql = "SELECT * FROM stud WHERE id = ?";
	    PreparedStatement ps = conn.prepareStatement(sql);
	    ps.setInt(1, id); 
	    ResultSet rs = ps.executeQuery();

	    if (rs.next()) {
	        Student s = new Student();
	        s.setStudentRollNo(rs.getInt("id"));
	        s.setStudentname(rs.getString("name"));
	        s.setStudentmarks(rs.getInt("marks"));
	        return s;
	    } else {
	        return null; 
	    }
	}

	public Student searchByName(String name) throws SQLException{
		String sql = "SELECT * FROM stud WHERE name = ?";
		PreparedStatement ps = conn.prepareStatement(sql);
		ps.setString(1,name);
		ResultSet rs = ps.executeQuery();
		if(rs.next()) {
			Student s = new Student();
			s.setStudentRollNo(rs.getInt("id"));
			s.setStudentname(rs.getString("name"));
			s.setStudentmarks(rs.getInt("marks"));
			return s;
		}
		return null;
		
	}
	public List<Student> pgRec(int pgNo) throws SQLException {
		List<Student> list = new ArrayList<>();
		String query = "";
		if (pgNo == 1) {
			query = "SELECT * FROM stud LIMIT 5 OFFSET 0";
		} else if (pgNo == 2) {
			query = "SELECT * FROM stud LIMIT 5 OFFSET 5";
		}
		Statement st = conn.createStatement();
		ResultSet rs = st.executeQuery(query);
		while (rs.next()) {
			Student s = new Student();
			s.setStudentRollNo(rs.getInt("id"));
			s.setStudentname(rs.getString("name"));
			s.setStudentmarks(rs.getInt("marks"));
			list.add(s);
		}
		return list;
	}
	
	public List<Student> sortByMarks() throws SQLException{
		List<Student> list = new ArrayList<>();
		String sql = "SELECT * FROM stud ORDER BY marks DESC";
		Statement st = conn.createStatement();
		ResultSet rs = st.executeQuery(sql);
		while(rs.next()) {
			Student s = new Student();
			s.setStudentRollNo(rs.getInt("id"));
			s.setStudentname(rs.getString("name"));
			s.setStudentmarks(rs.getInt("marks"));
			list.add(s);
		}
		return list;
		
	}
	public List<Student> sortByMarks1() throws SQLException{
		List<Student> list = new ArrayList<>();
		String sql = "SELECT * FROM stud ORDER BY marks ASC";
		Statement st = conn.createStatement();
		ResultSet rs = st.executeQuery(sql);
		while(rs.next()) {
			Student s = new Student();
			s.setStudentRollNo(rs.getInt("id"));
			s.setStudentname(rs.getString("name"));
			s.setStudentmarks(rs.getInt("marks"));
			list.add(s);
		}
		return list;
		
	}
	
}
