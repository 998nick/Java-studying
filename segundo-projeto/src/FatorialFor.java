void main() {
	
	Scanner sc = new Scanner(System.in);
	
	int value = sc.nextInt();
	int finalValue = 1;
	
	for(int i = value; i > 1; i--) {
		
		finalValue = finalValue * i;
		
	}
	System.out.println(finalValue);
	
	sc.close();
	
	
}