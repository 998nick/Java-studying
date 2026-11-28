package application.exerciseHeight;

import java.util.Locale;
import java.util.Scanner;

import entities.exerciseHeight.Person;

public class Program {
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.US);
		
		System.out.println("Quantas pessoas seram digitadas? ");
		int n = sc.nextInt();
		
		Person[] vect = new Person[n];
	    int qtdUnder = 0;
	    double heightSum = 0;
		
		for (int i = 0; i < vect.length; i++) {
			System.out.println("Dados da " + (i+1)+ "a" + " pessoa: ");
			
			System.out.println("Nome: ");
			String name = sc.next();
			
			//sc.nextLine();
			
			System.out.println("Idade: ");
			int age = sc.nextInt();
			
			System.out.println("Altura: ");
			double height = sc.nextDouble();
			
			vect[i] = new Person(height, age, name);
			
			 if(vect[i].IsUnderAge()) {
				 qtdUnder++;
			 }
		}
		
		
		for(int i = 0; i < vect.length; i++) {
			heightSum += vect[i].getHeight();
		}
		
		System.out.printf("Altura média: %.2f \n", (heightSum / vect.length));
		
		System.out.println("Pessoas com menos de 16 anos: " + (qtdUnder * 100 / vect.length) + "%");
		
		
		for(Person person: vect) {
		 if(person.IsUnderAge() ) {
			 System.out.println(person.getName());
		 }
			
		}
		
		
		
		sc.close();

   }
}
