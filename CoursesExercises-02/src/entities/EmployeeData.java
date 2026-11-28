package entities;

public class EmployeeData {
	
	public String name;
	public double salary;
	public double tax;
	
	
	public String NetSalary() {
		
		double reduced = salary - tax;
		return "Employee: " + name + " Salary: " + String.format("%.2f", reduced) ;
	}
	
	public void SalaryIncrease(double percentage) {
	 
		double percentual = salary * percentage / 100;
		
		 salary = salary + percentual - tax;
	}

}
