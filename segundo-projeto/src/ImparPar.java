
void main() {
	
	Scanner sc = new Scanner(System.in);
	sc.useLocale(Locale.US);
	
	
	int value = sc.nextInt();
	value = value % 2;
	
	if(value != 0) {
		System.out.println("Impar");
		sc.close();
	} else {
		System.out.println("Par");
		sc.close();
	}
	
	
}