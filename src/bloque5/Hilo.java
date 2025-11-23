package bloque5;

import java.util.concurrent.Callable;

public class Hilo implements Callable <Integer>{ //con runnable no se devuelve nada, es void run, pero con callable si se sevuelven cosas


	public Integer call() throws Exception { //callable siempre excepciones, ahora no son variables estáticas.
		
		int cont =0;
		for(int i=0;i<1000;i++) {
			cont++;
		}
		
		return cont;
	}

}
