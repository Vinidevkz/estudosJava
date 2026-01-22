package estudosJava;

import java.util.List;
import java.util.Scanner;

public class Arrays {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		double[] vetor = new double[4];
		
		for(int i = 0; i < 4; i++) {		
			vetor[i] = sc.nextDouble();
		}
		
		double total = 0.0;
		for (int i = 0; i < 4; i++) {
			total += vetor[i];
		}
		
		double media = total / 4;
		
		System.out.println("Média: " + media);
		
		System.out.println("Numeros no vetor: " + vetor.toString());
	}

	public static List<String> asList(String string, String string2, String string3) {
		// TODO Auto-generated method stub
		return null;
	}

}
