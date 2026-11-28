
void main() {
	
	Scanner sc = new Scanner(System.in);
	sc.useLocale(Locale.US);
	
	int firstHour = sc.nextInt();
	int secondHour = sc.nextInt();
	int j = 0;
	int k = 0;
	int total;
	
	for(int i = firstHour; i < 24; i++) {
		
		j += 1;
		//System.out.println("Valor do j" + j);
	}
	
    for(int i = 0; i < secondHour; i++) {
		
		k += 1;
		//System.out.println("Valor do k" + k);
	}
    
    total = j + k;
    
    if (total > 24) {
    	total = total - 24;
    }
   
    
	
	System.out.printf("O jogo durou (%d) horas", total);
	//System.out.println(k);

	
	
	
}






