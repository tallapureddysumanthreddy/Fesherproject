package com.tap.demo;

import java.util.Scanner;

public class ConsecutiveLongestSubArrayLength {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		int n = sc.nextInt();
		int [] arr = new int[n];
		for(int i=0;i<arr.length;i++) {
			arr[i]=sc.nextInt();
		}
		int count=1;
		int longestLength=0;
		for(int i=0;i<arr.length-1;i++) {
			if(arr[i+1]-arr[i]==1) {
				count++;
			}
			else {
				if(count>longestLength) {
					longestLength=count;
				}
				count=1;
			}
		}
		if(count>longestLength) {
			longestLength=count;
		}
		System.out.println(longestLength);
	}

}
