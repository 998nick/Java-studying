package entities;

public class BankAccountCreation {
	
	private String name;
	private int accountNumber;
	private double totalValue;
	
	//sobrecarga ruim
	public BankAccountCreation (String name, int accountNumber,double totalValue) {
		this.name = name;
		this.accountNumber = accountNumber;
		this.totalValue = totalValue;
		
	}
	
	public BankAccountCreation () {
		super();
	}
	

	public void setName(String name) {
		this.name = name;
	}
	
	public void setAccountNumber(int accountNumber) {
		this.accountNumber = accountNumber;
	}
	
	public void setAccountValue(double depositValue) {
		this.totalValue += depositValue;
	}
	
	public void setWithdraw(double withdraw) {
		this.totalValue -= withdraw + 5;
	}
	
	public String getName() {
		return this.name;
	}
	
	public int getAccountNumber() {
		return this.accountNumber;
	}
	
	public double getAccountValue() {
		return this.totalValue;
	}
	
	@Override
	public String toString() {
		return "Account:" + this.accountNumber + ", Holder: " + this.name + ", Balance: $" + String.format("%.2f", this.totalValue)+ "\n";
	}
	

		
}
