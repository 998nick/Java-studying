package application;

import java.util.Locale;
import java.util.Scanner;

import entities.SumVect;

public class Program {

	public static void main(String[] args) {
	
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.US);
		
		System.out.println("Quantos numeros voce quer digitar? ");
		
		int n = sc.nextInt();
		SumVect[] vect = new SumVect[n];
		
		//captura
		for(int i = 0; i<vect.length; i++) {
			System.out.println("Digite um numero: ");
			double value = sc.nextDouble();
			vect[i] = new SumVect(value);
		}
		
		//imprime
		System.out.print("Valores: ");
		for(int i= 0; i < vect.length; i++) {
			System.out.print(vect[i]);
		}
		
		System.out.println();
		
		//soma
		System.out.print("Soma:");
		System.out.printf("%.2f", SumVect.sum(vect));
		
		System.out.println();
		
		//media
		System.out.print("Media:");
		System.out.printf("%.2f", SumVect.avarage(vect));
		
		

	}

}
