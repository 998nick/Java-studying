package application;

import java.util.Locale;
import java.util.Scanner;

import entities.EmployeeData;


public class Program {
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.US);
		
		EmployeeData  data = new EmployeeData();
	
		
		
		System.out.println("Name:");
		data.name = sc.nextLine();
		System.out.println("Gross Salary:");
		data.salary = sc.nextDouble();
		System.out.println("Tax:");
		data.tax = sc.nextDouble();
		
		System.out.print(data.NetSalary());
		
		System.out.println();
		
		System.out.println("How much do you want to increase the salary: ");
		double percentage = sc.nextDouble();
		
		data.SalaryIncrease(percentage);
		System.out.printf("Updated Salary: %.2f", data.salary);
		
		
		sc.close();
		
	}


}
