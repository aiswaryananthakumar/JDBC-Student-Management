package com.skilljobbie.jdbc.Service;

import com.skilljobbie.jdbc.DAO.StudentDAO;
import com.skilljobbie.jdbc.DAO.StudentDAOImplements;
import com.skilljobbie.jdbc.studentBO.StudentBO;

public class StudentServiceImplement implements StudentService {

	@Override
	public void insert(StudentBO students) {
		
		
	    StudentDAO dao = new StudentDAOImplements();
		dao.insertStudent(students);
	}	
}
