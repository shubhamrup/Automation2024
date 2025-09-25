package com.CoreJavaWeek1;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

public class Mapexample {

	public static void main(String[] args) {
		
		Map<Integer, String> map = new HashMap<>();
	
		map.put(1, "Shubham");
		map.put(2, "omkar");
		map.put(1, "om");
	
	for(Map.Entry<Integer, String> entry : map.entrySet())
	{
		System.out.println(entry.getKey());
	}
//	 +" " + entry.getValue());
	}

}
