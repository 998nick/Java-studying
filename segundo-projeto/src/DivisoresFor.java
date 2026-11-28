
void main() {
	
	Scanner sc = new Scanner(System.in);
	
	int value = sc.nextInt();
	

			
    for(int i = 1; i <= value; i++) {
    	
    	if(value % i == 0) {
    		System.out.println(i);
    	}
    }		
    
    sc.close();
}