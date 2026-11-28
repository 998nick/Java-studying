import java.util.Scanner;



void main() {
	
	Scanner sc = new Scanner(System.in);
	sc.useLocale(Locale.US);
	
	int value = sc.nextInt();
	
	for(int i = 1; i <= value; i++) {
		
		double firstValue = sc.nextInt();
		double secondValue = sc.nextInt();
		
		if(secondValue == 0) {
			System.out.println("Divisao Impossivel");
		}else {
			double divide = firstValue / secondValue;
			System.out.printf("%.1f", divide);
			
		}
		
	}
	
	
	sc.close();
}