package application;

import java.util.Locale;
import java.util.Scanner;

import entities.BankAccountCreation;

public class Program {
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.US);
		
		BankAccountCreation bankAccount = new BankAccountCreation();
		
		double deposit;
		double withdraw;
		
		System.out.println("Enter account number: ");
		int accountNumber = sc.nextInt();
		bankAccount.setAccountNumber(accountNumber);
		
		
		System.out.println("Enter account holder: ");
		sc.nextLine();
		String name = sc.nextLine();
		bankAccount.setName(name);
		
		
		System.out.println("Is there an initial deposit (y/n)?");
		String decision = sc.nextLine();
		
		if (decision.equals("y")) {
			System.out.println("Enter initial deposit value: ");
			deposit = sc.nextDouble();
			bankAccount.setAccountValue(deposit);
		}
		System.out.println(bankAccount.toString());
		
		System.out.println("Enter deposit value: ");
		deposit = sc.nextDouble();
		bankAccount.setAccountValue(deposit);
		
		System.out.println(bankAccount.toString());
		
		System.out.println("Enter withdraw value: ");
		withdraw = sc.nextDouble();
		bankAccount.setWithdraw(withdraw);
		
		System.out.println(bankAccount.toString());
		
		sc.close();
		
	}
}
