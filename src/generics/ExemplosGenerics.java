package generics;

import java.util.ArrayList;
import java.util.List;

public class ExemplosGenerics<T> {
	
	//o tipo T vem do que será inserido quando a classe for instanciada.
	private List<T> list = new ArrayList<>();
	
	//
	public <T extends Comparable<T>> T max(List<T> lista){
		
		T max = lista.get(0);
		
		for(T item : lista) {
			if(item.compareTo(max) > 0) {
				max = item;
			}
		}
		
		return max;
	}
}