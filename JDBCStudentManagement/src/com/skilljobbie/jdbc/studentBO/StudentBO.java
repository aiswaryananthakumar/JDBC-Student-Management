package com.skilljobbie.jdbc.studentBO;

public class StudentBO {
	
	private long student_id;
	private String name;
	private String email;
	private String dept;

	public long getStudentId() {
        return student_id;
    }

    public void setStudentId(long studentId) {
        this.student_id = studentId;
    }
    
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
    
    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getDepartment() {
        return dept;
    }

    public void setDepartment(String department) {
        this.dept = department;
    }

}
