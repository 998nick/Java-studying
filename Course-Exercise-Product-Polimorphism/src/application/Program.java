package application;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

import entities.ImportedProduct;
import entities.Product;
import entities.UsedProduct;

public class Program {
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.US);
		
		
		DateTimeFormatter format = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		List<Product> list = new ArrayList();
		
		System.out.println("Enter the number of products: ");
		int n = sc.nextInt();
		
		
		for(int i = 1; i <= n; i++) {
			System.out.println("Product data " + i + "# ");
			
			System.out.println("Common, used or imported (c/u/i)?");
			char ch = sc.next().charAt(0);
			
			if(ch == 'i') {
				System.out.println("Name: ");
				String name = sc.next();
				
				System.out.println("Price: ");
				double price = sc.nextDouble();
				
				System.out.println("Custom fee: ");
				double fee = sc.nextDouble();
				
				Product imported = new ImportedProduct(name, price, fee);
				list.add(imported);
				
				
			} else if (ch == 'c') {
				System.out.println("Name: ");
				String name = sc.next();
				
				System.out.println("Price: ");
				double price = sc.nextDouble();
				
		
				Product product = new Product(name, price);
				list.add(product);
				
			} else if(ch == 'u') {
				System.out.println("Name: ");
				String name = sc.next();
				
				System.out.println("Price: ");
				double price = sc.nextDouble();
				
				System.out.println("Manufacture date: (DD/MM/YYY)");
				String date = sc.next();
				
				LocalDate manufacture = LocalDate.parse(date, format);
				
				
				Product used = new UsedProduct(name, price, manufacture);
				list.add(used);
			}
	
		}
		
		System.out.println("PRICE TAGS: ");
		for(Product product : list) {
			System.out.println(product.priceTag());
			
		}
		
	}

}
