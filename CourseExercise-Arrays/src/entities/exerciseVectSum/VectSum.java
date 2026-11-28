package entities.exerciseVectSum;

public class VectSum {
	
	private int value;
	
	public VectSum(int value) {
		this.value = value;
	}

	public int getValue() {
		return this.value;
	}
	
	public void setValue(int value) {
		this.value = value;
	}

	@Override
	public String toString() {
		return value + " ";
	}
	
	
}
