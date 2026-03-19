package com.jspiders.root;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import com.jspiders.tables.Employee;

public class ValidateUserWithPassword {
	public static boolean validate(String user , String pwd , Session ses)
	{
		Query<Employee> q=ses.createQuery("select e from Employee e where e.name=?1 and e.password=?2" , Employee.class);
		q.setParameter(1 , user);
		q.setParameter(2, pwd);
		List<Employee> l = q.getResultList();
		return l.size()==0;
	}
}
