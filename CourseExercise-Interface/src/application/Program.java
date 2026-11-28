package application;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.Scanner;

import model.entities.Contract;
import model.entities.Installments;
import model.services.ContractService;
import model.services.PaypalService;

public class Program {
	
	public static void main(String args[]) {
		
		
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.US);
		
		DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		
		System.out.println("Enter contract data: ");
		
		
		System.out.print("Number: ");
		int number = sc.nextInt();
		System.out.print("Data (dd/mm/yyyy): ");
		String date = sc.next();
		LocalDate contractDate = LocalDate.parse(date, fmt);
		System.out.print("Contract value: ");
		double totalValue = sc.nextDouble();

		Contract contract = new Contract(number, contractDate, totalValue);
		
		
		System.out.print("Enter installments amount: ");
		int months = sc.nextInt();
		
		ContractService service = new ContractService(new PaypalService());
		service.processContract(contract, months);
		
		System.out.println("Installments: ");
		for(Installments installment : contract.getInstallments()) {
			System.out.println(installment);
		}
		
		sc.close();
		
		
	}

}
