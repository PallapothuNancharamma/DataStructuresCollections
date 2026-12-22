package com.Map;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Scanner;

public class FrequencyOfStrings {

	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		System.out.println("enter the size:");
		int n=s.nextInt();
		String[] arr=new String[n];
		System.out.println("enter the strings");
		for(int i=0;i<n;i++) {
			arr[i]=s.next();
		}
		Map<String,Integer> map=new HashMap<>();
		for(int i=0;i<n;i++) {
			if(map.containsKey(arr[i])) {
				
				map.put(arr[i], map.get(arr[i])+1);
			}
			else {
				map.put(arr[i],1);
			}
		}
		System.out.println(map);
		
				
		
		

	}

}
