package com.sms;

import java.sql.Statement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class StudentDao {
	public Connection connect() throws ClassNotFoundException, SQLException {
		Class.forName("com.mysql.cj.jdbc.Driver");
		String url="jdbc:mysql://localhost:3306/day10?";
		String uname="root";
		String pwd="root";
		
		Connection con= DriverManager.getConnection(url,uname,pwd);
		return con;
	}
	
	public void addData(Student s) throws ClassNotFoundException, SQLException {
		
		String query="insert into student(id, sname, marks, age) values(?,?,?,?);";
		PreparedStatement ps= connect().prepareStatement(query);
		
//		Student s= new Student();
		int roll=s.getRoll();
		String name=s.getName();
		int age=s.getAge();
		double marks=s.getMarks();
		
		ps.setInt(1, roll);
		ps.setString(2, name);
		ps.setDouble(3, marks);
		ps.setInt(4, age);
		int res=ps.executeUpdate();
		System.out.println("inserted successfully..."+res);
	}
	
	public void viewAllStudents() throws ClassNotFoundException, SQLException {
		Statement st=connect().createStatement();
		ResultSet set=st.executeQuery("select * from student");
		while(set.next()) {
			System.out.println(set.getInt(1)+ " --> "+set.getString(2)+" --> "+
			set.getDouble(3)+" --> "+set.getInt(4));
		}
		
	}
	
	public void deleteStudent(int roll) throws ClassNotFoundException, SQLException {
		PreparedStatement ps= connect().prepareStatement("delete from student where id= ? ");
		ps.setInt(1, roll);
		if (roll != 0) {
			int res=ps.executeUpdate();
			System.out.println("--------"+roll+" is deleted successfully------");
		}else
			System.out.println("enter valid student id....");
	}
	
	public void updateStudent(int roll, Student s) throws ClassNotFoundException, SQLException {
		PreparedStatement ps=connect().prepareStatement("update student set sname=?, marks=?, age=? where id=?");
		
		String name=s.getName();
		double marks=s.getMarks();
		int age=s.getAge();
		
		ps.setString(1, name);
		ps.setDouble(2, marks);
		ps.setInt(3, age);
		ps.setInt(4, roll);
		
		int res=ps.executeUpdate();
		System.out.println(roll +" is updated successfully !!!");
	}
	
	public void viewStudent(int r) throws ClassNotFoundException, SQLException {
		Statement st= connect().createStatement();
		PreparedStatement ps= connect().prepareStatement("select * from student where id= ?");
		ps.setInt(1, r);
		ResultSet rs=ps.executeQuery();
		if ( r != 0) {
			if (rs.next()) {
		        System.out.println(
		            rs.getInt("id") + " | " +
		            rs.getString("sname") + " | " +
		            rs.getDouble("marks") + " | " +
		            rs.getInt("age")
		        );
		    } 
			else {
		        System.out.println("No student found with roll: " + r);
		        }
			}
		}

}
