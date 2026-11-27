import java.util.Scanner;

public class Lista2ex19 {
	public static void main(String[] args) {
		Scanner d = new Scanner(System.in);
		int n1, n2, n3, nMaior, nMeio=0, nMenor;
		System.out.println("=========================");
		System.out.println("APONTADOR DE MAIOR NUMERO");
		System.out.print("\nDigete o primeiro número: ");
		n1 = d.nextInt();
		System.out.print("\nDigete o segundo número: ");
		n2 = d.nextInt();
		System.out.print("\nDigete o terceiro número: ");
		n3 = d.nextInt();
		if (n1 > n2 && n1 > n3) {
			nMaior = n1;
		}
		else 
			if (n2 > n1 && n2 > n3) {
				nMaior = n2;
			} 
			else {
				nMaior = n3;
			}
		
		if (nMaior == n1) {
			if (n2 > n3) {
				nMeio = n2;
			} else {
				nMeio = n3; 
			}
		}
		if (nMaior == n2) {
			if (n1 > n3) {
				nMeio = n1;
			}
			else {
				nMeio = n3;
			}
		}
		if (nMaior == n3) {
			if (n1 > n2) {
				nMeio= n1;
			} 
			else  {
				nMeio = n2;
			}
		}
		
		if (n1 < n2 && n1<n3) {
			nMenor = n1;
		} 
		else
			if (n2 < n1 && n2 < n3) {
				nMenor = n2;
			} 
			else {
				nMenor = n3;
			}
		System.out.println(nMaior+ "-" +nMeio+ "-" +nMenor);
	}
}