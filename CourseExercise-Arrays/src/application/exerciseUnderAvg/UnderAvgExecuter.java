package application.exerciseUnderAvg;

import entities.exerciseUnderAvg.UnderAvg;

public class UnderAvgExecuter {
	
	public static double underAvgExecuterSum(UnderAvg[] vect) {
		
		double sum = 0;
		
		for(int i = 0; i < vect.length; i++) {
			sum += vect[i].getValue();
		}
				
		return  sum / vect.length;
	}
	
	public static void underAvgExecuterAvg(UnderAvg[] vect, double avg) {

		for(int i = 0; i < vect.length; i++) {
			
			if(vect[i].getValue() < avg) {
				System.out.println(vect[i].getValue());
			}
			
		}
		
	}
	

}
