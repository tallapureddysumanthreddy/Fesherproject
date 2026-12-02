package com.tap.demo;

import java.util.Scanner;
import java.util.TreeSet;

public class RemovingDuplicates {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		String s =sc.nextLine();
		TreeSet<String> set = new TreeSet<String>();
		String [] arr = s.split(",");
		for(int i=0;i<arr.length;i++) {
			String [] arr1=arr[i].split("\\.");
			set.add(arr1[1]);
		}
		for(String o:set) {
			System.out.println(o);
		}
	}

}
