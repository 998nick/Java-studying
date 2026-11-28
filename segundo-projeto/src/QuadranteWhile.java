import java.util.Locale;
import java.util.Scanner;

void main() {
	
	Scanner sc = new Scanner(System.in);
	sc.useLocale(Locale.US);
	
	
	int axisX = sc.nextInt();
	int axisY = sc.nextInt();
	
	while (axisX != 0 && axisY != 0) {
		
		if(axisX > 0 && axisY > 0 ) {
			System.out.println("primeiro");
		}
		if (axisX < 0 && axisY > 0) {
			System.out.println("segundo");
		}
		if (axisX < 0 && axisY < 0) {
			System.out.println("terceiro");
		}
		if (axisX > 0 && axisY < 0) {
			System.out.println("quarto");
		} 
		
		axisX = sc.nextInt();
		axisY = sc.nextInt();
	}
	
	
	sc.close();
}