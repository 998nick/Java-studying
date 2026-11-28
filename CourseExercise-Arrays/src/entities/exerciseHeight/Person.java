package entities.exerciseHeight;

public class Person {

	private String name;
	private double height;
	private int age;
	
	
	public Person(double height, int age, String name) {
		super();
		this.height = height;
		this.age = age;
		this.name = name;
	}


	public double getHeight() {
		return height;
	}


	public void setHeight(double height) {
		this.height = height;
	}


	public int getAge() {
		return age;
	}


	public void setAge(int age) {
		this.age = age;
	}
	
	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}
	
	
	public boolean IsUnderAge() {
		return age < 16;
	}
	
	
	
	
	
}
