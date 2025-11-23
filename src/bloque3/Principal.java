package bloque3;

public class Principal implements Runnable {   //otra forma de lanzar threads que no es esxtends Thread
	
	
	
	public void run() {
		System.out.println("hola");
	}

	
	public static void main(String[] args) {
	
	/*	Runnable runnable=new Principal();
		Thread hilo1 = new Thread(runnable);
		hilo1.start();
	

	
	try {
		hilo1.join();
	}catch (Exception e){}*/
		
		
		
		Thread []hilos = new Thread[2];
		
		for(int i=0;i<hilos.length;i++) {
			
			hilos[i]=new Thread(new Principal());   //como ahora imprementamos la interfax en vez de heredar Thread, no puedes hacer 
			hilos[i].start();						//Principal=new Principal, tiens que crear Thread y meter entre parentesis un runnable
		}											//Podría haber puesto Runnable run=new Principal3(); y haber metido run dentro de Thread
		
		for(int i=0;i<hilos.length;i++) {
		
			try {
				hilos[i].join();
			}catch (Exception e){}
		}
		
}
}