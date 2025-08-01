package com.skilljobbie.jdbc.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import com.skilljobbie.jdbc.DatabaseConnection.DBConnection;
import com.skilljobbie.jdbc.studentBO.StudentBO;

public class StudentDAOImplements implements StudentDAO {

	@Override
    public void insertStudent(StudentBO students) {
		Connection conn = DBConnection.getConnection();
        String query = "INSERT INTO students VALUES (?, ?, ?, ?)";
        try {
             PreparedStatement ps = conn.prepareStatement(query);
            
             ps.setLong(1, students.getStudentId());
             ps.setString(2, students.getName());
             ps.setString(3, students.getEmail());
             ps.setString(4, students.getDepartment()); 
             ps.executeUpdate();
            System.out.println("Student inserted successfully!");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

}
