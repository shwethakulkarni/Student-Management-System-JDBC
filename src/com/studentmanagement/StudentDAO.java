package com.studentmanagement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
public class StudentDAO
{
	public boolean addStudent(Student student)
	{
		String query="INSERT INTO students(id, name, age, course)VALUES(?,?,?,?)";	
		try(Connection con=DBConnection.getConnection();
				PreparedStatement ps=con.prepareStatement(query))
				{
					ps.setInt(1, student.getId());
					ps.setString(2, student.getName());
					ps.setInt(3, student.getAge());
					ps.setString(4, student.getCourse());
					ps.executeUpdate();
					
					return true;
				}
		catch(SQLException e)
		{
		    if (e.getErrorCode() == 1062)
		    {
		        return false;
		    }
		    else
		    {
		        System.out.println("Unable to add student. Database error occurred.");
		        e.printStackTrace();
		    }
		    return false;
		}
	}
	public List<Student> getAllStudents() {
	    List<Student> studentList = new ArrayList<>();

	    String query = "SELECT * FROM students";

	    try (Connection con = DBConnection.getConnection();
	         PreparedStatement ps = con.prepareStatement(query);
	         ResultSet rs = ps.executeQuery())
	    {
	        while (rs.next())
	        {
	            int id = rs.getInt("id");
	            String name = rs.getString("name");
	            int age = rs.getInt("age");
	            String course = rs.getString("course");

	            Student student = new Student(id, name, age, course);
	            studentList.add(student);
	        }

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }

	    return studentList;
	}
	public Student getStudentById(int id) {
	    String query = "SELECT * FROM students WHERE id = ?";

	    try (Connection con = DBConnection.getConnection();
	         PreparedStatement ps = con.prepareStatement(query)) {

	        ps.setInt(1, id);

	        try (ResultSet rs = ps.executeQuery()) {
	            if (rs.next()) {
	                return new Student(
	                    rs.getInt("id"),
	                    rs.getString("name"),
	                    rs.getInt("age"),
	                    rs.getString("course")
	                );
	            }
	        }

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }

	    return null;
	}
	public boolean updateStudent(Student student) {

	    String query = "UPDATE students SET name=?, age=?, course=? WHERE id=?";

	    try (Connection con = DBConnection.getConnection();
	         PreparedStatement ps = con.prepareStatement(query)) {

	        ps.setString(1, student.getName());
	        ps.setInt(2, student.getAge());
	        ps.setString(3, student.getCourse());
	        ps.setInt(4, student.getId());

	        int rows = ps.executeUpdate();

	        return rows > 0;

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }

	    return false;
	}
	public boolean deleteStudent(int id) {

	    String query = "DELETE FROM students WHERE id=?";

	    try (Connection con = DBConnection.getConnection();
	         PreparedStatement ps = con.prepareStatement(query)) {

	        ps.setInt(1, id);

	        int rows = ps.executeUpdate();

	        return rows > 0;

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }

	    return false;
	}
}
