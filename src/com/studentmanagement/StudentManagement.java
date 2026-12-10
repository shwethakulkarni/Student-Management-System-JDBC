package com.studentmanagement;

import java.util.InputMismatchException;
import java.util.Scanner;
import java.util.List;
public class StudentManagement 
{
	private StudentDAO studentDAO = new StudentDAO();
	private Scanner sc;
	public StudentManagement(Scanner sc)
	{
		this.sc=sc;
	}
	public boolean validateName(String name) 
	{
		return name.matches("[a-zA-Z ]+")&&!name.trim().isEmpty();
	}
	public void addStudent()
	{
		   int id = 0;
		    while (id <= 0)
		    {
		        try
		        {
		            System.out.println("Enter the student ID");
		            id = sc.nextInt();
		            if (id <= 0)
		            {
		                System.out.println("Invalid ID! Try again.");
		                continue;
		            }
		            Student existingStudent = studentDAO.getStudentById(id);

		            if (existingStudent != null)
		            {
		                System.out.println("ID already exists! Try a new one.");
		                id = 0;
		            }
		        }
		        catch (InputMismatchException e)
		        {
		            System.out.println("Enter numbers only!");
		            sc.nextLine();
		            id = 0;
		        }
		    }
		    sc.nextLine();
		    String name;
		    while (true)
		    {
		        System.out.println("Enter the name");
		        name = sc.nextLine();
		        if (validateName(name))
		        {
		            break;
		        }
		        System.out.println("Enter alphabets only!");
		    }
		    int age = 0;
		    while (age <= 0)
		    {
		        try
		        {
		            System.out.println("Enter the age of student:");
		            age = sc.nextInt();

		            if (age <= 0)
		            {
		                System.out.println("Invalid age. Try again.");
		            }
		        }
		        catch (InputMismatchException e)
		        {
		            System.out.println("Please enter numbers only.");
		            sc.nextLine();
		        }
		    }
		    sc.nextLine();
		    System.out.println("Enter the course");
		    String course = sc.nextLine();
		    Student s = new Student(id, name, age, course);
		    boolean added = studentDAO.addStudent(s);
		    if (added) {
		        System.out.println("Student added successfully!");
		    } else {
		        System.out.println("Student could not be added. Please check the student ID or database.");
		    }
		    
		}
	public void viewStudents()
	{
		List<Student> studentList = studentDAO.getAllStudents();
		if(studentList.isEmpty())
		{
			System.out.println("No student found in datatbase.");
		}
		else
		{
			for(Student s: studentList)
			{
				s.getDetails();
			}
		}
	}
	public Student searchStudents(int id)
	{
	    Student s = studentDAO.getStudentById(id);

	    if (s != null)
	    {
	        System.out.println("Student " + id + " is found");
	        s.getDetails();
	        return s;
	    }

	    System.out.println("Student " + id + " not found");
	    return null;
	}
	public void updateStudent(int id)
	{
		Student s = studentDAO.getStudentById(id);
		if (s == null)
		{
		    System.out.println("Student " + id + " not found!");
		    return;
		}
			String newName="";
			int newAge=0;
			String newCourse="";
				int choice=0;
				do 
				{
					System.out.println("What you want update? 1. Name 2. Age 3. Course 4. Update all fields 5. Back to Main Menu \n Enter your choice");
					try
					{
					    choice = sc.nextInt();
					    sc.nextLine();

					    if (choice < 1 || choice > 5)
					    {
					        System.out.println("Invalid choice! Enter a number between 1 and 5.");
					        continue;
					    }
					}
					catch (InputMismatchException e)
					{
					    System.out.println("Please enter numbers only!");
					    sc.nextLine();
					    continue;
					}
					boolean updated;
					switch(choice)
					{
					case 1:
					    while (true)
					    {
					        System.out.println("Enter the student name");
					        newName = sc.nextLine();

					        if (validateName(newName))
					        {
					            s.setName(newName);
					            break;
					        }
					        else
					        {
					            System.out.println("Enter alphabets only!");
					        }
					    }
					   updated = studentDAO.updateStudent(s);
					    if (updated)
					    {
					        System.out.println("Student name updated successfully!");
					    }
					    else
					    {
					        System.out.println("Unable to update student!");
					    }
					    break;
					case 2:
						while(newAge<=0)
						{
							try
							{
								System.out.println("Enter the age of student: ");
								newAge=sc.nextInt();
								if(newAge<=0)
								{
									System.out.println("Invalid age. Try again");
								}
								else
								{
									s.setAge(newAge);
									 updated = studentDAO.updateStudent(s);
									if (updated)
									{
									    System.out.println("Student age updated successfully!");
									}
									else
									{
									    System.out.println("Unable to update student!");
									}
								}
							}
							catch(InputMismatchException Exception)
							{
								System.out.println("Please enter numbers only");
								sc.nextLine();
							}
						}
						sc.nextLine();
					break;
					case 3:
						while (true)
						{
						    System.out.println("Enter the course:");
						    newCourse = sc.nextLine().trim();

						    if (!newCourse.isEmpty())
						    {
						        break;
						    }

						    System.out.println("Course cannot be empty! Try again.");
						}
						s.setCourse(newCourse);
					     updated = studentDAO.updateStudent(s);
					    if (updated)
					    {
					        System.out.println("Student course updated successfully!");
					    }
					    else
					    {
					        System.out.println("Unable to update student!");
					    }
					    break;
					case 4:
					    newAge = 0;
					    while (true)
					    {
					        System.out.println("Enter the student name");
					        newName = sc.nextLine();
					        if (validateName(newName))
					        {
					            s.setName(newName);
					            break;
					        }
					        else
					        {
					            System.out.println("Enter alphabets only!");
					        }
					    }
					    while (newAge <= 0)
					    {
					        try
					        {
					            System.out.println("Enter the age of student:");
					            newAge = sc.nextInt();

					            if (newAge <= 0)
					            {
					                System.out.println("Invalid age. Try again");
					            }
					            else
					            {
					                s.setAge(newAge);
					            }
					        }
					        catch (InputMismatchException e)
					        {
					            System.out.println("Please enter numbers only");
					            sc.nextLine();
					        }
					    }
					    sc.nextLine();
					    while (true)
					    {
					        System.out.println("Enter the course:");
					        newCourse = sc.nextLine().trim();

					        if (!newCourse.isEmpty())
					        {
					            break;
					        }

					        System.out.println("Course cannot be empty! Try again.");
					    }
					    s.setCourse(newCourse);
					    updated = studentDAO.updateStudent(s);
					    if (updated)
					    {
					        System.out.println("All student details updated successfully!");
					    }
					    else
					    {
					        System.out.println("Unable to update student!");
					    }
					    break;
					}
					}   while (choice != 5);
				}
	public void deleteStudent(int id)
	{
	    Student s = studentDAO.getStudentById(id);

	    if (s == null)
	    {
	        System.out.println("Student " + id + " not found!");
	        return;
	    }

	    boolean deleted = studentDAO.deleteStudent(id);

	    if (deleted)
	    {
	        System.out.println("Student details deleted successfully!");
	    }
	    else
	    {
	        System.out.println("Unable to delete student!");
	    }
	}
}
