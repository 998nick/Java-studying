package model.services;

public class PaypalService implements OnlinePaymentService{
	
	 
	public double paymentFee(double amount) {
		double tax;
		return tax = amount * 2.0 / 100;
		
	}
	
	public double interest (double amount, int month) {
		 double tax;
		 return tax = amount * 1.0  * month / 100;
	}

}
