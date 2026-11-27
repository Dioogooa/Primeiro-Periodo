import java.util.Scanner;

class Lista2ex3 {
	public static void lista2ex3() {
		Scanner d = new Scanner(System.in);
		float a, b, c;
		String cond = " ", msg = " ";
		System.out.println("=========================");
		System.out.println("VERIFICADOR DE TRIANGULOS");
		System.out.print("\nDigite um lado: ");
		a = d.nextFloat();
		System.out.print("Digete o valor do outro lado: ");
		b = d.nextFloat();
		System.out.print("Digite o valor da base: ");
		c = d.nextFloat();
		if (a < b + c && b < a + c && c < a + b) {
			msg = " e possivel formar um triangulo!! ";
			if (a == b && a == c) {
				cond = "Equilatero! ";
			} else 
				if (a == b || c == a || b == c) {
					cond = "Isoceles! ";
				} else 
					if (a != b || a!=c) {
						cond = "Escaleno ";
					}		
		} else {
			msg = " ,nao forma um triangulo :/ ";
		}
		if (msg.equals(" e possivel formar um triangulo!! ")) {
			System.out.println("\nDados os numeros" +msg+ "\nE forma um triangulo: "+cond);
		} else {
			System.out.println("\nDados os numeros" +msg);
		}
		System.out.println("\nFIM - FIM - FIM - FIM - FIM");
	}
}