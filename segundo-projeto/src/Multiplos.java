

void main() {
	
	Scanner sc = new Scanner(System.in);
	sc.useLocale(Locale.US);
	
	int firstValue = sc.nextInt();
	int secondValue = sc.nextInt();
	firstValue = firstValue % 2;
	secondValue = secondValue % 2;
	
	
	if(firstValue == 0 && secondValue == 0 ) {
		System.out.print("Sao multiplos");
		sc.close();
	} else {
		System.out.print("Nao sao multiplos");
		sc.close();
	}
}