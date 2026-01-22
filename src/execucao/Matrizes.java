package execucao;

import java.util.Scanner;

public class Matrizes {
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		int n = sc.nextInt();
		
		int[][] matriz = new int[n][n];
		
		for(int l = 0; l < n; l++) {
			for(int c = 0; c < n; c++) {
				System.out.print("Digite o elemento da linha " + l + " e coluna " + c + ": ");
				
				int number = sc.nextInt();
				
				matriz[l][c] = number;
			}
		}
		
		System.out.print("Digite um número x: ");
		
		int x = sc.nextInt();
		
		for(int l = 0; l < n; l++) {
			for(int c = 0; c < n; c++) {
				if(matriz[l][c] == x) {
					try{
						System.out.println("Elemento x = " + x + " , na posição [" + l + "][" + c + "], Elemento acima: ");
						System.out.println(matriz[l -1][c] + "\n");
					}catch(ArrayIndexOutOfBoundsException e) {
						System.out.println("Não há elementos acima. \n");
					}
					
					try{
						System.out.println("Elemento x = " + x + " , na posição [" + l + "][" + c + "], Elemento a esquerda: ");
						System.out.println(matriz[l][c - 1] + "\n");
					}catch(ArrayIndexOutOfBoundsException e) {
						System.out.println("Não há elementos a esquerda. \n");
					}
					
					try{
						System.out.println("Elemento x = " + x + " , na posição [" + l + "][" + c + "], Elemento a direita: ");
						System.out.println(matriz[l][c + 1] + "\n");
					}catch(ArrayIndexOutOfBoundsException e) {
						System.out.println("Não há elementos a direita. \n");
					}
					
					try{
						System.out.println("Elemento x = " + x + " , na posição [" + l + "][" + c + "], Elemento abaixo: ");
						System.out.println(matriz[l + 1][c] + "\n");
					}catch(ArrayIndexOutOfBoundsException e) {
						System.out.println("Não há elementos abaixo. \n");
					}
				}
			}
		}
		
		sc.close();
		
	}
}