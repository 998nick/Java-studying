package application;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import entities.Employee;

public class ListReader {
	
	public static List<Employee> CreateList (Scanner sc, int n) {
		
		int id = 0;
		double salary = 0.0;
		
		List<Employee> list = new ArrayList<>();
		
		for(int i = 0; i < n; i++) {
			System.out.println("Employee #"+ (i + 1));
			
			System.out.print("ID: ");
			id = sc.nextInt();
			
			sc.nextLine();
			
			System.out.print("Name: ");
			String name = sc.nextLine();
			
		
			System.out.print("Salary: \n");
			salary = sc.nextDouble();
			
			list.add(new Employee(id, name, salary));
		
		}
		
		
		return list;
	}
	

}
