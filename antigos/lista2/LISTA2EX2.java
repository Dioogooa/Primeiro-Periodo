import java.util.Scanner;

class Lista2Ex2 {
	public static void lista2ex2() {
		Scanner d = new Scanner(System.in);
		int nmr, pt1 = 0, pt2 = 0, s1 = 0;
		float rzq = 0;
		String cond = " ";
		System.out.println("\nVERIFICADOR");
		System.out.print("Digite um numero de 4 digitos (xxxx)");
		nmr = d.nextInt();
		if (nmr > 999 && nmr <= 9999) {
			pt1 = nmr / 100;
			pt2 = nmr % 100;
			s1 = pt1 + pt2;
			rzq = s1 * s1;
			if (rzq == nmr) {
				cond = "Possui a caracteristica";
			} else {
				cond = "Nao possui a caracteristica";
			}
		System.out.println("O numero: "+nmr+ " ,"+cond);
		} else {
			System.out.println("Numero digitado invalido!");
		}
	}
}