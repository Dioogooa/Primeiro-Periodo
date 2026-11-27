import java.util.Scanner;

class Lista2ex6 {
	public static void lista2ex6() {
		Scanner d = new Scanner(System.in);
		int n, rqInt;
		double rq = 0;
		String cond = " ";
		System.out.println("-----------------");
		System.out.println("QUADRADO PERFEITO");
		System.out.print("\nDigite um numero inteiro: ");
		n = d.nextInt();
		rq = Math.sqrt(n);
		rqInt = (int) rq;
		if (n >= 0) {
			if (rqInt * rqInt == n) {
				cond = "Forma um Quadrado perfeito!";
			} else {
				cond = "Não forma um quadrado perfeito :/";
			}
			System.out.println("\nO numero: "+n+" ,que tem como raiz: "+rq);
			System.out.println(cond);
			System.out.println("\nFIM -- FIM -- FIM -- FIM");
		}
	}
}