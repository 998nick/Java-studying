package entities;

public class IndividualPerson extends Person {
	
private double healthExpenses;
	
	public IndividualPerson(String name, double annualIncome, double healthExpenses) {
	   super(name, annualIncome);
	   this.healthExpenses = healthExpenses;
	}

	@Override
	public double taxValue() {
		double taxValue = 0; 
		
		if(annualIncome < 20000) {
			taxValue = (annualIncome * 0.15) - (healthExpenses * 0.50);
		} else if (annualIncome >= 20000) {
			taxValue = (annualIncome * 0.25) - (healthExpenses * 0.50);
		}
		
		return taxValue;
	}

}
