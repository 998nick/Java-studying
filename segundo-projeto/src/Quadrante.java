void main() {
	
	Scanner sc = new Scanner(System.in);
	sc.useLocale(Locale.US);
	
	
	double axisX = sc.nextDouble();
	double axisY = sc.nextDouble();
	
	if(axisX > 0 && axisY > 0 ) {
		System.out.println("Q1");
	}else if (axisX < 0 && axisY > 0) {
		System.out.println("Q2");
	}else if (axisX < 0 && axisY < 0) {
		System.out.println("Q3");
	}else if (axisX > 0 && axisY < 0) {
		System.out.println("Q4");
	} else {
		System.out.println("Origem");
	}
	
	
	sc.close();
}