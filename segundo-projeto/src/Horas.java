
void main () {
	
	Scanner sc = new Scanner(System.in);
	sc.useLocale(Locale.US);
	
	int workerNumber = sc.nextInt();
	int workedHours = sc.nextInt();
	double workerSalary = sc.nextDouble();
	double salary = workedHours * workerSalary;
	
	System.out.printf("Number= %d, Salary= %.2f", workerNumber, salary);
	
    sc.close();
	
	
}