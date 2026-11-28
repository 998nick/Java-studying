package application.exercisePosition;

import java.util.Locale;
import java.util.Scanner;

import entities.exercisePosition.Positions;

public class Program {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		double biggest = 0;
		int position = 0;
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.US);
		
		System.out.println("Quantos numeros voce vai digitar? ");
		int n = sc.nextInt();
		
		Positions[] vect = new Positions[n];
		
		for(int i = 0; i < vect.length; i++) {
			System.out.println("Digite um numero: ");
			double numb = sc.nextDouble();
			vect[i] = new Positions(numb);
		}
		
		for(int i = 0; i < vect.length; i++) {
				if( biggest < vect[i].getValue()) {
					biggest = vect[i].getValue();
					position = i;
					
				} 
		}
		
		System.out.println("Maior valor: " + biggest);
		System.out.println("Posicao de maior valor: " + position);
		
		
		sc.close();
	}

}
