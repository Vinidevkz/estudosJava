package banco;

public class ContaBancaria {
	
	private int numConta;
	private String nomeTitular;
	private double saldoConta;
	
	
	public ContaBancaria(int numConta, String nomeTitular, double saldoConta) {
		super();
		
		this.numConta = numConta;
		this.nomeTitular = nomeTitular;
		this.saldoConta = saldoConta;	
	}
	
	public ContaBancaria(int numConta, String nomeTitular) {
		super();
		
		this.numConta = numConta;
		this.nomeTitular = nomeTitular;
	}
	
	public String getNomeTitular() {
		return nomeTitular;
	}
	public void setNomeTitular(String nomeTitular) {
		this.nomeTitular = nomeTitular;
	}
	public double getSaldoConta() {
		return saldoConta;
	}
	public void setSaldoConta(double saldoConta) {
		this.saldoConta = saldoConta;
	}
	public int getNumConta() {
		return numConta;
	}
	
	//
	
	public String depositoConta(double deposito) {
		this.saldoConta += deposito;
		
		return "Seu saldo atual é de: " + this.saldoConta;
	}
	
	public String saqueConta(double saque) {
		this.saldoConta -= (saque + 5);
		
		return "Seu saldo atual é de: " + this.saldoConta;
	}
	
	//
	
	
}
