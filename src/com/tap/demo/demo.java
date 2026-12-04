package com.tap.demo;
import java.util.Scanner;

public class demo {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number ");
		int n = sc.nextInt();
		String p = "pujitha";
		String s = "sumanth Reddy";
		for (int i = 1; i<=n; i++) {
			for (int j=1;j<=n;j++) {
				if (i==1 || i ==n || j==1 || j==n) {
				System.out.print(j);
			}
				else {
					System.out.print(" ");
				}
			}
			System.out.println();
		}
	}
}
