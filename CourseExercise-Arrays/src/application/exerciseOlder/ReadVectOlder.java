package application.exerciseOlder;

import java.util.Scanner;

import entities.exerciseOlder.Older;

public class ReadVectOlder {
	
	public static Older[] vectOlder(Scanner sc, int n ) {
		
		Older[] vect = new Older[n];
		
		for(int i = 0; i < vect.length; i++) {
			System.out.println("Digite os dados da " + (i + 1) + "a primeira pessoa: ");
			System.out.print("Nome: ");
			String name = sc.next();
			System.out.print("Idade: ");
			int age = sc.nextInt();
			
			vect[i] = new Older(name, age);
		}
		
		return vect;
	}

}
