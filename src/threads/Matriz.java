package threads;

import java.util.Random;

public class Matriz extends Thread{

	
	private static int [][] matriz= new int [4][4];
	private int inicio,fin;
	
	
	public Matriz(int inicio, int fin) {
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
		
		Random ran=new Random(System.nanoTime());
		
	 double tiempoInicio, tiempoFinal;
		
		for(int i=0;i<matriz.length;i++) {
			for(int j=0;j<matriz[0].length;j++) {
				matriz[i][j]=ran.nextInt(10);
			}
		}
		
		
		tiempoInicio=System.nanoTime(); //hora en nanosegundos
		Matriz m1=new Matriz(0,2);
		Matriz m2=new Matriz(2,4);
		
		m1.start();
		m2.start();
		
		try {
			m1.join();
			m2.join();
		}catch(Exception e) {}
		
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
