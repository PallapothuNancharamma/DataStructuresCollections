package com.Arrays;

import java.util.Scanner;

public class RemoveDuplicatesFromArray {

	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		System.out.println("enter the array size:");
		int n=s.nextInt();
		char[] arr=new char[n];
		System.out.println("enter the array elements:");
		for(int i=0;i<n;i++) {
			arr[i]=s.next().charAt(0);
		}
		boolean visited[]=new boolean[n];
		for(int i=0;i<n;i++) {
			if(visited[i]) {
				continue;
			}
			for(int j=i+1;j<n;j++) {
				if(arr[i]==arr[j]) {
					visited[j]=true;
				}
			}
		}
		for(int i=0;i<n;i++) {
			if(!visited[i]) {
				System.out.print(arr[i]+" ");
			}
		}

	}

}
