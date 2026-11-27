import java.util.Scanner;

public class Lista1ex27 {
	public static void main(String[] args) {
		Scanner d = new Scanner(System.in);
		int lata, m, v, lata1;
		System.out.print("Quantos metros quadrados tem o area que deseja pintar? ");
		m = d.nextInt();
		lata = m / 3;
		v = lata * 80;
		if (m % 3 == 0 ) {
			System.out.println("Voce ira precisar de "+lata+" lata(s) de tinta e isso custara "+v+ "R$");
		} else if (m / 3 != 0) {
			lata = lata + 1;
			v = lata * 80;
			System.out.println("Voce ira precisar de "+lata+" lata(s) de tinta e isso custara "+v+ "R$");
		}
	}
}