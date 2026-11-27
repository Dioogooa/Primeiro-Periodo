import java.util.Scanner;

class Lista2ex5 {
	public static void lista2ex5() {
		Scanner d = new Scanner(System.in);
		int nmr, nmrE, d1,d2,d3,d4,d5, sobra;
		System.out.println("--------------------------");
		System.out.println("VERIFICADOR DE PALINDROMOS");
		System.out.println("\nDigite um numero de 5 digitos!");
		System.out.print("Numero: ");
		nmr = d.nextInt();
		if (nmr < 10000 || nmr > 99999) {
			System.out.println("Numero invalido [xxxxx]");
		}
		else {
			nmrE = nmr;
			d1 = nmr / 10000;
			sobra = nmr % 10000;
			d2 = sobra / 1000;
			sobra = sobra % 1000;
			d3 = sobra / 100;
			sobra = sobra % 100;
			d4 = sobra / 10;
			d5 = sobra % 10;
			if (d1 == d5 && d2 == d4) {
				System.out.println("Dado o numero: "+nmrE);
				System.out.println("Forma um Polindromo!!");
			}
			else {
				System.out.println("Dado o numero: "+nmrE);
				System.out.println("Nao forma um Polindromo :/ ");
			}
		}
		System.out.println("\nFIM -- FIM -- FIM -- FIM -- FIM");
	} 
}