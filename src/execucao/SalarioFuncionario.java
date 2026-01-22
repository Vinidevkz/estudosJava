package execucao;

import entities.Funcionario;

import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;

public class SalarioFuncionario {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		List<Funcionario> listaFuncionarios = new ArrayList<>();
		
		System.out.println("Digite quantos funcionários deseja cadastrar: ");
		
		int n = sc.nextInt();
		
		for(int i = 1; i <= n; i++) {
			
			boolean verify = false;
			
			int id = 0;
			
			while(verify != true) {
				System.out.println("Digite o id do funcionário: ");
				int idInput = sc.nextInt();
				
				Funcionario isId = listaFuncionarios.stream().filter(x -> x.getId() == idInput).findFirst().orElse(null);
				
				if(isId != null){
					System.out.println("--------------");
					System.out.println("Não pode haver dois funcionários com o mesmo id na lista. Insira novamente.");
					System.out.println("--------------");
				}else {
					id = idInput;
					verify = true;
				}
			}
			
			System.out.println("Digite o nome do funcionário: ");
			String nome = sc.next();
			
			System.out.println("Digite o salário do funcionário: ");
			double salario = sc.nextDouble();
			
			Funcionario funcionario = new Funcionario(id, nome, salario);
			
			listaFuncionarios.add(funcionario);	
		}
		
		System.out.println("Digite o id do funcionario que deseja aumentar o salário: ");
		
		int id = sc.nextInt();
		
		Funcionario isId = listaFuncionarios.stream().filter(x -> x.getId() == id).findFirst().orElse(null);
		
		if(isId != null) {
			
			System.out.println("Digite em quantos x por centro o salário deve ser aumentado: ");
			int porCento = sc.nextInt();
			
			double salarioAtual = isId.getSalario();
			
			isId.setSalario(salarioAtual + ((salarioAtual * porCento) / 100) );
			
		}else {
			System.out.println("--------------");
			System.out.println("Não foi encontrado nenhum funcionário com esse id.");
			System.out.println("--------------");
		}
		
		System.out.println("Funcionários: ");
		for(Funcionario funcionario : listaFuncionarios) {
			System.out.println(funcionario);
		}

		
		
	}

}
