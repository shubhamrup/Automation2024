package com.CoreJavaWeek1;

public class Assignment1 {

	int empid;
	String empName;
	
		public void display()
		{
		System.out.println(empid);
		System.out.println(empName);
		
	}
public static void main(String arg[]) {
	
	
	Assignment1 s1 =new Assignment1();
	
	s1.display();
s1.empid=1;
s1.empName="shubham";
s1.empid=2;
s1.empName="Omkar";

s1.display();
}}