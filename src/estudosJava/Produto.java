package estudosJava;

public class Produto {

	public String name;
	public double price;
	public int qtdStock;
	
	//Construtor padrão
	public Produto() {
		
	}
	
	//Construtor 1:
	public Produto(String name, double price, int qtdStock) {
		this.name = name;
		this.price = price;
		this.qtdStock = qtdStock;
	}
	
	//Construtor 2:
	public Produto (String name, double price) {
		this.name = name;
		this.price = price;
	}
	
	public double totalValueInStock() {
		return price * qtdStock;
	}
	
	public void addProducts(int quantities) {
		this.qtdStock += quantities;
	}

	public void removeProducts(int quantities) {
		this.qtdStock -= quantities;
	}
	
	@Override
	public String toString() {
		return "Nome do produto: " + name + "\nPreço do produto: $" + price + "\nEstoque: " + qtdStock;
	}
	
}
