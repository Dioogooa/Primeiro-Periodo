import java.util.Scanner;

class Lista2ex19 {
	public static void lista2ex19() {
		Scanner d = new Scanner(System.in);
		int n1, n2, n3, nMaior, nMeio=0, nMenor;
		System.out.println("=========================");
		System.out.println("NUMERO EM ORDEM CRESCENTE");
		System.out.print("Digete o primeiro número: ");
		n1 = d.nextInt();
		System.out.print("Digete o segundo número: ");
		n2 = d.nextInt();
		System.out.print("Digete o terceiro número: ");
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
		System.out.println("\nDado essas entradas, o Maior numero: "+nMaior);
		System.out.println("Numero do meio: "+nMeio+", Menor numero: "+nMenor);
		System.out.println("\nFIM -- FIM -- FIM -- FIM");
	} 
}