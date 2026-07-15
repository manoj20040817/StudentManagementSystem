package com.studentmanagement;

import java.util.ArrayList;

import java.util.Scanner;

public class StudentService
{
	
    ArrayList<Student> studentList = new ArrayList<>();
    
    
   public void addStudent(Scanner sc)
   {
		System.out.println("Enter the Student ID: ");
		   
		int id = sc.nextInt();
   
		sc.nextLine();
   
		System.out.println("Enter the student Name: ");
   
		String name = sc.nextLine();
   
   
   
		System.out.println("Enter the Student Age: ");
		int age = sc.nextInt();
   
		Student student = new Student(id,name,age);
   
		studentList.add(student);
   
		System.out.println("\nStudent Added Successfully!");
   
		student.displayStudent();
   }
    
    
  public void displayStudents()
  {
	  if(studentList.isEmpty()) 
		{
			System.out.println("Nno Students Found");
			
		}
		
		else
		{
			
			for(Student student : studentList) 
			{
				
				student.displayStudent();
				System.out.println();
				
			}
		}
	  
  	}
  
  
  	public void searchStudent(Scanner sc) 
  	{
  		System.out.println("Enter Student ID to Search: ");
		
		int searchId = sc.nextInt();
		
		boolean found = false;
		 
		for(Student student : studentList)
		{
			if(student.id == searchId)
			{
				student.displayStudent();
				
				found = true;
				break;
			}
		}
		
		if(!found)
		{
			
			System.out.println("Student Not Found!!!");
		}
	
  		
  	}
   
   
  	public void updateStudent(Scanner sc)
  	{
  		System.out.println("Enter Student ID to Update: ");
		
		int updateId = sc.nextInt();
		sc.nextLine();
		
		boolean found = false;
		
		for(Student student : studentList)
		{
			if(student.id == updateId) 
			{
				System.out.println("Enter New Name: ");
				
				student.name = sc.nextLine();
				
				System.out.println("Enter New Age: ");
				student.age = sc.nextInt();
				
				
				System.out.println("\nStudent Updated Sucessfully!!");
				
				student.displayStudent();
				
				
				found = true;
				break;
				
			}
			
		}
		
		if(!found)
		{
			System.out.println("Student Not Found!!!");
		}
		
  	}
    
  	public void deleteStudent(Scanner sc)
  	{
  		System.out.println("Enter Student ID to Delete: ");
		int deleteId = sc.nextInt();
		
		boolean found = false;
		
		for(int i = 0; i< studentList.size();i++)
		{
			
			
			if(studentList.get(i).id == deleteId)
			{
				
				studentList.remove(i);
				System.out.println("\nStudent Deleted Sucessfully!!");
				
				found = true;
				
				break;
			
			}
		}
		
		if(!found)
		{
		System.out.println("Student Not Found!!!");
		
		}
				
  		
  	}
  	
  	
  	
  	
  	
	

}
