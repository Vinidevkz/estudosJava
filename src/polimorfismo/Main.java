package polimorfismo;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		
		List<Funcionario> funcionarios = new ArrayList<>();
		
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Digite quantos funcionarios deseja cadastrar: ");
		int n = sc.nextInt();
		sc.nextLine();
		
		for(int i = 1; i <= n; i++) {
			System.out.print("Esse funcionário é terceirizado? (Sim/Nao): ");
			String resp = sc.nextLine();
			
			Double valorAdc = 0.0;
			
			if(resp.equals("Sim")) {
				System.out.print("Digite o valor adicional: ");
				valorAdc = sc.nextDouble();
				sc.nextLine();
			}
			
			System.out.print("Digite o nome do funcionario: ");
			String nome = sc.nextLine();
			
			System.out.print("Digite quantas horas ele trabalhou: ");
			Integer horas = sc.nextInt();
			sc.nextLine();
			
			System.out.print("Digite o valor por hora: ");
			Double valorPorHora = sc.nextDouble();
			sc.nextLine();
			
			if(resp.equals("Nao")) {
				Funcionario funcionario = new Funcionario(nome, horas, valorPorHora);
				funcionarios.add(funcionario);
			}else {
				Funcionario funcionarioTerceirizado = new OutsourcedFuncionario(nome, horas, valorPorHora, valorAdc);
				funcionarios.add(funcionarioTerceirizado);
			}
			
			
		}
		

		
		System.out.println("Salários: ");
		
		for(Funcionario f : funcionarios) {
			System.out.println("\nFuncionario: " + f.getName() + "\nSalário: " + f.pagamento() + "\n");
		}
		
		sc.close();

	}

}
