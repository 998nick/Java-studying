package br.com.nicole.terceiro_projeto_api.entity;

public class EmployeeData extends Object{
	
	@Override
	public String toString() {
		return "EmployeeData [name=" + name + ", salary=" + salary + ", tax=" + tax + ", percentual=" + percentual
				+ "]";
	}
	
	private String name;
	private double salary;
	private double tax;
	private double percentual;

	public EmployeeData(String name, double salary, double tax, double percentual) {
		this.name = name;
		this.salary = salary;
		this.tax = tax;
		this.percentual = percentual;
	}

	
	public String getNetSalary() {
		
		double reduced = salary - tax;
		return "Employee: " + name + " Salary: " + String.format("%.2f", reduced) ;
	}
	
	public String getSalaryIncrease() {
	 
		double  percentual = salary * this.percentual / 100;
		
		 salary = salary + percentual - tax;
		 
		 return "Updated Salary:" + String.format("%.2f", salary);
	}

}
