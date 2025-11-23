package bloque4;

public class Principal implements Runnable {

	private static Monitor mon=new Monitor();   //estatico siempre
	private int id;
	
	public  Principal(int id) {
		this.id=id;
	}
	
	public void run() {
		/*mon.inc();
		
		System.out.println(mon.getCont());
		
		*/
		//Solucion a los problemas, no llamad a dos metodos diferentes
		
		int cont=mon.inc();
		System.out.println(cont);
		
		//---------
		mon.ordenar(id);
		
	}
	
	
	
	
	
public static void main(String[] args) {
		
		int nNucleos=Runtime.getRuntime().availableProcessors();  
		
		Thread []hilos = new Thread[nNucleos];
		
		for(int i=0;i<hilos.length;i++) {
			
			hilos[i]=new Thread(new Principal(i));  
			hilos[i].start();						
		}											
		
		for(int i=0;i<hilos.length;i++) {
		
			try {
				hilos[i].join();
			}catch (Exception e){}
		}
}
}