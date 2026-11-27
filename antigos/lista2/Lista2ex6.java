import java.util.Scanner;

public class LISTA2EX6 {
	public static void lista2ex6() {
		Scanner d = new Scanner(System.in);
		int n;
		double rq = 0;
		String cond = " ";
		System.out.println("-----------------");
		System.out.println("QUADRADO PERFEITO");
		System.out.print("\nDigite um numero inteiro: ");
		n = d.nextInt();
		rq = Math.sqrt(n);
		if (rq > 0) {
			if ((n % 10 == 2) || (n % 10 == 3) || (n % 10 == 7 ) || (n % 10 == 8)) {
				cond = "Nao e um quadrado perfeito";
			} else {
				cond = "forma um Quadrado pefeito";
			}
		System.out.printf("\nO numero inteiro: %d\nQue tem como raiz %.1f ,%s%n", n ,rq, cond);	
		} else {
			System.out.println("Raiz negativa, nao forma quadrado perfeito");
		}
	}
}