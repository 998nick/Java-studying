void main () {
	
	Scanner sc = new Scanner(System.in);
	
	
	int code = sc.nextInt();
	int multiplier = sc.nextInt();
	double value = 0;
	double total = 0;
	

	
	  switch (code) {
	     case 1:
	       value = 4.0;
	       break;
	     case 2:
	       value = 4.50;
	    	 break;
	     case 3:
		   value = 5.0;
		     break;
	     case 4:
		   value = 2.0;
			 break;
	     case 5:
		   value = 1.50;
			 break;
	  }
	
	total = value * multiplier;
	
	System.out.printf("Total: %.2f", total);
	  
	
	sc.close();
	
	
}