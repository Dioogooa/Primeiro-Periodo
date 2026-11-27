import java.util.Scanner;

class Lista2ex1 {
	public static void lista2ex1() {
		Scanner d = new Scanner(System.in);
		int n1, n2, n3, nMaior;
		System.out.println("=========================");
		System.out.println("APONTADOR DE MAIOR NUMERO");
		System.out.print("Digete o primeiro número: ");
		n1 = d.nextInt();
		System.out.print("Digete o segundo número: ");
		n2 = d.nextInt();
		System.out.print("Digete o terceiro número: ");
		n3 = d.nextInt();
		if (n1 > n2 && n1>n3) {
			System.out.println("");
			System.out.println("O maior número é: " +n1+" e corresponde ao n1");
		} else {
			if (n2 > n1 && n2 > n3) {
				System.out.println("");
				System.out.println("O maior número é: "+n2+ " e corresponde ao n2");
			} else {
				System.out.println("");
				System.out.println("O maior número é: "+n3+ " e corresponde ao n3");
			}
		} System.out.println("\nFIM - FIM - FIM - FIM");
	}
}