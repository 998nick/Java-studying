package application.exerciseVectSum;
import java.util.Scanner;
import entities.exerciseVectSum.VectSum;

public class VectSumReader {
	
	
	public static VectSum[] readVect(Scanner sc, int n, String name) {
		VectSum[] vectA = new VectSum[n];
		
		System.out.println("Digite os valores do vetor "+name+": ");
	      for(int i = 0; i < vectA.length; i++) {
	    	  int valueA = sc.nextInt();
	    	  vectA[i] = new VectSum(valueA);
	      }
		
		return vectA;
	}
	
	
	

}
