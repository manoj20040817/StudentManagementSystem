package com.studentmanagement;

import java.util.Scanner;

import java.util.ArrayList;












public class StudentManagementSystem 
{
	
	public static void displayMenu() 
	{

		System.out.println("==================================");
		System.out.println("   STUDENT MANAGEMENT SYSTEM");
		System.out.println("==================================");
		System.out.println("1. Add Student");
		System.out.println("2. Display Students");
		System.out.println("3. Search Student");
		System.out.println("4. Update Student");
		System.out.println("5. Delete Student");
		System.out.println("6. Exit");
	
		
	}
	
	
	public static void main(String[] args) 
	{
		
		
		Scanner sc = new Scanner(System.in);
		
		StudentService service = new StudentService();
		
		ArrayList<Student> studentList = new ArrayList<>();
		
		while(true) 
		{
			
			displayMenu();
		
			System.out.println("Enter your choice: ");
			int choice = sc.nextInt();
		
			if (choice == 1)
			{
				service.addStudent(sc);
			}
			else if (choice == 2) 
			{
				service.displayStudents();
				
			}
			
			
			else if (choice == 3)	
			{
				service.searchStudent(sc);
			}
			
			
			else if (choice == 4) 	
			{
				service.updateStudent(sc);
			}
		
			
			else if (choice == 5)
			{
				service.deleteStudent(sc);
			}
			
			
			else if (choice == 6)
			{
				System.out.println("Thank you for using Student Management System");
				sc.close();
				System.exit(0);
				break;
			}
			else
			{
				System.out.println("Invalid Choice");
			}
		
		
//			StudentService service = new StudetService();
		
		
		
	    
		}
	}
	
	
	

	
	
	
}
