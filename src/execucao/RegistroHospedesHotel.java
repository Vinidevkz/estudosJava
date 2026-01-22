package execucao;

import entities.Hotel;

import java.util.Scanner;

public class RegistroHospedesHotel {

	public static void main(String[] args) {
		
		int numero;
		
		Scanner sc = new Scanner(System.in);
		
		Hotel[] quartos = new Hotel[10];
		
		System.out.println("Digite o número de quartos que serão alugados: ");
		
		int n = sc.nextInt();
		
		for(int i = 1; i <= n; i++) {
			
			System.out.println("Registro N°" + i);
			
			System.out.println("Digite o nome do hóspede: ");
			String nomeHospede = sc.next();
			
			System.out.println("Digite o email do hóspede: ");
			String emailHospede = sc.next();
			
			System.out.println("Digite o número do quarto que será reservado: ");
			int numQuarto = sc.nextInt();
			
			quartos[numQuarto] = new Hotel(nomeHospede, emailHospede);
		}
		
		System.out.println("Quartos reservados: ");
		
		for(int i = 0; i < 10; i++) {
			if(quartos[i] != null) {
				System.out.println("Quarto N°" + i + ": " + quartos[i]);
			}
		}
		
		
		
	}

}
