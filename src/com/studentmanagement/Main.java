package com.studentmanagement;
import java.util.InputMismatchException;
import java.util.Scanner;
public class Main 
{
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);
		StudentManagement sm=new StudentManagement(sc);		
		for(;;)
		{
			System.out.println("1.Enter new student\n 2.Display\n 3.Search Student\n 4.Update\n 5.Delete\n 6.Exit\n");
			int choice=0;
			try 
			{
				choice=sc.nextInt();
			}
			catch(InputMismatchException Exception )
			{
				System.out.println("Invalid input! Enter valid number");
				sc.nextLine();
			}
			switch(choice)
			{
				case 1:sm.addStudent();
				break;
				case 2:sm.viewStudents();
				break;
				case 3:
				    int searchid = 0;

				    while (searchid <= 0)
				    {
				        try
				        {
				            System.out.println("Enter the student ID you want to search");
				            searchid = sc.nextInt();

				            if (searchid <= 0)
				            {
				                System.out.println("Invalid ID! Try again");
				            }
				        }
				        catch (InputMismatchException e)
				        {
				            System.out.println("Enter numbers only");
				            sc.nextLine();
				        }
				    }

				    sc.nextLine();
				    sm.searchStudents(searchid);
				    break;
				case 4:
				    int updateid = 0;

				    while (updateid <= 0)
				    {
				        try
				        {
				            System.out.println("Enter the student ID you want to update");
				            updateid = sc.nextInt();

				            if (updateid <= 0)
				            {
				                System.out.println("Invalid ID! Try again");
				            }
				        }
				        catch (InputMismatchException e)
				        {
				            System.out.println("Enter numbers only!");
				            sc.nextLine();
				        }
				    }

				    sc.nextLine();
				    sm.updateStudent(updateid);
				    break;
				case 5:
				    int delid = 0;

				    while (delid <= 0)
				    {
				        try
				        {
				            System.out.println("Enter the student ID you want to delete");
				            delid = sc.nextInt();

				            if (delid <= 0)
				            {
				                System.out.println("Invalid ID! Try again");
				            }
				        }
				        catch (InputMismatchException e)
				        {
				            System.out.println("Enter numbers only");
				            sc.nextLine();
				        }
				    }

				    sc.nextLine();
				    sm.deleteStudent(delid);
				    break;
				    case 6:System.exit(0);
				break;
				default :System.out.println("Enter the valid choice...");
				break;		
			}	
		}
	}
}

