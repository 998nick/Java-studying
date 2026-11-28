package application.exercisePairNum;

import java.util.Locale;
import java.util.Scanner;

import entities.exercisePairNum.PairNumber;

public class Program {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.US);
		
		int qtdPair =0;
		
		System.out.println("Quantos numeros voce vai digitar? ");
		int n = sc.nextInt();
		
		PairNumber[] vect = new PairNumber[n];
		
		for(int i = 0; i < vect.length; i++) {
		  System.out.print("Digite um numero: ");
		  int pair = sc.nextInt();
		  vect[i] = new PairNumber(pair);
		}
		
		//retorna e soma pares
		 System.out.print("Numeros pares: ");
		for (PairNumber numb : vect ) {
			if(numb.isPair()) {
				System.out.print(numb.getValue() + " ");
				qtdPair++;
			}
		}
		 System.out.printf("\nQuantidade de pares: %d ", qtdPair);
		
	
		sc.close();
	}

}
