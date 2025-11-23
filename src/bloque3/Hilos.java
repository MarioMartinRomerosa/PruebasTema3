package bloque3;



//consumidor: si hay tarta le resto 1 a la variable
//consumidor: si no hay tarta despierto al cocinero y me duermo
//Cocinero: me duermo esperando a que me llamen
//cocinero: si me llaman produzco 10 trozos de tarta y me duermo	
public class Hilos implements Runnable {

	private boolean consumidor;
	private static int tarta=0;
	private static Object lock=new Object();
	
	public Hilos(boolean consumidor) {
		this.consumidor=consumidor;
	}
	
	public void run() {
		while(true) { //bucle infinito
			if(consumidor) {
			
				consumiendo();
				
				
			}else {
				
				cocinando();
			}
		}
	}
	
	private void cocinando() {
		synchronized(lock) {
			if(tarta==0) {
				tarta=10;
				System.out.println("soy el cocinero y quedan "+tarta+" tartas");
				lock.notifyAll();
			}
			
			try {
				lock.wait(); //NO ENTIENDO ESTE WAIT
			}catch(Exception e) {}
		}
	}
	
	private void consumiendo () {
		synchronized(lock) {
			if(tarta>0) {
			tarta--;
			System.out.println("quedan " + tarta+" porciones de tarta");
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			}else {
				lock.notifyAll(); //no se puede despertar solo al cocinero, despietas todos, aunque solo el cocinero va a funcionar
				try {
					lock.wait(); //para que se vaya a dormir nuestro hilo
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
		}
	}
	
	
	
	
	
	public static void main(String[] args) {
		
	int numHilos=11;  //10 consumidores y el productor
	
	Thread [] hilos = new Thread[numHilos];
	
	
	for(int i=0;i<hilos.length;i++) {
		
		if(i!=0) {
			hilos[i]=new Thread(new Hilos(true)); //diferenciar si eres productor o consumidor
		}else {
			hilos[i]=new Thread(new Hilos(false));
		}
		
		hilos[i].start();
	}
		
		
		for (int i=0;i<hilos.length;i++) {
			try {
				hilos[i].join();
			}catch(Exception e) {}
		}
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}
	
	
	
	
	
	
}
