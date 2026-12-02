package com.tap.demo;

import java.util.Scanner;

public class Empyra {
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		String s= sc.nextLine();
		System.out.println(AddingDotAfterTwoAndThreeDigits(s));
	}
	public static String AddingDotAfterTwoAndThreeDigits(String s) {
		 String empty="";
		 int two=0;
		 int threecount=0;
		 int twocount=0;
		 for(int i=0;i<s.length();i++) {
			if(threecount==3) {
				empty='.'+empty;
				threecount=0;
			}
			else if(twocount==5){
				empty='.'+empty;
				twocount=0;
			}
			empty=s.charAt(i)+empty;
			threecount++;
			twocount++;
		}
		return empty;
	}

}
