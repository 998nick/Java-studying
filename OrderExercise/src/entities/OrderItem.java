package entities;

public class OrderItem {
	
	private int quantity;
	private double price;
	private Product product;
	

	public OrderItem(int quantity, Product product ) {
		this.quantity = quantity;
		this.price = product.getPrice();
		this.product = product;
	}

	public int getQuantity() {
		return quantity;
	}

	public double getPrice() {
		return price;
	}
	
	public double subTotal() {
		return this.price * this.quantity;
	}
	
	@Override
	public String toString() {
		return product.getName() + ", $" + price + ", quantity: " + quantity + ", subtotal: "+  subTotal();
	}

	
	

}
