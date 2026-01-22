package execucao;

import estudosJava.Triangle;

import java.util.Scanner;

public class AreaTriangulo {
	
	public static void main(String[] args) {
			
		Triangle x = new Triangle();
		Triangle y = new Triangle();
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Digite os valores dos catetos do triangulo X: ");
		x.a = sc.nextDouble();
		x.b = sc.nextDouble();
		x.c = sc.nextDouble();
		
		System.out.println("Área do triangulo X: " + x.calcularArea(x.a, x.b, x.c));
		
	}
	
}
