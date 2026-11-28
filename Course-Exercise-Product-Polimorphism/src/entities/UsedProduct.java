package entities;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class UsedProduct extends Product {
	
	LocalDate manufactureDate;

	public UsedProduct(String name, Double price, LocalDate manifactureDate) {
		super(name, price);
		this.manufactureDate =  manifactureDate;
	}

	public LocalDate getManUfactureDate() {
		return manufactureDate;
	}

	public void setManifactureDate(LocalDate manufactureDate) {
		this.manufactureDate = manufactureDate;
	}
	
	@Override
	public String priceTag() {
		DateTimeFormatter format = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		
		return getName() +" (used) " + "$" + String.format("%.2f", getPrice()) + " (Manufacture date: " + manufactureDate.format(format) + ")";
	}
	
	

}
