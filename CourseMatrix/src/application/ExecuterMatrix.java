package application;

import entities.Matrix;

public class ExecuterMatrix {
	
	public static int negativeNumber(Matrix[][] matrix) {
		
		int qtd = 0;
		
		for(int i = 0; i < matrix.length; i++) {
			for (int j = 0; j < matrix[i].length; j++) {
				if(matrix[j][i].getValue() < 0) {
					qtd++;
				}
				
				
			}
		}
		
		return qtd;
	}
	
	public static int[] diagonal(int n, Matrix[][] matrix) {
		int [] newMatrix = new int[n];
		
		for(int i=0; i < n; i++) {
			newMatrix[i] = matrix[i][i].getValue();
		}
		
		return newMatrix;
	}

}
