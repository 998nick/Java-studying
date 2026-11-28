import java.util.Locale;
import java.util.Scanner;

void main () {
		
		Scanner sc  = new Scanner(System.in);
		sc.useLocale(Locale.US);
		
	    IO.println("Ler valor do Raio");
		
		double pi = 3.14159;
		
		double radius = sc.nextDouble();
		
		double circleArea = pi * radius * 2.0;
		
		System.out.printf("Area é: %.4f%n", circleArea);
		
		sc.close();
		
	}
	

