package application.exerciseAvgPair;
import java.util.Scanner;
import entities.exercisesAvgPair.AvgPair;

public class AvgReader {
	
	public static AvgPair[] Vect (Scanner sc, int n) {
		
		AvgPair[] vect = new AvgPair[n];
		
		for(int i = 0; i < vect.length; i++) {
			System.out.println("Digite um numero: ");
			int numb = sc.nextInt();
			vect[i] = new AvgPair(numb);
		}
		
		return vect;
	}

}
