package com.tap.demo;

import java.time.LocalDate;
import java.time.Period;
import java.util.Scanner;

public class DifferencesBetweenTwoDates {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
//		LocalDate today = LocalDate.now();
//		LocalDate birthdate = LocalDate.of(2000, 11,24 );
//		int years= Period.between(birthdate, today).getYears();
//		sc.nextLine();
	//	System.out.println(years);
		System.out.println("Enter format like: 2024-12-25");
		System.out.println("Enter starting date : ");
		String startdate=sc.nextLine();
		String [] sarr=startdate.split("-");
		System.out.println("Enter ending date: ");
		String edate= sc.nextLine();
		String [] earr= edate.split("-");
		
		LocalDate starting_date=LocalDate.of((int)Integer.parseInt(sarr[0]),(int) Integer.parseInt(sarr[1]), (int)Integer.parseInt(sarr[2]));
		LocalDate ending_date = LocalDate.of((int)Integer.parseInt(earr[0]),(int) Integer.parseInt(earr[1]),(int) Integer.parseInt(earr[2]));
		int year = Period.between(starting_date, ending_date).getYears();
		int months=Period.between(starting_date, ending_date).getMonths();
		int days= Period.between(starting_date, ending_date).getDays();
		System.out.println("years: "+year+" months: "+months+" days:"+days);
		System.out.println(year);
	}
}
