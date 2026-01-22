package HashSetHashMap;

import java.util.LinkedHashSet;
import java.util.Set;

public class Program {
	public static void main(String[] args) {
		Set<String> set = new LinkedHashSet<>();
		
		set.add("Fabio");
		set.add("Bruno");
		set.add("Hugo");
		set.add("Hugo");
		set.add("Hugo");
		set.add("Jonas");
		set.add("Jonas");

		Integer i = 0;
		
		for(String str : set) {
			System.out.println(str);
			i += 1;
		}
		System.out.println(i);
	}
}
