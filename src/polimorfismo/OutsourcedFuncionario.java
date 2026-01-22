package polimorfismo;

public class OutsourcedFuncionario extends Funcionario {
	private Double additionalCharge;
	
	public OutsourcedFuncionario() {
		
	}

	public OutsourcedFuncionario(String name, Integer hours, Double valuePerHour, Double additionalCharge) {
		super(name, hours, valuePerHour);
		this.additionalCharge = additionalCharge;
	}

	public Double getAdditionalCharge() {
		return additionalCharge;
	}

	public void setAdditionalCharge(Double additionalCharge) {
		this.additionalCharge = additionalCharge;
	}
	
	//methods
	
	@Override
	public Double pagamento() {
		Double payment = this.getValuePerHour() * this.getHours();
		Double bonus = (additionalCharge * 110) / 100;
		payment += bonus;
		return payment;
	}
}
