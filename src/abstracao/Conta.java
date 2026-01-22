package abstracao;

public abstract class Conta {
	private Integer numeroConta;
	private String titularConta;
	private Double valorConta;
	
	public Conta() {
		
	}

	public Conta(Integer numeroConta, String titularConta, Double valorConta) {
		super();
		this.numeroConta = numeroConta;
		this.titularConta = titularConta;
		this.valorConta = valorConta;
	}

	public Integer getNumeroConta() {
		return numeroConta;
	}

	public void setNumeroConta(Integer numeroConta) {
		this.numeroConta = numeroConta;
	}

	public String getTitularConta() {
		return titularConta;
	}
	
	

	public void setTitularConta(String titularConta) {
		this.titularConta = titularConta;
	}

	public Double getValorConta() {
		return valorConta;
	}

	public void setValorConta(Double valorConta) {
		this.valorConta = valorConta;
	}
	
	public abstract Double sacarDinheiro(Double quantia);
}
