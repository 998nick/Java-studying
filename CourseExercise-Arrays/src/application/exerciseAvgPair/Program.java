package application.exerciseAvgPair;

import java.util.Locale;
import java.util.Scanner;

import entities.exercisesAvgPair.AvgPair;

public class Program {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.US);
		
		System.out.println("Quantos elementos vai ter o vetor? ");
		int n = sc.nextInt();
		
		AvgPair[] vect = AvgReader.Vect(sc, n);
		
		double sum = AvgExecuter.SumAvg(vect);
		
		if(sum > 0) {
			System.out.println("Media dos pares: " + sum);
		} else {
			System.out.println("Nenhum numero par");
		}
		
		
		
		sc.close();

    }
	
}	
	
