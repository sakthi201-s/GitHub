package com.example;

public class Product {
		 int Product_id;
		 String Product_name;
		 Double price;
		 int qty=0;
		Product()
		{
			
		}
		Product(int id,String name,Double price,int qty)
		{
			Product_id=id;
			Product_name=name;
			this.price=price;
			this.qty=qty;
		}
}
