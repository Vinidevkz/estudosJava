package execucao;

import entities.Aluno;
import entities.Pessoa;
import entities.Professor;

public class UpcastingDowncasting {

	public static void main(String[] args) {

		//UPCASTING da classe Aluno -> Pessoa:
		
		Pessoa pedro = new Pessoa("Pedro", 18, "Aluno da Fatec");
		Aluno joão = new Aluno("Pedro", 18, "Aluno da Fatec", "1234", 9.0, 2);
		
		//por "pessoa1" ser do tipo "Pessoa", ele pode receber objetos do tipo "Aluno",
		//pois a classe "Aluno" também é uma pessoa. 
		Pessoa pessoa1 = joão;
		Pessoa pessoa2 = new Aluno("Matheus", 28, "Aluno da Fatec", "1234", 10.0, 5);
		
		
		
		
		//DOWNCASTING da classe Pessoa -> Aluno;
		
		Pessoa matheus = new Aluno("Matheus", 28, "Aluno da Fatec", "1234", 10.0, 5);
		Pessoa prof = new Professor("Roberto", 58, "Professor da Fatec", "Matemática", 2800.0);
		
		//"todo Aluno é uma Pessoa, mas nem toda Pessoa é um aluno.". Para atribuir um objeto
		//do tipo Pessoa à um do tipo Aluno, é preciso converter o objeto da superclasse para
		//o tipo da subclasse:
		Aluno pessoa3 = (Aluno) matheus;
		
		//isso ocasiona em um erro de execução, pois a classe "Professor" é uma Pessoa, mas ela NÃO
		//É UM "Aluno":
		//Aluno pessoa4 = (Aluno)prof;
		
		if(prof instanceof Aluno) {
			Aluno pessoa4 = (Aluno) prof;
			prof.getNome();
		}
		
		
	}

}
