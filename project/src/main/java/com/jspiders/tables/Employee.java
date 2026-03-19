package com.jspiders.tables;

public class Employee {
	@Override
	public String toString() {
		return "Employee [empno=" + empno + ", name=" + name + ", phone=" + phone + ", email=" + email
				+ ", designation=" + designation + ", salary=" + salary + ", password=" + password + "]";
	}
	public int empno;
	public String name;
	public long phone;
	public String email;
	public String designation;
	public double salary;
	public String password;
	public int getEmpno() {
		return empno;
	}
	public void setEmpno(int empno) {
		this.empno = empno;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public long getPhone() {
		return phone;
	}
	public void setPhone(long phone) {
		this.phone = phone;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getDesignation() {
		return designation;
	}
	public void setDesignation(String designation) {
		this.designation = designation;
	}
	public double getSalary() {
		return salary;
	}
	public void setSalary(double salary) {
		this.salary = salary;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	
}
