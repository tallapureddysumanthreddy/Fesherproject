package com.tap.demo;

import java.util.Comparator;
import java.util.Scanner;
import java.util.TreeSet;

class Demo1 implements Comparator<Product>{
	@Override
	public int compare(Product p1, Product p2) {
		Float i1 = p1.getProduct_price();
		Float i2 = p2.getProduct_price();
		return i1.compareTo(i2);
	}
}

class Demo2 implements Comparator<Product>{
	@Override
	public int compare(Product p1, Product p2) {
		Float i1 = p1.getProduct_price();
		Float i2 = p2.getProduct_price();
		return -1* (i1.compareTo(i2));
	}
}

class Demo3 implements Comparator<Product>{
	@Override
	public int compare(Product p1, Product p2) {
		Integer i1 = p1.getProduct_id();
		Integer i2 = p2.getProduct_id();
		return i1.compareTo(i2);
	}
}

class Demo4 implements Comparator<Product>{
	@Override
	public int compare(Product p1, Product p2) {
		Integer i1 = p1.getProduct_id();
		Integer i2 = p2.getProduct_id();
		return -1 * (i1.compareTo(i2));
	}
}

class Demo5 implements Comparator<Product>{
	@Override
	public int compare(Product p1, Product p2) {
		Float i1 = p1.getProduct_ratings();
		Float i2 = p2.getProduct_ratings();
		return  (i1.compareTo(i2));
	}
}

class Demo6 implements Comparator<Product>{
	@Override
	public int compare(Product p1, Product p2) {
		Float i1 = p1.getProduct_ratings();
		Float i2 = p2.getProduct_ratings();
		return -1* (i1.compareTo(i2));
	}
}

class Product{
	private int  product_id;
	private String product_name;
	private float product_price;
	private float product_ratings;
	public int getProduct_id() {
		return product_id;
	}
	public void setProduct_id(int product_id) {
		this.product_id = product_id;
	}
	public String getProduct_name() {
		return product_name;
	}
	public void setProduct_name(String product_name) {
		this.product_name = product_name;
	}
	public float getProduct_price() {
		return product_price;
	}
	public void setProduct_price(float product_price) {
		this.product_price = product_price;
	}
	public float getProduct_ratings() {
		return product_ratings;
	}
	public void setProduct_ratings(float product_ratings) {
		this.product_ratings = product_ratings;
	}
	@Override
	public String toString() {
		return product_id+"   "+product_name+"   "+product_price+"   "+product_ratings;
	}
}
public class ComparatorProblem {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Enter the opttion that you want to sort: \n1. sort based on price[assending order]"
				+ "\n2. sort based on price[descending order]"
				+ "\n3. sort based on product_id[assending order]"
				+ "\n4. sort based on product_id[descending order]"
				+ "\n5. sort based on ratings[assending order]"
				+ "\n6. sort based on ratings[descending order]");
		Demo1 d1 = new Demo1();
		Demo2 d2 = new Demo2();
		Demo3 d3 = new Demo3();
		Demo4 d4 = new Demo4();
		Demo5 d5 = new Demo5();
		Demo6 d6 = new Demo6();
		Scanner sc = new Scanner(System.in);
		int option = sc.nextInt();
		TreeSet set=null;
		switch(option) {
		case	1: 
			set = new TreeSet <Product>(d1);
			break;
		case	2: 
			set = new TreeSet <Product>(d2);
			break;
		case	3: 
			set = new TreeSet <Product>(d3);
			break;
		case	4: 
			set = new TreeSet <Product>(d4);
			break;
		case	5: 
			set = new TreeSet <Product>(d5);
			break;
		case	6: 
			set = new TreeSet <Product>(d6);
			break;
		default: 
			System.out.println("Enter valid option");
		}
		System.out.println("Enter the number of products");
		int n = sc.nextInt();
		sc.nextLine();
		
		for(int i=0; i<n;i++) {
			System.out.println("Enter the product"+(i+1)+" details");
			String details= sc.nextLine();
			String [] arr= details.split(",");
			Product p = new Product();
			int id=Integer.parseInt(arr[0]);
			String name= arr[1];
			float price=Float.parseFloat(arr[2]);
			float rating = Float.parseFloat(arr[3]);
			p.setProduct_id(id);
			p.setProduct_name(name);
			p.setProduct_price(price);
			p.setProduct_ratings(rating);
			set.add(p);
		}
		for(Object m: set) {
		System.out.println(m);
		}
	}

}
