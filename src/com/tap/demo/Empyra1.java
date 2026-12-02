package com.tap.demo;

import java.util.Scanner;

public class Empyra1 {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		String s = sc.nextLine();
		System.out.println(SeperatingByEveryTwoDots(s));
	}
	
	public static String SeperatingByEveryTwoDots( String s) {
		String empty="";
		int count=0;
		for(int i=s.length()-1;i>=0;i--) {
			if(count==2) {
				empty='.'+empty;
				count=0;
			}
			empty=s.charAt(i)+empty;
			count++;
		}
		return empty;
	}

}
