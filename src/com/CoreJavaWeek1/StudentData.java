package com.CoreJavaWeek1;

public class StudentData {

	 int id;
	 String name;
	 
	 
	 public void display()
	 {
     System.out.println(id);
	 System.out.println(name);
	 }
	 
	public static void main(String[] args) {
	
  StudentData S1 = new StudentData();
  S1.id=101;
  S1.name="TEST"; 
  S1.display();
	}

}
