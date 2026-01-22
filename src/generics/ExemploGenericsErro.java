package generics;

import java.util.ArrayList;
import java.util.List;

public class ExemploGenericsErro {
	


	public static double somaLista(List<? extends Number> list){
		Double total = 0.0;
		for(Number item : list) {
			total += item.doubleValue();
		}
		return total;
	}
	
	public static double soma(Object num1, Object num2) {
		return (Integer) num1 + (Integer) num2;
	}
	
	public static <T extends Number> double soma2(T num1, T num2) {
		return num1.doubleValue() + num2.doubleValue();
	}
}
