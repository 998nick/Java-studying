package entities.exercisePairNum;

public class PairNumber {
	
	private int value;

	public PairNumber(int value) {
		super();
		this.value = value;
	}

	public int getValue() {
		return value;
	}

	public void setValue(int value) {
		this.value = value;
	}
	
	public boolean isPair() {
		return value % 2 ==  0;
	}
	

}
