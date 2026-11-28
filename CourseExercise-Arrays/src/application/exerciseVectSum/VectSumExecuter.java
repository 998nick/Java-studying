package application.exerciseVectSum;

import entities.exerciseVectSum.VectSum;

public class VectSumExecuter {
	
	public static VectSum[] executeVect(int n, VectSum[] vectA, VectSum[] vectB) {
		VectSum[] vectNew = new VectSum[n];
		
		for(int i = 0; i < vectNew.length; i++) {
			vectNew[i] = new VectSum(vectA[i].getValue() + vectB[i].getValue());
			
		}
		
		System.out.println("Vetor resultante: ");
		
		for(int i = 0; i < vectNew.length; i++) {
			System.out.println(vectNew[i].getValue());
		}
		
		
		return vectNew;
	}

}
