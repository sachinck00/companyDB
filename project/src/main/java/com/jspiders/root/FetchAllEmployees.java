package com.jspiders.root;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import com.jspiders.tables.Employee;

public class FetchAllEmployees {
	public static List<Employee> fetchAll(Session ses) {

        Query<Employee> q = ses.createQuery("select e from Employee e", Employee.class);

        List<Employee> list = q.getResultList();

        return list;
    }
}
