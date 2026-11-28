package application.exercisePersonalData;

import entities.exercisePersonalData.PersonalData;

public class ExecuterVectPersonalData {
	
	//menor altura
	public static double lowest(PersonalData[] vect) {
		
		double lowest = vect[0].getHeight();
		for(int i = 0; i < vect.length; i++) {
			if(vect[i].getHeight() < lowest) {
				lowest = vect[i].getHeight();
			}
		}
		
		return lowest;
	}
	
	public static double highest(PersonalData[] vect) {
		
		double highest = 0;
		
		for(int i = 0; i < vect.length; i++) {
			if(vect[i].getHeight() > highest) {
				highest = vect[i].getHeight();
			}
		}
		return highest;
	}
	
	public static double avgWomen(PersonalData[] vect) {
		double avg = 0;
		int qtdWomen = 0;
		
		for(int i = 0; i < vect.length; i++) {
			if(vect[i].getGender() == 'F') {
				avg += vect[i].getHeight();
				qtdWomen++;
			}
		}
		
		//tratamento nenhuma mulher
		double avgWomen = avg / qtdWomen;
		
		if(Double.isNaN(avgWomen)) {
			avgWomen = 0.0;
		}
		
		return avgWomen;
	}
	
	public static int qtdMan(PersonalData[] vect) {
		int qtdMan = 0;
		
		for(int i = 0; i < vect.length; i++) {
			if(vect[i].getGender() == 'M') {
				qtdMan++;
			}
		}
		return qtdMan;
	}

}
