package TratamentoDeExcessoes;

import java.util.InputMismatchException;
import java.util.Scanner;

public class TryCatch {

	public static void main(String[] args) {

		metodo1();

		System.out.println("Fim do programa.");

	}

	public static void metodo1() {
		System.out.println("***Metodo 1 Começo***");
		metodo2();
		System.out.println("***Metodo 1 Fim***");
	}

	public static void metodo2() {
		System.out.println("***Metodo 2 Começo***");
		String[] nomes = new String[2];

		nomes[0] = "Vini";
		nomes[1] = "João";

		Scanner sc = new Scanner(System.in);
		try {
			System.out.print("Digite um index do vetor que deseja pegar: ");
			int n = sc.nextInt();
			System.out.println("Elemento no indice " + n + ": " + nomes[n].toString());
		} catch (ArrayIndexOutOfBoundsException e) {
			System.out.println("Index inválido: " + e);
		} catch (InputMismatchException er) {
			System.out.println("Input inválido: " + er);
		} finally {

		}
		System.out.println("***Metodo 2 Fim***");
	}

}
