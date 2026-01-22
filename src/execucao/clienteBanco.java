package execucao;

import java.util.Scanner;

import banco.ContaBancaria;

public class clienteBanco {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Digite o número de sua conta: ");
		int numeroConta = sc.nextInt();
		
		System.out.print("Digite o nome do titular da conta: ");
		String nomeTitular = sc.next();		
		
		System.out.print("Deseja inserir um saldo inicial? (0 = não/1 = sim)");
		int opc = sc.nextInt();
		
		ContaBancaria conta;
		
		if(opc == 1) {
			System.out.println("Digita um valor inicial: ");
			
			double valorInicial = sc.nextDouble();
			conta = new ContaBancaria(numeroConta, nomeTitular, valorInicial);
			System.out.println("Dados da conta: \n" + "Número da conta: " + conta.getNumConta() + " Nome do titular: " + conta.getNomeTitular() + " Saldo: " + conta.getSaldoConta());
		}else {
			conta = new ContaBancaria(numeroConta, nomeTitular);
			System.out.println("Dados da conta: \n" + "Número da conta: " + conta.getNumConta() + "\n Nome do titular: " + conta.getNomeTitular() + "\n Saldo: " + conta.getSaldoConta());
		}
		
		System.out.print("Digite um valor que deseja depositar: ");
		double deposito = sc.nextDouble();
		
		conta.depositoConta(deposito);
		System.out.println("Saldo atual: " + conta.getSaldoConta());
		
		System.out.print("Digite um valor que deseja retirar: ");
		double retirada = sc.nextDouble();
		
		conta.saqueConta(retirada);
		System.out.println("Saldo atual: " + conta.getSaldoConta() + " (+5 de taxa) ");
	}

}
