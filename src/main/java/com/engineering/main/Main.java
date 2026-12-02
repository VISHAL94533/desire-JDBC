package com.engineering.main;
 
import java.sql.DriverManager;





public class Main {
	public static void main(String[] args) throws Exception {
		
		//jdbc:mysql://localhost:3306/student_database
		 
			//Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/student_database","root","VISHAL0981");
			//Statement stmt =connection.createStatement();
			//stmt.executeUpdate("insert into student values(6,'ASHWIN','male',50000)");
		
		//DriverManager.getConnection("jdbc:mysql://localhost:3306/student_database","root","VISHAL0981").createStatement().executeUpdate("insert into student values(9,'Adarsh','male',38000)");
		//DriverManager.getConnection("jdbc:mysql://localhost:3306/student_database","root","VISHAL0981").createStatement().executeUpdate("update Student set name='shivani',gender='female' where id=1");
		//DriverManager.getConnection("jdbc:mysql://localhost:3306/student_database","root","VISHAL0981").createStatement().executeUpdate("TABLE Student ORDER BY salary desc, name");
		//DriverManager.getConnection("jdbc:mysql://localhost:3306/student_database","root","VISHAL0981").createStatement().executeUpdate("select name from student ORDER BY salary desc");

		//order nahi chal raha hai
		DriverManager.getConnection("jdbc:mysql://localhost:3306/student_database","root","VISHAL0981").createStatement().executeUpdate("update student set name='rajanish' where id =6;");

		System.out.println("Congress");
			System.out.println("Congress");
			System.out.println("Done");

		
		
		
		
	}

}
