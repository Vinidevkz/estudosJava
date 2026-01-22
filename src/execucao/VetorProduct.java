package execucao;

import java.util.Scanner;
import entities.Product;

public class VetorProduct {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		int n = sc.nextInt();
		Product[] vetor = new Product[n];
		
		for(int i = 0; i < n; i++){
			System.out.println("Digite o nome do produto: ");
			String nome = sc.next();
			
			System.out.println("Digite o preço do produto: ");
			double prec = sc.nextDouble();
			
			vetor[i] = new Product(nome, prec);
		}
		
		double sum = 0.0;
		
		for(int i = 0; i < n; i++) {
			sum += vetor[i].getPrice();
		}
		
		double media = sum / n;
		
		System.out.printf("Media dos preços = %.2f%n", media);
		System.out.println(vetor.length);
		
	}

}
