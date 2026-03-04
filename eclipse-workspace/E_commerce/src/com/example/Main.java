package com.example;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
	static ArrayList<Product> product_detail=new ArrayList<>();
	static Scanner obj=new Scanner(System.in);
	static ArrayList<Product> cart_product=new ArrayList<>(); 
	public static void main(String[]args)
	{
		addProduct();
		addToCart();
		viewCart();
		
	}
	
	
	public static void addProduct()
	{
		System.out.println("enter the product id");
		int id=obj.nextInt();
		System.out.println("enter the product price");
		Double price=obj.nextDouble();
		System.out.println("enter the product name");
		String name=obj.next();
		System.out.println("enter the Quantity");
		int qty=obj.nextInt();
		product_detail.add(new Product(id,name,price,qty));
	}
	
	
	public static void updateQty(int id)
	{
		for(Product product:product_detail)
		{
			if(id==product.Product_id)
			{
				System.out.println("enter the Quantity");
				int qty=obj.nextInt();
				product.qty+=qty;
			}
		}
	}
	
	
	public static void addToCart()
	{
		
		for(Product product:product_detail)
		{
			System.out.println("Product id:"+product.Product_id+" Product name:"+product.Product_name+" Quantity:"+product.qty);
		}
		System.out.println("enter the product id");
		int id=obj.nextInt();
		System.out.println("enter the Quantity");
		int qty=obj.nextInt();
		for(Product product:product_detail)
		{
			if(id==product.Product_id)
			{
				int temp=product.qty;
				product.qty=qty;
				cart_product.add(product);
				product.qty=temp;
			}
		}
		
	}
	
	public static void viewCart()
	{
		for(Product product:cart_product)
		{
			System.out.println("Product id:"+product.Product_id+" Quantity:"+product.qty);
		}
	}
	
}
