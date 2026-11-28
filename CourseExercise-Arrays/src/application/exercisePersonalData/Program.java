package application.exercisePersonalData;

import java.util.Locale;
import java.util.Scanner;

import entities.exercisePersonalData.PersonalData;

public class Program {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.US);
		
		System.out.println("Quantas pessoas seram digitadas? ");
		int n = sc.nextInt();
		
		
		PersonalData[] vect = ReaderVectPersonalData.vect(sc, n);
		
		//menor altura
		double lowest = ExecuterVectPersonalData.lowest(vect);
		System.out.printf("Menor altura: %.2f\n", lowest);
		
		//maior altura
		double highest = ExecuterVectPersonalData.highest(vect);
		System.out.printf("Maior altura: %.2f\n", highest);
		
		//media altura mulheres
	    double avgWomen = ExecuterVectPersonalData.avgWomen(vect); 
		System.out.printf("Media das alturas das mulheres: %.2f\n", avgWomen);
		
		//qtd de homens
		int qtdMan = ExecuterVectPersonalData.qtdMan(vect);
		System.out.println("Numero de homens: " + qtdMan);
		
	}

}
