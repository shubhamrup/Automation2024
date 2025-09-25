package com.CoreJavaWeek1;

public class Nestedif {

	public static void main(String[] args) {
	    int age =22;
	    int weight =60;
		
		//22>=18
		if(age>=18)       //outer if
		{
			System.out.println("age>=18");
			
			// 60>=50
			if(weight>=50)       //inner if  or nested if
			{
				System.out.println("eligible for blood donation: weight>=50");
			}
			else
			{
				System.out.println("not eligible for blood donation: weight<50");
			}				
		}
		else 
		{
			System.out.println("not eligible for blood donation: age<18");
		}
				
	}
}