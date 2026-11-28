 

void main() {
	
	Scanner sc = new Scanner(System.in);
	sc.useLocale(Locale.US);
	
	int value = sc.nextInt();
	
	if(value < 0) {
		System.out.println("NEGATIVO");
		sc.close();
	} else {
		System.out.println("NAO NEGATIVO");
		sc.close();
	}
	
}