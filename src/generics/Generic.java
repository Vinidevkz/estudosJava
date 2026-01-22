package generics;

import java.util.ArrayList;
import java.util.List;

public class Generic<T> {
	private List<T> lista = new ArrayList<>();
	
	public Generic() {
		
	}
	
	public void addLista(T data) {
		lista.add(data);
	}
	
	public void mostraLista() {
		for(T item : lista) {
			System.out.println(item);
		}
	}
}
