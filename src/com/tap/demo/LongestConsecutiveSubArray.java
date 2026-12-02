package com.tap.demo;

import java.util.Scanner;

public class LongestConsecutiveSubArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int [] arr =new int[n];
		for(int i=0;i<arr.length;i++) {
			arr[i]=sc.nextInt();
		}
		int ei=-1;
		int si=0;
		int maxlength=0;
		int count=1;
		for(int i=0;i<arr.length-1;i++) {
			if(arr[i+1]-arr[i]==1) {
				count++;
			}
			else {
				if(count>maxlength) {
					maxlength=count;
					ei=i;
				}
				count=1;
			}
		}
		if(count>maxlength) {
			maxlength=count;
			ei=arr.length-1;
		}
		si=ei-maxlength+1;
		for(int i=si;i<=ei;i++) {
			System.out.print(arr[i]+" ");
		}
	}
}
