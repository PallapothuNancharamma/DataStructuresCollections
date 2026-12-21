package com.Arrays;

import java.util.Scanner;

public class FrequencyOfElements {

	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		System.out.println("enter the array size");
		int n=s.nextInt();
		char[] arr=new char[n];
		System.out.println("enter array elements:");
		for(int i=0;i<n;i++) {
			arr[i]=s.next().charAt(0);	
		}
		int count=0;
		boolean[] visited=new boolean[n];
		for(int i=0;i<n;i++) {
			count=0;
			if(visited[i]) {
				continue;
			}
			for(int j=i;j<n;j++) {
				if(arr[i]==arr[j]) {
					count++;
					visited[j]=true;
				}
			}
			
			System.out.println(arr[i]+" => "+count);
			
		}
		

	}

}
