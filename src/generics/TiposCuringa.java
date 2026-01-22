package generics;

import java.util.List;

import estudosJava.Arrays;

public class TiposCuringa {

	public static void main(String[] args) {
		
		List<String> listNames = Arrays.asList("Maria", "Alex", "Bob");
		
		printList(listNames);

		
	}
	
	public static void printList(List<?> list) {
		for(Object obj : list) {
			System.out.println(obj);
		}
	} 

}
