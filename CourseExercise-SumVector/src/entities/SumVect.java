package entities;

public class SumVect {
	
	private double value;

	public SumVect(double value) {
		super();
		this.value = value;
	}

	public double getValue() {
		return value;
	}

	public void setValue(double value) {
		this.value = value;
	}

	public static double sum(SumVect[] vect) {
		double total = 0;
		
		for(int i= 0; i < vect.length; i++) {
			total += vect[i].getValue();
		}
		return total;
	}
	
	public static double avarage(SumVect[] vect) {
		double total = 0;
		for(int i= 0; i < vect.length; i++) {
			total += vect[i].getValue();
		}
		
		return total;
	}
	

	@Override
	public String toString() {
		return value + " ";
	}
	
	
}
