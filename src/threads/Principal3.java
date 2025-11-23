package threads;

import java.util.Random;

public class Principal3 extends Thread {

	
	
	private static int tam=50;
	private static int [][] matriz= new int [tam][tam];
	private int inicio,fin;
	
	
	public Principal3(int inicio, int fin) {
		this.inicio=inicio;
		this.fin=fin;
	}
	
	public void run() {
		
		for(int i=inicio;i<fin;i++) {
			for(int j=0;j<matriz[0].length;j++) {
				matriz[i][j]*=10;
			}
		}
	}

	
	public static void main(String[] args) {
		
		int nNucleos=Runtime.getRuntime().availableProcessors();  //sacar nucleos para hacer threads dinamicos
		
		
		Random ran=new Random(System.nanoTime());
		
		 double tiempoInicio, tiempoFinal;
			
			for(int i=0;i<matriz.length;i++) {
				for(int j=0;j<matriz[0].length;j++) {
					matriz[i][j]=ran.nextInt(10);
				}
			}
			
			
			Thread [] hilos=new Principal3 [nNucleos];
			int rango = tam/nNucleos;
			int start=0;
			int finish=rango;
			
			for (int i =0; i<nNucleos;i++) {
				if(i!=nNucleos-1) {
					
				hilos[i]=new Principal3(start, finish);    //se crea un hilo por cada intervalo necesario
				hilos[i].start();
				start=finish;
				finish+=rango;
				}else {											//REPASAR
					
					hilos[i]=new Principal3(start, tam);    
					hilos[i].start();
				}
			}
			
			for (int i =0; i<nNucleos;i++) {
			try {
				hilos[i].join();
			}catch(Exception e) {}	
			}
		
			
			for(int i=0;i<matriz.length;i++) {
				for(int j=0;j<matriz[0].length;j++) {
					System.out.print(matriz[i][j] + " ");
				}
				System.out.println();
		} 
	}

}
