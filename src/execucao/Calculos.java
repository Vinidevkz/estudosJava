package execucao;

import estudosJava.Calculadora;
import java.util.Scanner;


public class Calculos {

	public static void main(String[] args) {
		Calculadora calc = new Calculadora();
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Digite o primeiro número: ");
		double num1 = sc.nextDouble();	

		System.out.print("Digite o segundo número: ");
		double num2 = sc.nextDouble();	
		
		System.out.print("Multiplica-los: 1 \nDividi-los: 2");
		int opc = sc.nextInt();
		
		double result;
		
		if(opc == 1) {
			System.out.println(result = calc.mult(num1, num2)); 
		}else {
			System.out.println(result = calc.div(num1, num2)); 
		}
		
	}

}
