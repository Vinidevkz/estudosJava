package execucao;

import entities.Aluno;

public class InstanciacaoAluno {

	public static void main(String[] args) {
		Aluno pedro = new Aluno("Vinicius", 20, "Aluno da Fatec ZL", "123456", 9.0, 2);
		
		System.out.println(pedro);
	}
	
	
}
