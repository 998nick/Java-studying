package application.exerciseUnderAvg;

import java.util.Scanner;

import entities.exerciseUnderAvg.UnderAvg;

public class UnderAvgReader {
	
	public static UnderAvg[] underAvgReader(Scanner sc, int n) {
		
       UnderAvg[] vect = new UnderAvg[n];
		
		for(int i = 0; i < vect.length; i++) {
			System.out.println("Digite um numero: ");
			double numb = sc.nextDouble();
			vect[i] = new UnderAvg(numb);
		}
		
	 return vect;
	}

}
