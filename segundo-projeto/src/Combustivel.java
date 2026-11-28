void main () {
	
	Scanner sc = new Scanner(System.in);
	
	int code = sc.nextInt();
	int A = 0;
	int G = 0;
	int D = 0;
	
	
	while(code > 0 && code != 4) {
		
		if (code == 1) {
			A++;
		} else if (code == 2) {
			G++;
		}else if (code == 3) {
			D++;
		}
		code = sc.nextInt();
	
	}
	
	System.out.println("Muito Obrigado");
	System.out.printf("Alcool: %d \nGasolina: %d \nDiesel: %d \n ", A,G,D);
	
	sc.close();
	
}