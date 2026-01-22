package entities;

public class Professor extends Pessoa {
	
	private String materias;
	private Double salario;
	
	public Professor() {
		
	}

	public Professor(String nome, Integer idade, String descricao, String materias, Double salario) {
		super(nome, idade, descricao);
		this.materias = materias;
		this.salario = salario;
	}

	public String getMaterias() {
		return materias;
	}

	public void setMaterias(String materias) {
		this.materias = materias;
	}

	public Double getSalario() {
		return salario;
	}

	public void setSalario(Double salario) {
		this.salario = salario;
	}
	
	

}
