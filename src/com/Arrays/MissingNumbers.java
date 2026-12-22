package com.Arrays;

import java.util.Arrays;
import java.util.Scanner;
//Misssing numbers in an array 
//Sort the Array
//Find Minimum and maximum

public class MissingNumbers {

	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		System.out.println("enter the array size:");
		int n=s.nextInt();
		int[] arr=new int[n];
		System.out.println("enter array elements");
		for(int i=0;i<n;i++) {
			arr[i]=s.nextInt();
		}
		int min=arr[0];
		int max=0;
		for(int i=0;i<n;i++) {
			if(arr[i]>max) {
				max=arr[i];
			}
			else if(arr[i]<min) {
				min=arr[i];
			}
		}
		for(int i=0;i<n;i++) {
			for(int j=0;j<n-i-1;j++) {
				if(arr[j]>arr[j+1]) {
					int temp=arr[j];
					arr[j]=arr[j+1];
					arr[j+1]=temp;
				}
			}
		}
		
		for(int i=min;i<max;i++) {
			boolean valid=false;
			for(int j=0;j<n;j++) {
				if(arr[j]==i) {
					valid=true;
					break;
				}
			}
			if(!valid) {
				System.out.println(i);
			}
		}
		
		

	}

}
