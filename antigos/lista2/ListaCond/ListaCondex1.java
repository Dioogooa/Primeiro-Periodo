import java.util.Scanner;

public class Lista2ex1 {
	public static void main(String[] args) {
		Scanner d = new Scanner(System.in);
		float x, f;
		System.out.println("========================");
		System.out.println("Calculadora de funcao F!");
		System.out.print("Digite o valor de (x): ");
		x = d.nextFloat();
		if ( x > 1) {
			f = 2 + (x*x);
		} else {
			if (x < 1) {
				f = 4 - (x*x);
			} else {
				f = 2;
			}
		} 
		System.out.println("\nO valor da funcao de F(x) levando em consideracao o valor de X: "+x+" !");
		System.out.println("Resultado f(x): "+f);
		System.out.println("\nFDP ");
	}
}