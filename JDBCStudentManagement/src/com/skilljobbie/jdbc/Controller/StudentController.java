package com.skilljobbie.jdbc.Controller;

import java.util.Scanner;

import com.skilljobbie.jdbc.Service.StudentService;
import com.skilljobbie.jdbc.Service.StudentServiceImplement;
import com.skilljobbie.jdbc.studentBO.StudentBO;

public class StudentController {
	
	StudentService ss = new StudentServiceImplement();
	
	public static void main(String[] args) {
		
		StudentController obj = new StudentController();
		obj.insert();

	}
	
	public void insert() {
		Scanner scanner = new Scanner(System.in);
		
		StudentBO students = new StudentBO();
		
		System.out.println("Enter student id: ");
		students.setStudentId(scanner.nextLong());
		scanner.nextLine();
		System.out.println("Enter Student name: ");
		students.setName(scanner.nextLine());
		System.out.println("Enter email:");
		students.setEmail(scanner.nextLine());
		System.out.println("Enter department: ");
		students.setDepartment(scanner.nextLine());
		

		ss.insert(students);  //service call
		
		scanner.close();
	}

}
