package com.jspiders.root;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.jspiders.tables.Employee;

public class DeleteEmployee {
	public static void delete(int id, Session ses , Transaction t) 
	{
        Employee emp = ses.get(Employee.class, id);

        if (emp != null) {
            ses.delete(emp);
            System.out.println("Employee deleted successfully");
        } else {
            System.out.println("Employee not found");
        }

        t.commit();
    }
}
