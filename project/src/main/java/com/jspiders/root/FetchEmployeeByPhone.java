package com.jspiders.root;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import com.jspiders.tables.Employee;

public class FetchEmployeeByPhone {
	public static List<Employee> fetch(long ph , Session ses)
	{
		Query<Employee> q=ses.createQuery("select e from Employee e where phone=?1",Employee.class);
		q.setParameter(1,ph);
		List<Employee> li=q.getResultList();
		return li;
	}
}
