

void main () {
	
	Scanner sc = new Scanner(System.in);
	sc.useLocale(Locale.US);
	
	
	String codigoPeca1 = sc.nextLine();
	String codigoPeca2 = sc.nextLine();
	
	
	String[] arrayCodigo1 = codigoPeca1.split("\\ ");
	String[] arrayCodigo2 = codigoPeca2.split("\\ ");
	
    double valorUm = Double.parseDouble(arrayCodigo1[1]);
    double precoUm = Double.parseDouble(arrayCodigo1[2]);
	double valorDois = Double.parseDouble(arrayCodigo2[1]);
	double precoDois = Double.parseDouble(arrayCodigo2[2]);
	
	double valorCompra = valorUm * precoUm + valorDois * precoDois;
	
	System.out.printf("Valor a pagar R$: %.2f", valorCompra);
	
	sc.close();
	
	
}