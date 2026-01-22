package execucao;
import java.util.Scanner;

import estudosJava.Produto;

public class CadastroProdutos {

	public static void main(String[] args) {
		
		Produto product = new Produto(); // chamando o construtor padrão
		
		Produto product2 = new Produto("Videogame", 1500.78, 45); // chamando o construtor 1
		
		Scanner s = new Scanner(System.in);
		
		System.out.print("Escreva o nome do produto: ");
		product.name = s.next();
		
		System.out.print("Escreva o preço do produto: ");
		product.price = s.nextDouble();
		
		System.out.println("Deseja: \n 1: Adicionar produto \n 2: Retirar produto");
		int opc = s.nextInt();
		
		if(opc == 1) {
			System.out.println("Digite a quantidade que deseja adicionar:");
			
			int qtd = s.nextInt();
			product.qtdStock = product.qtdStock + qtd;
			
		}else if(opc == 2) {
			System.out.println("Digite a quantidade que deseja remover:");
			
			int qtd = s.nextInt();
			product.qtdStock = product.qtdStock - qtd;
			
		}else{
			System.out.println("Número inválido.");
		}
		
		System.out.println("Produto: \n\n" + product);

	}

}
