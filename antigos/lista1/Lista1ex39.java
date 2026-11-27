import java.util.Scanner;

public class Lista1ex39 {
	public static void main(String[] args) {
		Scanner d = new Scanner(System.in);
		double r, C, A, V;
		System.out.println("======================");
		System.out.println("CALCULADORA DE ESFERAS");
		System.out.println("======================");
		System.out.print("\n\nDIGITE O VALOR DO RAIO(CM): ");
		r = d.nextFloat();
		C = 2*3.14*r;
		A = (r*r) * 3.14;
		V = (4.0/3.0) * 3.14 * (r*r*r);
		System.out.println("\nDado o valor do raio " +r+ "cm Temos: ");
		System.out.println("COMPRIMENTO: "+C+ "cm \nAREA: "+A+ "cm \nVOLUME: "+V+ "cm");
		System.out.println("\nFIM DO PROGRAMA");
	}
}