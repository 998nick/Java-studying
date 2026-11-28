package application;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

import entities.Employee;

public class Program {

	public static void main(String[] args) {
	
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.US);
		
		double percentage = 0;
		int confirmId = 0;
		
		System.out.println("How many employees will be registered? ");
		int n = sc.nextInt();
		
		List<Employee> list = ListReader.CreateList(sc, n);
		
		System.out.println("Enter the employee ID that will have a salary increase: ");
		confirmId = sc.nextInt();
		
		System.out.println("Enter the percentage: ");
		percentage = sc.nextDouble();
		
		
		ListExecuter.Exits(list, false, confirmId, percentage);
		
		System.out.println("List of Employees: ");
		
		for(Employee x : list) {
			System.out.println(x.getid() + ", " + x.getName() + ", " + x.getSalary());
		}
		
		sc.close();
	}

}
