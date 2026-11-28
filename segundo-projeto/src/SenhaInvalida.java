
void main() {
	
	Scanner sc = new Scanner(System.in);
	
	int password = sc.nextInt();
	
	
	
	while (password != 3567) {
		System.out.println("Senha Invalida");
		
		password = sc.nextInt();
}
	
	System.out.print("Acesso Permitido");
	
	sc.close();
	
	
}