package com.jspiders.root;

import java.util.List;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;


import com.jspiders.tables.Employee;

public class TestCFG {
	public static void main(String[] args) {
		Scanner scn = new Scanner(System.in);
		Configuration conf=new Configuration();
		conf.configure();
		SessionFactory sf = conf.buildSessionFactory();
		Session ses = sf.openSession();
		Transaction t=ses.beginTransaction();
		
		List<Employee> list=null;
		boolean res = false;
		int row = 0;
		System.out.println("Select Operation from below as listed  :\n "
				+ "1.Add employee \n "
				+ "2.Get employee based on ID\n "
				+ "3.Delete employee based on id \n "
				+ "4. fetchAll Employees \n "
				+ "5.get employee based on name\n "
				+ "6. get employee by phone number \n "
				+ "7.get all phone numbers \n "
				+ "8.Login using Username and Password \n "
				+ "9.Login using Email and Password \n"
				+ "10.Update employee");
		
		int choice = scn.nextInt();
		switch(choice) 
		{
			case 1: 
			row  = AddEmployeeToDB.addEmployee(ses, t);
			if(row>0) {
				System.out.println(res+" added successfully");
			} else {
				System.out.println("failed to add");
			}
			break;
			
			case 2:
			System.out.println("Enter the employee id want to search : ");
			int id  = scn.nextInt();
			Employee emp = FetchEmployee.fetch(id , ses);
			if(emp==null) {
				System.out.println("Employee not exist. provide valid id ....");
			}
			else {
				System.out.println(emp);
			}
			break;
			
			case 3:
				System.out.println("Enter the employee id want to delete : ");
				int did  = scn.nextInt();
				DeleteEmployee.delete(did, ses, t);
			break;
			
			case 4: 
			    list=FetchAllEmployees.fetchAll(ses);
				System.out.println(list);
			break;
			
			case 5:
				scn.nextLine();
				System.out.println("Enter the name of the employee to fetch : ");
				String name = scn.nextLine();
				list = FetchEmployeeByNames.fetch(name, ses);
				System.out.println(list);
				break;
				
			case 6: 
			System.out.println("Enter the phone number of the employee to fetch : ");
			long ph = scn.nextLong();
			list = FetchEmployeeByPhone.fetch(ph, ses);
			System.out.println(list);
			break;
			
			case 7: 
			list=FetchAllEmployees.fetchAll(ses);
			System.out.println();
			System.out.println("Empname"+"-------"+"phone");
			for(Employee e : list) {
				System.out.println(e.getName() + "\t " + e.getPhone());
			}
			break;
			
			case 8:
				scn.nextLine();
				System.out.println(" Login using Username and Password ");
				System.out.println("Enter the user name : ");
				String user = scn.nextLine();
				System.out.println("Enter the password : ");
				String pwd = scn.nextLine();
				res = ValidateUserWithPassword.validate(user, pwd, ses);
				if(res) {
					System.out.println("Login successfull");
				} else {
					System.out.println("Login failed");
				}
			break;
			
			case 9:
				scn.nextLine();
				System.out.println(" Login using Email and Password ");
				System.out.println("Enter the email  : ");
				String email = scn.nextLine();
				System.out.println("Enter the password : ");
				String p = scn.nextLine();
				 res = ValidateEmailWithPassword.validate(email, p, ses);
				if(res) {
					System.out.println("Login successfull");
				} else {
					System.out.println("Login failed");
				}
			break;
			
			case 10:
				System.out.println("Enter the Id of that employee to update");
				int empid = scn.nextInt();
				res = UpdateEmployee.update(ses , t , empid);
				if(res) {
					System.out.println("updated successfully");
				}else {
					System.out.println("Employee not found");
				}
			break;
				
			default: System.out.println("enter valid choice");
		}
		
		scn.close();
		
		
		
	}
}
