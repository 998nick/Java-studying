package application.exerciseApprovedStudents;

import java.util.Scanner;

import entities.exerciseApprovedStudents.Students;

public class ReaderStudentsVect {
	
	public static Students[] studentsVect(Scanner sc, int n) {
		
		Students[] vect = new Students[n];
		
		for(int i = 0; i < vect.length; i++) {
			System.out.println("Digite o nome, primeira e segunda nota do " + (i+ 1) + "o aluno");
			String name = sc.next();
			double firstGrade = sc.nextDouble();
			double secondGrade = sc.nextDouble();
			vect[i] = new Students(name, firstGrade, secondGrade);
		}
		
		
		return vect;
	}

}
