
void main() {
	
	Scanner sc = new Scanner(System.in);
	
	int value = sc.nextInt();
	int in = 0;
	int out = 0;
	
	for(int i = 1; i <= value; i++) {
		
		int nextNumber = sc.nextInt();
		
		if(nextNumber >= 10 && nextNumber <= 20) {
			in++;
		} else {
			out++;
		}
		
	}
	
	System.out.printf("In: %d \nOut: %d", in, out);
	
	sc.close();
}