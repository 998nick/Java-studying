
void main() {
	
	Scanner sc = new Scanner(System.in);
	
	int value = sc.nextInt();
	
	for(int i = 1; i <= value; i++) {
		
		int square = i * i;
		int cube = i * i * i;
		
		System.out.printf("%d %d %d \n", i, square, cube);
	}
	
	sc.close();
}