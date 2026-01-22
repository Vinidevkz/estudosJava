package abstracao;

public class Main {

	public static void main(String[] args) {

		//não é possível instanciar um objeto do tipo Conta, pois ela é uma classe abstrata.
		//Conta conta1 = new Conta();
		
		//aqui já é possível, pois conta é do TIPO conta, mas o objeto que será guardado dentro
		//dela será do tipo ContaPoupanca, e sua instanciação é aceita normalmente.
		Conta conta2 = new ContaPoupanca();
		
		
		
	}
	
	

}
