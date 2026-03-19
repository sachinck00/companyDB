package com.jspiders.root;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.jspiders.tables.Employee;


public class AddEmployeeToDB {
	public static int addEmployee(Session ses, Transaction t) {
		int row = 0;
		Scanner scn=new Scanner(System.in);
		System.out.println("Enter the number of employees want to insert into database  : ");
		int num = scn.nextInt();
		scn.nextLine();
		for(int i=0;i<num;i++)
		{
			Employee e = new Employee();
			
			System.out.println("Enter the name of employee :  ");
			String name = scn.nextLine();
			e.setName(name);

			System.out.println("Enter the salary of "+name+" : ");
			double sal = scn.nextDouble();
			e.setSalary(sal);
			
			System.out.println("Enter the phone of "+name+" : ");
			long ph = scn.nextLong();
			e.setPhone(ph);
			scn.nextLine();
			
			System.out.println("Enter the email of "+name+" : ");
			String email = scn.nextLine();
			e.setEmail(email);
			
			System.out.println("Enter the job role of "+name+" : ");
			String role = scn.nextLine();
			e.setDesignation(role);
			
			System.out.println("Enter the password of  : ");
			String pwd = scn.nextLine();	
			e.setPassword(pwd);
			
	        row= (Integer)ses.save(e);
			if(row>0) {
				continue;
			}else {
				System.out.println("Failed to add");
				scn.close();
				return row;
			}		
		}
		t.commit();
		scn.close();
		
		return row;
	}
}
