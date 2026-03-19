package com.jspiders.root;
class A{
	static int a = 10;
}
class B extends A{
	static int a = 20;
	
}
public class MainClass {
	public static void main(String[] args) {
		A aclass = new B();
		System.out.println(aclass.a);
	}
}
