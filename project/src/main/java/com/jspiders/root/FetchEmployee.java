package com.jspiders.root;

import org.hibernate.Session;

import com.jspiders.tables.Employee;

public class FetchEmployee {
	public static Employee fetch(int id , Session ses) {
        Employee emp = null;
        emp = ses.get(Employee.class, id);
        return emp;
    }
}
