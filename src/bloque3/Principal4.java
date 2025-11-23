package bloque3;

import java.util.Random;

public class Principal4 implements Runnable {

	
	private int id;
	private static Random cerrojoA=new Random();  //creo 2 cerrojos 
	private static Thread cerrojoB=new Thread();
	
	private int contPrivate=0;
	private static int cont=0;
	
	
	public Principal4(int id) {
		this.id=id;
	}
	
	
	public void run() {
		for(int i=0;i<20000;i++) {  //lo hacen todos los thread a la vez
			contPrivate++;
	}
	synchronized(cerrojoA) {   // lo hacen de uno en uno, reduciendo el tiempo
		cont=cont+contPrivate;   //mismo que Principal2 pero aumentas eficiencia porque antes recorrias 20000 de uno en uno y ahora recorres solo 20000 y se suman todos los Thread
	}
	
	
	
	}
	
	
	
	
	
	
	
	
/*
	CODIGO CON PROBLEMAS
	
	
	public void run() {
	
		if (id%2==0) {
			synchronized(cerrojoA) {   //CerrojoA   activo:h2 cola:h0 (h2 es par va a mostrarA y cerrojoB)(h0 es par, se queda en cola)
				mostrarA();
			}
			}else {
				synchronized(cerrojoB) {  //CerrojoB   activo:h2 cola:h1 h3 (h1,h3 es impar, se queda en cola)
					mostrarB();	
		}
		
	}
	
	}
	
		private void mostrarA() {
		synchronized(cerrojoB) {		//																				CerrojoA	activo:h2 cola:h0 h1
			System.out.println("Soy e hilo: " + id); //h2 se ejecuta y se sale primero del cerrojo B, luego del A  		CerrojoB	activo:h1 cola: h3
		}
	}
	
//	ahora h2 finalmente sale de A, y se produce concueso entre h0 y h1, si se mete h0 hay problema 
		
		//CerrojoA	activo:h0 cola: h1	
		//CerrojoB	activo:h1 cola: h3,h0
		
		//se bloquean ambos cerrojos (interbloqueo)	, lo ideal nunca meter cerrojo dentro de otro
		
		
		
	private void mostrarB() {
		synchronized(cerrojoA) {
			System.out.println("Soy e hilo: " + id);
		}
	}
	
	*/
	
	
public static void main(String[] args) {
		
		int nNucleos=Runtime.getRuntime().availableProcessors();  
		
		Thread []hilos = new Thread[nNucleos];
		
		for(int i=0;i<hilos.length;i++) {
			
			hilos[i]=new Thread(new Principal4(i));  
			hilos[i].start();						
		}											
		
		for(int i=0;i<hilos.length;i++) {
		
			try {
				hilos[i].join();
			}catch (Exception e){}
		}
			
			
		
				System.out.println("Soy el hilo principal");
				System.out.println(cont);
		} 
	}







