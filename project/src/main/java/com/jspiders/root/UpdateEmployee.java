package com.jspiders.root;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.jspiders.tables.Employee;

public class UpdateEmployee {
	public static boolean update(Session ses , Transaction t , int id)
	{
		Scanner scn=new Scanner(System.in);
		Employee e = FetchEmployee.fetch(id, ses);
		if(e!=null)
		{
			System.out.println("1.setname\n2.setSalary\n3.setPhone\n4.setEmail\n5.serRole\n6.setPassword\n\n");
			System.out.println("Enter the choice \n");
			int choice =  scn.nextInt();
			scn.nextLine();
			switch(choice)
			{
			case 1:
				System.out.println("Enter the name of employee :  ");
				String name = scn.nextLine();
				e.setName(name);
			break;
			
			case 2:
				System.out.println("Enter the salary of "+e.name+" : ");
				double sal = scn.nextDouble();
				e.setSalary(sal);
			break;
			
			case 3:
				System.out.println("Enter the phone of "+e.name+" : ");
				long ph = scn.nextLong();
				e.setPhone(ph);
				scn.nextLine();
			break;
			
			case 4:
				System.out.println("Enter the email of "+e.name+" : ");
				String email = scn.nextLine();
				e.setEmail(email);
			break;
			
			case 5:
				System.out.println("Enter the job role of "+e.name+" : ");
				String role = scn.nextLine();
				e.setDesignation(role);
			break;
			
			case 6:
				System.out.println("Enter the password of  : ");
				String pwd = scn.nextLine();	
				e.setPassword(pwd);
			break;
			}
			
			t.commit();
			scn.close();
			return true;
		}
		else {
			return false;
		}
	}
}
