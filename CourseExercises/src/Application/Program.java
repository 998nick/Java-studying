package Application;

import java.util.Locale;
import java.util.Scanner;

import Entities.RectangleValues;

public class Program {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.US);
		
		RectangleValues value = new RectangleValues();
		
		System.out.println("Enter the rectangle width and height: ");
		value.width = sc.nextDouble();
		value.height = sc.nextDouble();
		
		
		System.out.println(String.format("Area: %.2f", value.Area()));
		System.out.println(String.format("Perimeter: %.2f", value.Perimeter()));
		System.out.println(String.format("Diagonal: %.2f", value.Diagonal()));
		
		sc.close();

	}

}
