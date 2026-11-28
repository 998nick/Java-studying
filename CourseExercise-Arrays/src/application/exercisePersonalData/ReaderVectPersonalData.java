package application.exercisePersonalData;
import java.util.Scanner;
import entities.exercisePersonalData.PersonalData;

public class ReaderVectPersonalData {
	
	public static PersonalData[] vect(Scanner sc, int n) {
		
       PersonalData[] vect = new PersonalData[n];
		
		for(int i = 0; i < vect.length; i++) {
			System.out.println("Altura da "+ (i +1) +"a pessoa: ");
			double height = sc.nextDouble();
			System.out.println("Genero da "+ (i +1) +"a pessoa (M ou F): ");
			char gender = sc.next().charAt(0);
			
			vect[i] = new PersonalData(height, gender);
		}
		
		
		return vect;
	}

}
