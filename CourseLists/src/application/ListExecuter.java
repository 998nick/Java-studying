package application;

import java.util.List;

import entities.Employee;

public class ListExecuter {
	
	public static Boolean Exits(List<Employee> list, boolean exits, int confirmId, double percentage) {
		
		for(Employee x : list) {
			if(confirmId == x.getid()) {
				double newSalary = x.getSalary();
				newSalary += (x.getSalary() * percentage) / 100;
				
				x.setSalary(newSalary);
				exits = true;
			}
		}
		
		if(!exits) {
			System.out.println("This id does not exist! ");
		}
		
		
		return exits;
		
	}

}
