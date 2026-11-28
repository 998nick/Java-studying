package application.exerciseOlder;

import java.util.Locale;
import java.util.Scanner;

import entities.exerciseOlder.Older;

public class Program {
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.US);
		
		System.out.println("Quantas pessoas voce vai digitar? ");
		int n = sc.nextInt();
		
		
		Older[] vect = ReadVectOlder.vectOlder(sc, n);
		String olderName = ExecuteVectOlder.olderName(vect);
		
		System.out.println("Pessoa mais velha: " + olderName);
		
		sc.close();
		
	}

}
