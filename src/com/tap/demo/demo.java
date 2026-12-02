package com.tap.demo;
import java.util.Scanner;

public class demo {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number ");
		String s ="sumanthreddy";
		bye b = 1;
		int c = 10;
		int n = sc.nextInt();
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
