package entities;

public class Aluno extends Pessoa {

	private String ra;
	private Double nota;
	private Integer semestreAtual;
	
	public Aluno() {	
	}

	public Aluno(String nome, Integer idade, String descricao, String ra, Double nota, Integer semestreAtual) {
		//usa o contrutor da superclasse "Pessoa" 
		super(nome, idade, descricao);
		
		this.ra = ra;
		this.nota = nota;
		this.semestreAtual = semestreAtual;
	}
	
	public String getDescricao() {
		//não da erro, pois o atributo "descricao" está com o modificador "protected";
		return descricao;
	}

	public String getRa() {
		return ra;
	}

	public void setRa(String ra) {
		this.ra = ra;
	}

	public Double getNota() {
		return nota;
	}

	public void setNota(Double nota) {
		this.nota = nota;
	}

	public Integer getSemestreAtual() {
		return semestreAtual;
	}

	public void setSemestreAtual(Integer semestreAtual) {
		this.semestreAtual = semestreAtual;
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append(getNome() + "\n");
		sb.append(getIdade() + "\n");
		sb.append(getDescricao() + "\n");
		sb.append(getRa() + "\n");
		sb.append(getNota() + "\n");
		sb.append(getSemestreAtual() + "\n");
		
		return sb.toString();
	}
	
	
	
	
}
