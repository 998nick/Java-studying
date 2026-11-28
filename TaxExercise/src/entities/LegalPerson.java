package entities;

public class LegalPerson extends Person {
	
	private int employeeNumber;
	
	public LegalPerson(String name, double annualIncome, int employeeNumber) {
	   super(name, annualIncome);
	   this.employeeNumber = employeeNumber;
	}
;
	@Override
	public double taxValue() {
		double taxValue = 0;
		
		if(employeeNumber < 10) {
			taxValue = annualIncome * 0.16;
		} else if (employeeNumber >= 10) {
			taxValue = annualIncome * 0.14;
		}
		
		return taxValue;
	}
	

	

}
