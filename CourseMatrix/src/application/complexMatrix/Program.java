package application.complexMatrix;

import java.util.Scanner;

import entities.Matrix;

public class Program {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		int m = sc.nextInt();
		int n = sc.nextInt();
		
		Matrix[][] matrix = new Matrix[m][n];
		
		for(int i = 0; i < matrix.length; i++) {
			for(int j = 0; j < matrix[i].length; j++) {
				int value =  sc.nextInt();
				matrix[i][j] = new Matrix(value);
			}
		
		}
		
		System.out.print("Digite um numero: ");
		int position = sc.nextInt();
		
		for(int i = 0; i < matrix.length; i++) {
			for(int j = 0; j < matrix[i].length; j++) {
				
				if(position == matrix[i][j].getValue()) {
					System.out.println("Position: " + i + ","+ j);
					
					if (j != 0) {
						System.out.println("Left:" + matrix[i][j-1].getValue());
					}
					
					if ((j + 1) < matrix[j].length) {
						System.out.println("Right:" + matrix[i][j+1].getValue());
					}
					
					if (i != 0) {
						System.out.println("Up:" + matrix[i-1][j].getValue());
					}
					
					if ((i + 1) < matrix.length) {
						System.out.println("Down:" + matrix[i+ 1][j].getValue());
					}
					
			}
		
		}
		
		sc.close();

	}
 }

}
