package estudosJava;

public class Triangle {

	public double a;
	public double b;
	public double c;
	
	public double calcularArea(double tA, double tB, double tC) {
		double result;
		
		result = ((tA + tB + tC) / 2.0);
		double area = Math.sqrt(result * (result - tA) * (result - tB) * (result - tC));
		
		return area;
	}
	
}
