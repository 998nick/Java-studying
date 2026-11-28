package application.exerciseOlder;

import entities.exerciseOlder.Older;

public class ExecuteVectOlder {
	
	public static String olderName(Older[] vect) {
		int older = 0;
		String olderName = "";
		
		for(int i = 0; i < vect.length; i++) {
			if(vect[i].getAge()  > older) {
				older =  vect[i].getAge();
				olderName = vect[i].getName();
			}
		}
		
		
		return olderName;
	}

}
