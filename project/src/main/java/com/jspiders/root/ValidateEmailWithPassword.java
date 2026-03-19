package com.jspiders.root;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import com.jspiders.tables.Employee;

public class ValidateEmailWithPassword {
	public static boolean validate(String email , String pwd , Session ses)
	{
		Query<Employee> q=ses.createQuery("select e from Employee e where e.email=?1 and e.password=?2" , Employee.class);
		q.setParameter(1 , email);
		q.setParameter(2, pwd);
		List<Employee> l = q.getResultList();
		return l.size()==0;
	}
}
