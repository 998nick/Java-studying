package application.exerciseApprovedStudents;

import java.util.Locale;
import java.util.Scanner;

import entities.exerciseApprovedStudents.Students;

public class Program {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.US);
		
		System.out.println("Quantos alunos seram digitados? ");
		int n = sc.nextInt();
		
		Students[] vect = ReaderStudentsVect.studentsVect(sc, n);
		
		System.out.println("Alunos aprovados: ");
		ExecuterStudents.studentName(vect);
	
  }
}
