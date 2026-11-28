package application.exerciseApprovedStudents;

import entities.exerciseApprovedStudents.Students;

public class ExecuterStudents {
	
	public static void studentName(Students[] vect) {
		
		for(int i = 0; i < vect.length; i++) {
			if((vect[i].getFirstGrade() + vect[i].getSecondGrade()) / 2 >= 6) {
				System.out.println(vect[i].getName());
			}
	    }

	}

}
