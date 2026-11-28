package application;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import entities.Product;

public class Program {
	
	public static void main (String args[]) {
		
		String directoryPath = "/home/nicole/Documentos/Projetos/projetos-eclipse/CourseExercise-File";
		File path = new File(directoryPath.concat("/products.csv"));
		
		
	    try(BufferedReader br = new BufferedReader(new FileReader(path))){
	    	List<Product> list = new ArrayList<>();
	    	
	    	String line = br.readLine();
	    	
	    	while (line != null) {
	    		String[] product = line.split(",");
	    		
	    			String name = product[0].trim();
	    			double value = Double.valueOf(product[1].trim());
	    			int qtd = Integer.valueOf(product[2].trim());
	    			
	    			
	    			list.add(new Product(name, value, qtd));
	    			
	    		
	    		line = br.readLine();
	    	}
	    	
	    	File subFile = new File(directoryPath.concat("/out/"));
	    	subFile.mkdir();
	    	
	    	File updatedFile = new File(subFile.getAbsolutePath(), "summary.csv");
	    	updatedFile.createNewFile();
	    	
	    	BufferedWriter bw = new BufferedWriter(new FileWriter(updatedFile));
	    	
	    	for(Product item : list) {
	    		double updatedValue = item.updatedPrice();
	    		 bw.write(item.getName() + "," + String.valueOf(updatedValue));
	    		 bw.newLine();
	    		
	    	}
	    	
	    	bw.close();
	    	
	    	
	    } catch(IOException e) {
	    	e.printStackTrace();
	    	System.out.println("Error: " + e.getMessage());
	    }
	}
    		
 }




/*list.add(new Product(name, Double.parseDouble(value), Integer.parseInt(qtd)));*/