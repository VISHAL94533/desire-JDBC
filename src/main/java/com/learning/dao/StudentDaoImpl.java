package com.learning.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.engineering.entity.Student;
import com.learning.entity.Employee;

public class StudentDaoImpl  implements StudentDao{
	
	public static final String INSERT_QUERY="INSERT INTO STUDENT VALUES(?,?,?,?)";
	public static final String DELETE_QUERY="DELETE FROM STUDENT WHERE ID=?";
	public static final String UPDATE_QUERY ="UPDATE STUDENT SET NAME=?,GENDER=?,SALARY=? WHERE ID = ?";
	public static final String SELECT_QUERY="SELECT * FROM STUDENT";
	public static final String SELECT_QUERY_BYID="SELECT * FROM STUDENT WHERE ID = ? ";
	
	static Connection connection;
	
	{
		try {
			connection =DriverManager.getConnection("jdbc:mysql://localhost:3306/student_database","root","VISHAL0981");
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	
	@Override
	public void saveStudent(Student student) {
		try(PreparedStatement ps= connection.prepareStatement(INSERT_QUERY)) {
			ps.setInt(1, student.getId());
			ps.setString(2, student.getName());
			ps.setString(3,student.getGender());
			ps.setInt(4,student.getSalary());
			ps.executeUpdate();
			
			
		} catch (SQLException e) {
			
			e.printStackTrace();
		}
	}
		@Override
		public void deleteStudent(int i) 
		{
			try(PreparedStatement ps=connection.prepareStatement(DELETE_QUERY)) {
				ps.setInt(1,i);
				ps.executeUpdate();	
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
			
		@Override
		public void updateStudent(Student student) {
			try(PreparedStatement ps = connection.prepareStatement(UPDATE_QUERY)){
				ps.setString(1, student.getName());
				ps.setString(2, student.getGender());
				ps.setInt(3,student.getSalary());
				ps.setInt(4,student.getId());
				ps.executeUpdate();
			
			
			}catch(SQLException e){
					e.printStackTrace();
			}
			
		}
		
		@Override
		public Student getStudentById(int Id) {
			
			try(PreparedStatement ps =connection.prepareStatement(SELECT_QUERY_BYID)){
				ps.setInt(1,Id);
				ResultSet resultset = ps.executeQuery();
				resultset.next();
				Student student =new Student();
				student.setId(resultset.getInt(1));
				student.setName(resultset.getString(2));
				student.setGender(resultset.getString(3));
				student.setSalary(resultset.getInt(4));
				return student;
				
			}
			catch(SQLException  e)
			{
				e.printStackTrace();
				
			}
			return null;
			
			
		}
		
		
	}
		
		
		
	



	
	


		
