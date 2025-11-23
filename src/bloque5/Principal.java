package bloque5;

import java.util.Vector;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

//para devolver un valor en un hilo, callable, para recgoer esa variable, future

public class Principal {

	public static void main(String[] args) {
	
		int nNucleos=Runtime.getRuntime().availableProcessors();
		int cont=0;
		ExecutorService exe=Executors.newFixedThreadPool(nNucleos);
		
		Vector <Future<Integer>> vec =new Vector();
		
		//no gusta este ejemplo 
		
		for(int i=0; i<nNucleos;i++) {
			Future <Integer> future = exe.submit(new Hilo());  //si fuera Runnable, pondrias exe.execute
			vec.add(future);
		}
		
		
		exe.shutdown();                           //este es el nuevo join
		for (int i=0;i<nNucleos;i++) {
			Future <Integer> future=vec.get(i);
			
				try {
					cont+=future.get();            //este es el nuevo join
				} catch (InterruptedException | ExecutionException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			
		
		}
	}
	

}
