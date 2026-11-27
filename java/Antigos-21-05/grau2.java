import java.util.Scanner;

public class grau2 {
	public static void main(String[] args) {
		Scanner d = new Scanner(System.in);
		float a, b, c;
		double delta, x1, x2;
		System.out.print("Digite o valor de A: ");
		a = d.nextFloat();
		if (a != 0) {
		System.out.print("Digite o valor de B: ");
		b = d.nextFloat();
		System.out.print("Digite o valor de C: ");
		c = d.nextFloat();
		delta = b*b - 4*a*c;
			if (delta < 0) {
				System.out.println("Não existe Raiz");
			} else {
				x1 = (-b + Math.sqrt(delta))/2*a;
				if (delta == 0) {
					x2 = x1;
				}
				else {
					x2 = (-b - Math.sqrt(delta))/2*a;
				}
			System.out.println("x1: "+x1+" x2: "+x2);
			}
		} else {
			System.out.println("Não é de 2º grau");
		}
		System.out.println("FDP");
	}
}