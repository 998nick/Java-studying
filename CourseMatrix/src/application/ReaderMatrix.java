package application;

import java.util.Scanner;

import entities.Matrix;

public class ReaderMatrix {
	
	public static Matrix[][] CreateMatrix(Scanner sc, int n) {
		
		Matrix [][] matrix = new Matrix[n][n];
		
		for(int i = 0; i < matrix.length; i++) {
			for (int j = 0; j < matrix[i].length; j++) {
				int value = sc.nextInt();
				matrix[i][j] = new Matrix(value);
			}
		}
		
		return matrix;
	}

}
