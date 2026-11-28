void main() {
	
	Scanner sc = new Scanner(System.in);
	
	int X = sc.nextInt();
	int value = 0;
	
	for(int i = 1; i <= X; i++) {
		value = i % 2;
		
		if(value != 0) {
			System.out.println(i);
			sc.close();
		} 
	}
	
	sc.close();
	
}
