package com.tap.demo;

import java.util.Scanner;

public class SpecialCharactersReverseOrderPrinting {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		String s = sc.nextLine();
		for(int i=s.length()-1;i>=0;i--) {
			char c= s.charAt(i);
			if(Character.isLetterOrDigit(c)) {
				
			}
			else if(c!=' ') {
				System.out.print(c);
			}
		}
	}

}
