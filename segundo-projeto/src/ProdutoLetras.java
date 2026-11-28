
void main() {
	
	Scanner sc = new Scanner(System.in);
	
	int A = sc.nextInt();
	int B = sc.nextInt();
	int C = sc.nextInt();
	int D = sc.nextInt();
	
	int difference = (A * B - C * D);
	
	IO.println("Diferenca: "+ difference);
	
	sc.close();

	
}