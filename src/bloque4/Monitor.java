package bloque4;

public class Monitor {
	//en un monitor todos los metodos son synchronized
	//si un metodo esta ocupado, ningun metodo se puede usar
	
	
	//entra hilo h0 a inc(), luego sale(nigun metodo ocupado) y va a Principal al run(), en este tienpo entra h1 a inc() y cuando Principal
	//manda a h0 a getCont(), no puede entrar porque esta ocupado uno de los metodos de synchonized.
	//En los monitores solo hay 1 activo y una cola, no por cada metodo
	
	
	private static int cont=0; //no necesario estatica
	private int order=0;
	
	/*public synchronized void inc() { //al poner el synchronized ahi el cerrojo es el objeto mon creado en principal
		
		for(int i=0;i<20000;i++) {
			cont++;
		}
	}
	
	
	//Solucion: poner int
	public synchronized int inc() {
		cont++;
		for(int i=0;i<20000;i++) {
			cont++;
		}
		return cont;
	}
	
	
	public synchronized int getCont() {
		return cont;
	}
	
	*/
	
	//Solucion: poner int y juntar ambos metodos	
	public synchronized int inc() {
		
		for(int i=0;i<20000;i++) {
			cont++;
		}
		return cont;
	}
	
	//--------------------------------------------
	
	
	public synchronized void ordenar(int id) {
		while (id!=order) {
			try {
				wait(); //como no hay cerrojo pones solo wait.
			} catch (InterruptedException e) {}
		}
		
		System.out.println("Soy el hilo "+ id);
		order++;
		notifyAll();
	}
	
	
	
	
	
	
	
	

}
