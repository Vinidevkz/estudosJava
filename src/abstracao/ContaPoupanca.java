package abstracao;

public class ContaPoupanca extends Conta {
	private Double limiteDeposito;
	
	public ContaPoupanca() {
		
	}

	public ContaPoupanca(Integer numeroConta, String titularConta, Double valorConta, Double limiteDeposito) {
		super(numeroConta, titularConta, valorConta);
		this.limiteDeposito = limiteDeposito;
	}

	public Double getLimiteDeposito() {
		return limiteDeposito;
	}

	public void setLimiteDeposito(Double limiteDeposito) {
		this.limiteDeposito = limiteDeposito;
	}

	@Override
	public Double sacarDinheiro(Double quantia) {
		return 20.0;
		
	}
	

}
