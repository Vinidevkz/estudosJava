package estudosJava;

public class Encapsulamento {
	
	//palavra "private" para encapsular as informações:
	private String name;
	private int age;
	private double money;
	
	//getter para acessar o atributo:
	public String getName() {
		return name;
	}
	
	public int getAge() {
		return age;
	}
	
	public double getMoney() {
		return money;
	}
	
	//setter para mudar o atributo:
	public void setName(String name) {
		this.name = name;
	}
	
	public void setAge(int age) {
		this.age = age;
	}
	
	public void setMoney(double money) {
		this.money = money;
	}

}
