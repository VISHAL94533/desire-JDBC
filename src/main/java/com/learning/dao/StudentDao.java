package com.learning.dao;

import com.engineering.entity.Student;

public interface StudentDao {
	void saveStudent(Student student);
	
	void updateStudent(Student student);
	
	void deleteStudent(int id);
	Student getStudentById(int Id);


}
