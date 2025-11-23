package threads;

public class principal extends Thread {
	
	
	
	private static int contador=0;  //si quiero que los threads accedan a un atributo, tiene que ser estatico

	public void run() {
		for (int i=0; i< 100;i++) { //100*100 
			contador++;
		}
	}
	
	
	
	
	
	
	
	public static void main(String[] args) {
		
	Thread []arr=new Thread[100];	
	
	for(int i=0; i< arr.length;i++) {
		arr[i]=new principal();
		arr[i].start();
	}
		
	try {
		for(int i=0; i< arr.length;i++) {
			arr[i].join();
		}
	}catch(Exception e) {}
	System.out.println(contador);
		
	}
	
	
	
}
