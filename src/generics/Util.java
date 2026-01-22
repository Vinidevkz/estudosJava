package generics;

import java.util.ArrayList;
import java.util.List;

public class Util {
	
	private List<Integer> lista = new ArrayList<>();
	
	public static <T> void printArray(T[] array) {
		for(T obj : array) {
			System.out.println(obj);
		}
	}
	
	Object obj = ExemploGenericsErro.somaLista(lista);

}
