package application;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

import entities.IndividualPerson;
import entities.LegalPerson;
import entities.Person;

public class Program {
	
	public static void main(String args[]) {
		
		
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.US);
		
		List<Person> list = new ArrayList();
		
		String name;
		double annualIncome = 0;
		double sum = 0.00;
		
		System.out.println("Enter the number of tax payers: ");
		int n = sc.nextInt();
		
		for(int i = 1; i <= n; i++) {
			
			System.out.println("Tax payer " + i +"# data: ");
		    System.out.println("Individual or Company (i/c)? ");
		    char ch = sc.next().charAt(0);
		    
		    if(ch == 'i') {
		    	System.out.println("Name: ");
		    	name = sc.next();
		    	
		    	System.out.println("Annual Income: ");
		    	annualIncome = sc.nextDouble();
		    	
		    	System.out.println("Health expenses: ");
		    	double healthExpenses = sc.nextDouble();
		    	
		    	list.add(new IndividualPerson(name, annualIncome, healthExpenses));
		    	
		    } else if(ch == 'c') {
		    	System.out.println("Name: ");
		    	name = sc.next();
		    	
		    	System.out.println("Annual Income: ");
		    	annualIncome = sc.nextDouble();
		    	
		    	System.out.println("Number of employees: ");
		    	int employeesNumber = sc.nextInt();
		    	
		    	list.add(new LegalPerson(name, annualIncome, employeesNumber));
		    }
		
	}
		
	    System.out.println("TAX PAID: ");
	    for(Person person : list) {
	    	System.out.println(person.getName() + " $" + String.format("%.2f", person.taxValue()));
	    }
	    
	    System.out.print("TOTAL TAXES: ");
	    for(Person person : list) {
	    	
	    	sum += person.taxValue();
	    	
	}
	    
	    System.out.printf("$" +  String.format("%.2f", sum));

  }
}
