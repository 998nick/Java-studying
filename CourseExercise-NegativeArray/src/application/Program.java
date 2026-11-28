package application;
import java.util.Locale;
import java.util.Scanner;
import entities.NegativeNUmbers;

public class Program {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.US);
		
		
		System.out.println("Quantos numeros voce quer digitar? ");
		
	
		int n = sc.nextInt();
		NegativeNUmbers[] vect = new NegativeNUmbers[n];
		
		for(int i = 0; i<vect.length; i++) {
			System.out.println("Digite um número: ");
			int numb = sc.nextInt();
			vect[i] = new NegativeNUmbers(numb);
		}
		
		
		System.out.println("Numeros negativos:");
		
		for(int i = 0; i<vect.length; i++) {
			System.out.print(vect[i]);
		}
			
		
		sc.close();
	}

}
