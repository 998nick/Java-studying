package application;

import java.util.InputMismatchException;
import java.util.Locale;
import java.util.Scanner;
import model.entities.Account;
import model.exceptions.DomainException;

public class Program {
	
	public static void main(String args[]) {
		
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.US);
		
		
		System.out.println("Enter account data: ");
		
		try {
		System.out.println("Number:");
		int number = sc.nextInt();
		
		System.out.println("Holder: ");
		String holder = sc.next();
		
		System.out.println("Initial Balance: ");
		double balance = sc.nextDouble();
		
		System.out.println("Withdraw Limit: ");
		double withdrawLimit = sc.nextDouble();
		
		Account account = new Account(number, holder, balance, withdrawLimit);
		
		System.out.println("Enter amount for withdraw: ");
		double withdraw = sc.nextDouble();
	
		account.withdraw(withdraw);
		
		System.out.print("New balance: ");
		System.out.print(String.format("%.2f", account.getBalance()));
		
		}
		catch (InputMismatchException e) {
			System.out.println("Invalid input");
		}
		catch (DomainException e){
			System.out.println("Withdraw error: " + e.getMessage());
			
		} finally {
			sc.close();
		}
			
		
	}

}
