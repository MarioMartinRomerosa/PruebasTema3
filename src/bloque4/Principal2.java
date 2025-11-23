package bloque4;

import java.util.Random;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Principal2 implements Runnable{

//POOl de THREAD
	
	private int fila;
	private static int tam=200;
	
	private static int [][] matriz= new int [tam][tam];
	private int inicio,fin;
	
	
	public Principal2(int fila) {
		this.fila=fila;
		
	}
	
	public void run() {
		
		for(int i=inicio;i<fin;i++) {
		
				matriz[fila][i]*=10;
			
		}
	}
	

	
	public static void main(String[] args) {
		
		Random ran=new Random(System.nanoTime());
		
	 double tiempoInicio, tiempoFinal;
		
		for(int i=0;i<matriz.length;i++) {
			for(int j=0;j<matriz[0].length;j++) {
				matriz[i][j]=ran.nextInt(10);
			}
		}
		
		
		tiempoInicio=System.nanoTime(); //hora en nanosegundos
		
		ExecutorService pool=Executors.newFixedThreadPool(14);
		
		for(int i=0;i<tam;i++) {
			pool.execute(new Principal(i));  //lanzamiento de hilo en pool de threads
		
		}
		pool.shutdown();//no se pueden añadir mas hilos
		while(!pool.isTerminated()); //estas 2 cosas juntas son como el join
		
		
		
		
		
	/*	Thread[] hilos=new Thread[tam];
		
		for(int i=0;i<hilos.length;i++) {
			hilos[i]=new Thread(new Principal(i));
			hilos[i].start();
		}
		
		for(int i=0;i<hilos.length;i++) {
			try {
				hilos[i].join();
				
			}catch(Exception e) {}
		}
		
	*/
		
		tiempoFinal=System.nanoTime()-tiempoInicio;
		
		System.out.println((tiempoFinal/1000000)+ " milisegundos");
		
		for(int i=0;i<matriz.length;i++) {
			for(int j=0;j<matriz[0].length;j++) {
				System.out.print(matriz[i][j] + " ");
			}
			System.out.println();
	} 

}
}

	
	
	
	
	
	
	
	
	
	
	
	

