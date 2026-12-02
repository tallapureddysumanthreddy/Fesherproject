package com.tap.demo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

class Employee implements Comparable<Employee>{
	private int id;
	private String name;
	private String email;
	private long phone;
	private float salary;
	public void setId(int id) {
		this.id=id;
	}
	public int getId() {
		return id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public long getPhone() {
		return phone;
	}
	public void setPhone(long phone) {
		this.phone = phone;
	}
	public float getSalary() {
		return salary;
	}
	public void setSalary(float salary) {
		this.salary = salary;
	}
	@Override
	public String toString() {
		return id+"   "+name+"   "+email+"   "+phone+"   "+salary;
	}
	@Override
	public int compareTo(Employee e2) {
		Employee e1 = this;
		Integer i1 = e1.getId();
		Integer i2 = e2.getId();
		int idcomparision=i1.compareTo(i2);
		if(idcomparision !=0) {
			return idcomparision;
		}
			String s1= e1.getName();
			String s2= e2.getName();
			return s1.compareTo(s2);
	}
}

public class ComparableProblem {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter number of employees");
		int n= sc.nextInt();
		sc.nextLine();
		
		ArrayList<Employee> al = new ArrayList<Employee>();
		
		for(int i=0; i<n;i++) {
			System.out.println("Enter employee "+(i+1)+" details");
		Employee e = new Employee();
		String details= sc.nextLine(); // 2,pujitha,pujitha@gmail.com,9398516631,30000
		String [] arr = details.split(",");
		e.setId(Integer.parseInt(arr[0]));
		e.setName(arr[1]);
		e.setEmail(arr[2]);
		e.setPhone(Long.parseLong(arr[3])); 
		e.setSalary(Float.parseFloat(arr[4]));
		al.add(e);
		}
		Collections.sort(al);
		for(Employee m:al)
		System.out.println(m);
	}

}
