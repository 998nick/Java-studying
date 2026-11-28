package entities;

public class Product {
	
	String name;
	double value;
	int qtd;
	
	
	public Product(String name, double value, int qtd) {
		this.name = name;
		this.value = value;
		this.qtd = qtd;
	}


	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}


	public double getValue() {
		return value;
	}


	public void setValue(double value) {
		this.value = value;
	}


	public int getQtd() {
		return qtd;
	}


	public void setQtd(int qtd) {
		this.qtd = qtd;
	}

	public double updatedPrice() {
		return value * qtd;
	}

	@Override
	public String toString() {
		return "Product [name=" + name + ", value=" + value + ", qtd=" + qtd + "]";
	}
	
	
	
	

}
