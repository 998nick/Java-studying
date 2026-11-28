import java.util.Scanner;
import java.util.ArrayList;


void main() {
	
	Scanner sc = new Scanner(System.in);
	sc.useLocale(Locale.US);
	
	int value = sc.nextInt();
	ArrayList<Double> finalweight = new ArrayList<>();
	
	for(int i = 1; i <= value; i++) {
		
		
		double firstValue = sc.nextDouble();
		double secondValue = sc.nextDouble();
		double thirdValue = sc.nextDouble();
		
		double avarage = (firstValue * 2 + secondValue * 3 + thirdValue * 5) / 10;
		avarage =  Math.round(avarage * 10.0) / 10.0; //arredonda para duas casas
		 
        finalweight.add(avarage);
	}
	
	System.out.println(finalweight);
	
	sc.close();
}