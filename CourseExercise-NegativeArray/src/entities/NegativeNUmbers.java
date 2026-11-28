package entities;

public class NegativeNUmbers {
	
	private int values;

	public NegativeNUmbers(int values) {
		this.values = values;
	}

	public int getValues() {
		return values;
	}

	public void setValues(int values) {
		this.values = values;
	}

	@Override
	public String toString() {
		if(this.values<0) {
			return  values + "\n";
		}else {
			return "";
		}
		
	}
	

}
