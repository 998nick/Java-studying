

void main () {
	
	Scanner sc = new Scanner(System.in);
	sc.useLocale(Locale.US);
	
	double A = sc.nextDouble();
	double B = sc.nextDouble();
	double C = sc.nextDouble();
	double pi = 3.14159;
	
	double triangleArea = A * C / 2;
	double cicleArea = pi * C *C;
	double trapezeArea = (A + B) * C / 2;
	double squareArea = B * B;
	double rectangleArea = A * B;
	
	System.out.printf("Triangulo: %.3f %nCirculo: %.3f %nTrapezio: %.3f %nQuadrado: %.3f %nRetangulo: %.3f", triangleArea, cicleArea, trapezeArea, squareArea, rectangleArea);
	
	sc.close();
			
}