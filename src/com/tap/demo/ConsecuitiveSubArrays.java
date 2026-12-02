package com.tap.demo;

import java.util.Scanner;

public class ConsecuitiveSubArrays {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		int n= sc.nextInt();
		int [] arr = new int[n];
		for(int i=0;i<arr.length;i++) {
			arr[i]=sc.nextInt();
		}
		ConsecuitiveSubArrays(arr);
	}
	public static void ConsecuitiveSubArrays(int [] arr) {
		for(int i=0;i<arr.length-1;i++) {
			if(arr[i+1]-arr[i]==1) {
				System.out.print(arr[i]+" ");
			}
			else {
				System.out.println(arr[i]);
			}
		}
		System.out.println(arr[arr.length-1]);
	}

}
