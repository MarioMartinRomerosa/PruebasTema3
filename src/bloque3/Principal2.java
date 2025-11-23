package bloque3;

public class Principal2 implements Runnable {   
	
	private static int cont =0;	
	private static Object object=new Object (); //si no es estático, cada hilo tiene un cerrojo diferente y no hacemos nada
	
	
	public void run() {
		
		synchronized(object) {  //SI PONGO SYNCHRONIZED FUERA ES MUCHO MEJOR PORQUE ASI HILO QUE SALE DEL BUCLE YA SALE HABIENDO HECHO LAS 20000
		for(int i=0;i<20000;i++) {       //estoy creando una indeterminacion porque dos variables no pueden entrar a la vez en la variable
		//	synchronized(object) {		//vamos a solucionarlo con synchronized, que simepre tiene que llevar un OBJECT ESTATICO entre parentesis
				cont++;					//que actua de cerrojo
			}					
		}
	}

	
	
	public static void main(String[] args) {
	
		int nNucleos= Runtime.getRuntime().availableProcessors();   //	primero veo el numero de nucleos que tengo 
		Thread []hilos = new Thread[nNucleos];						// y lanzo ese numero de nucleos en hilos
		
		for(int i=0;i<hilos.length;i++) {
			
			hilos[i]=new Thread(new Principal2());   
			hilos[i].start();						
		}											
		
		for(int i=0;i<hilos.length;i++) {
		
			try {
				hilos[i].join();
			}catch (Exception e){}
		}
		System.out.println(cont);
}
}
