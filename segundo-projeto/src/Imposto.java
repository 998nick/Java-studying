void main (
		) {
	
	Scanner sc = new Scanner(System.in);
	sc.useLocale(Locale.US);
	
	double salary = sc.nextDouble();
	double firstTax = 0;
	double secondTax = 0;
	double thirdTax = 0;
	double finalSalary = 0;
	double salaryDiscount = 0;
	
	
	if (salary > 2000.01) {
		
		finalSalary = salary;
				
		finalSalary -= 2000; //tirar isencao
			
		firstTax = 1000 * 8 / 100;
			
		finalSalary -= 1000;
			

			
     if(salary >= 3000.01) {	
        	  
	        	 if(salary <= 4500 ) {
	        		 secondTax = finalSalary * 18 / 100;
	        	 } else {
	        		 secondTax =  1500 * 18 / 100;
	        	 }
				
			}
         
       if(salary > 4500) {
        	 finalSalary -= 1500.00;
        		  thirdTax = finalSalary * 28 / 100;				
			 
			}
			
		
		salaryDiscount = firstTax + secondTax + thirdTax;
		System.out.printf("R$ %.2f", salaryDiscount);
		
	}else {
		System.out.println("Isento");
	}
	
		
		
	sc.close();
	
	

}