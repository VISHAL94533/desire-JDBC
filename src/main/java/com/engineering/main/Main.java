package com.engineering.main;

import com.engineering.entity.Student;
import com.learning.dao.StudentDaoImpl;
import com.learning.dao.StudentDao;
public class Main {
	public static void main(String[] args) throws Exception {
		
		Student s1 =new Student(6,"sanjana","female",25000);
		StudentDao sdao =new StudentDaoImpl();
		//sdao.updateStudent(s1);
		
		//sdao.deleteStudent(2);
		 System.out.println(sdao.getStudentById(1));
	}
}
