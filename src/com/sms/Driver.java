package com.sms;

import java.sql.SQLException;
import java.util.Scanner;

public class Driver {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		Scanner sc=new Scanner(System.in);
		
		boolean flag=true;
		StudentDao dao= new StudentDao();
		
		while(flag) {
			
			System.out.println();
			System.out.println("------- Student Management System -----------");
			System.out.println(" 1.add student\n 2.view all student\n 3.delete student\n 4.update student\n 5.view student by rollno\n 6.exit");
			System.out.println("Enter any 1 option");
			int ch=sc.nextInt();
			
			switch (ch) {
			case 1:
				int roll,age;
				String name;
				double marks;
				
				System.out.println("Enter rollno: ");
				roll=sc.nextInt();
				sc.nextLine();
				
				System.out.println("Enter name: ");
				name=sc.nextLine();
				
				System.out.println("Enter marks: ");
				marks=sc.nextDouble();
				
				System.out.println("Enter age: ");
				age=sc.nextInt();
				
				Student s=new Student(roll, name, marks, age);
				
				dao.addData(s);
				break;
				
			case 2:
				dao.viewAllStudents();
				break;
				
			case 3:
				int roll1;
				System.out.println("Enter student Id to delete: ");
				roll1=sc.nextInt();
				dao.deleteStudent(roll1);
				break;
				
			case 4:
				int r;
				System.out.println("Enter the student Id to update ???");
				r=sc.nextInt();
				sc.nextLine();
				
				System.out.println("Enter values to update: -------");
				System.out.println("enter name: ");
				String name1=sc.nextLine();
				
				System.out.println("enter marks: ");
				double m=sc.nextDouble();
				
				System.out.println("enter age: ");
				int a=sc.nextInt();
				
				Student s1= new Student(r, name1, m, a);
				dao.updateStudent(r,s1);
				break;
				
			case 5:
				System.out.println("Enter student id to get full details: ");
				int r2=sc.nextInt();
				dao.viewStudent(r2);
				break;
			case 6:
				System.out.println(".............Existing............");
				flag=false;
				break;

			default:
				System.out.println("enter valid choice.....");
				break;
			}
		}
	}
}
