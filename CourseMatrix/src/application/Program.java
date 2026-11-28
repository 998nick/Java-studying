package application;

import java.util.Arrays;
import java.util.Scanner;

import entities.Matrix;

public class Program {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		int n = sc.nextInt();
		
		Matrix [][] matrix = ReaderMatrix.CreateMatrix(sc, n);
		int [] newMatrix = ExecuterMatrix.diagonal(n, matrix);
		
        System.out.println("Main diagonal: " + Arrays.toString(newMatrix));
		System.out.println("Negative numbers: " + ExecuterMatrix.negativeNumber(matrix));
		
		sc.close();
	
		
		/*	//main diagonal
		for(int i = 0; i < n;) {
			for (int j = 0; j < n;) {
				newMatrix[i] = matrix[j][i].getValue();
				j++;
				i++;
			}
			
		}
		*/
		
		
	}

}