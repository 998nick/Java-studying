package application.exerciseAvgPair;

import entities.exercisesAvgPair.AvgPair;

public class AvgExecuter {
	
	public static double SumAvg(AvgPair[] vect) {
		
		double sum = 0; 
		int qtd = 0;
		
		
		//media de pares
		for(int i = 0; i < vect.length; i++) {
			
			if(vect[i].getValue() % 2 == 0) {
				sum += vect[i].getValue();
				qtd++;
			}
			
		}	
		return sum / qtd;
	}
	

}
