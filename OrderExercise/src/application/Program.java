package application;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.Scanner;

import entities.Client;
import entities.Order;
import entities.OrderItem;
import entities.Product;
import entities.enums.OrderStatus;

public class Program {
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.US);
		
		DateTimeFormatter format = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		
		DateTimeFormatter formatTime = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
		
		System.out.println("Enter client data: ");
		
		System.out.print("Name: ");
		String clientName = sc.next();
		
		System.out.print("Email: ");
		String email = sc.next();
		
		System.out.print("Birth date (DD/MM/YYYY): ");
		String birthday = sc.next();
		
		
		Client client = new Client(clientName, email, LocalDate.parse(birthday, format));
		
		System.out.println("Enter order data: ");
		System.out.println("Status: ");
		String status = sc.next();
		
		System.out.println("How many items to this order? ");
		int n = sc.nextInt();
		
		LocalDateTime moment = LocalDateTime.now();
		
        Order order = new Order(moment, OrderStatus.valueOf(status));
		
		for(int i = 0; i < n; i++) {
			System.out.println("Enter" + (i+ 1)+"# "+ "item data: ");
			
			System.out.println("Product name: ");
			String productName = sc.next();
			
			System.out.println("Product price: ");
			Double price = sc.nextDouble();
			
			System.out.println("Product quantity: ");
			int quantity = sc.nextInt();
			
			Product product = new Product(productName, price);
			
			OrderItem orderItem= new OrderItem(quantity, product);
			order.addItem(orderItem);
		}
		
		System.out.println("ORDER SUMMARY: ");
		System.out.println("Order moment: " + order.getMoment().format(formatTime));
		System.out.println("Order status: " + order.getStatus());
		System.out.println("Client: " + client.getName() + "-" + "("+client.getBirthDate().format(format)+")"+ "-" + client.getEmail());
		System.out.println("Order items: ");
		
		for(OrderItem item  : order.getOrderItem()) {
			System.out.println(item);
			
		}
		
		System.out.println("Total: $" + order.total());
		
		
	
	}

}
