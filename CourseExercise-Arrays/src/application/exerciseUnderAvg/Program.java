package application.exerciseUnderAvg;

import java.util.Locale;
import java.util.Scanner;

import entities.exerciseUnderAvg.UnderAvg;

public class Program {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.US);
		
		System.out.println("Quantos elementos vai ter no vetor? ");
		int n = sc.nextInt();
		
		UnderAvg[] vect = new UnderAvg[n];
		
	   vect = UnderAvgReader.underAvgReader(sc, n);
	   double media = UnderAvgExecuter.underAvgExecuterSum(vect);
		
		System.out.println("Media do vetor:  " + media);
		
		System.out.println("Elementos abaixo da média: ");
		UnderAvgExecuter.underAvgExecuterAvg(vect, media);
		
	
		sc.close();

	}

}
