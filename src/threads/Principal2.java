package threads;

import java.util.Random;

public class Principal2 extends Thread{

	public static int[] arr= new int[8];
	private int ini,fini;
	
	public Principal2(int ini,int fini) {
		this.ini=ini;
		this.fini=fini;
	}
	
	public void run() {
		
		for(int i=ini;i<fini;i++) {  //lo haces asi para que el h1 solo opere en los 4 primeros y el h2 para que opee en los 4 ultimos
			arr[i]=10*arr[i];
		}
	}
	
	
	
	
	
	
	public static void main(String[] args) {

		Random ran=new Random(System.nanoTime());
		for(int i=0; i< arr.length;i++) {
			arr[i]=ran.nextInt(10);	
			}
		
		Principal2 h1=new Principal2(0,4);
		Principal2 h2=new Principal2(4,8);
		
		h1.start();
		h2.start();
		
		try {
			h1.join();
			h2.join();
			
		}catch(Exception e) {}

		
		for(int i=0; i< arr.length;i++) {
			System.out.print(arr[i]+" ");	
			}
	}

}
