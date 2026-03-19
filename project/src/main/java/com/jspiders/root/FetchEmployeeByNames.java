package com.jspiders.root;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import com.jspiders.tables.Employee;

public class FetchEmployeeByNames {
	public static List<Employee> fetch(String name , Session ses)
	{
		Query<Employee> q=ses.createQuery("select e from Employee e where e.name=?1" , Employee.class);
		q.setParameter(1 , name);
		List<Employee> l = q.getResultList();
		return l;
	}
}
