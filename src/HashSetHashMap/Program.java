package HashSetHashMap;

import java.util.LinkedHashSet;
import java.util.Set;

public class Program {
	public static void main(String[] args) {
		Set<String> set = new LinkedHashSet<>();
		
		set.add("Fabio");
		set.add("Bruno");
		set.add("Hugo");



		System.out.println(set.contains("Vini"));
		
		for(String num : set) {
			System.out.println(num);
		}
		//saida:
		//
		//false
		//Fabio
		//Bruno
		//Hugo
		//
	}
}
