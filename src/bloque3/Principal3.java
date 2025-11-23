package bloque3;

import java.util.Random;

public class Principal3 implements Runnable{

	private int id;
	private static Random cerrojo= new Random(); //ponemos random como podriamos poner cualquier clase
	private static int cont =0;
	
	public Principal3(int id) {
		this.id=id;
	}
	
	/*public void run() {
		synchronized(cerrojo){
			if(id==cont){
				System.out.println("Soy el hilo: "+ id);   			//forma no valida para quec aparezcan todos en orden, ya que 
				cont++;												//cuando id sea distinto de contador, el thread se sale del bucle y se rompe
			}
		}
	}
	
	*/
	
	public void run() {
		synchronized(cerrojo){			//la cola del synchronized no es la misma que la del wait, en el synchronized estan los hilos
			while(id!=cont){				//que todavia no han entrado y en el wait los que han entrado y no coinciden (a dormir)						
				try {					//Cuando un hilo se sale del syncro, despierta a los de su cola, pero los del wait no se despiertan, hay que despertsrlos con notify.all
					cerrojo.wait();							//si el id no coincide, espera
				} catch (InterruptedException e) {
					
					e.printStackTrace();
				}												
			}
			System.out.println("Soy el hilo: "+ id);   			
			cont++;	
			cerrojo.notifyAll();		//sigue sin ser suficiente, no se ordenan ya que al despertarse los del wait, aunque no sea su turno actuan saliendose del bucle
		}
	}
	
	
	//cambiando el if por un while en el bucle se solucionan los problemas porque hasta que no corresponda no se sale del bucle if(id!=cont)--while(id!=cont)
	
	
	
	
	public static void main(String[] args) {
		
		int nNucleos= Runtime.getRuntime().availableProcessors();   
		Thread []hilos = new Thread[nNucleos];					
		
		for(int i=0;i<hilos.length;i++) {
			
			hilos[i]=new Thread(new Principal3(i));    //metes dentro de principal la "i" para que cada uno tenga una id diferente  
			hilos[i].start();						
		}											
		
		for(int i=0;i<hilos.length;i++) {
		
			try {
				hilos[i].join();
			}catch (Exception e){}
		}
		System.out.println("Soy el hilo principal");
}
}
