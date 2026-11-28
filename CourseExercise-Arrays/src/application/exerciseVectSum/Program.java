package application.exerciseVectSum;
import java.util.Arrays;
import java.util.Scanner;

import entities.exerciseVectSum.VectSum;

public class Program {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Quantos valores cada vetor terá: ");
		int n = sc.nextInt();
		
		VectSum[] vectA = new VectSum[n];
		VectSum[] vectB = new VectSum[n];
		VectSum[] vectNew = new VectSum[n];
		
		vectA = VectSumReader.readVect(sc, n, "A");
		vectB = VectSumReader.readVect(sc, n, "B");
		vectNew = VectSumExecuter.executeVect(n, vectA, vectB);
	    
		sc.close();

	}

}
