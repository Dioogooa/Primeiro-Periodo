import java.util.Scanner;
class Lista2ex24 {
	public static void lista2ex24() {
		Scanner d = new Scanner(System.in);
		int n1, n2, n3, n4;
		System.out.println("----------------------------------------");
		System.out.println("Escreva tres numeros em ordem crescente!");
		System.out.print("N1: ");
		n1 = d.nextInt();
		System.out.print("N2: ");
		n2 = d.nextInt();
		if (n2 > n1) {
			System.out.print("N3: ");
			n3 = d.nextInt();
			if (n3 > n2) {
				System.out.println("Agora digite qualquer numero!");
				System.out.print("N4: ");
				n4 = d.nextInt();
				if (n4 <= n1) {
					System.out.println("\nEm ordem decresente: "+n3+","+n2+","+n1+","+n4+".");
				} else
					if (n4 > n1 && n4 <= n2) {
						System.out.println("\nEm ordem decresente: "+n3+","+n2+","+n4+","+n1+".");
					} else 
						if (n4 > n2 && n4 <= n3) {
							System.out.println("\nEm ordem decresente: "+n3+","+n4+","+n2+","+n1+".");
						} else {
							System.out.println("\nEm ordem decresente: "+n4+","+n3+","+n2+","+n1+".");
						}
			} else {
				System.out.println("\nErro - ORDEM CRESCENTE!");
			}
		} else {
			System.out.println("\nErro - ORDEM CRESCENTE!");
		}
	System.out.println("\nFIM -- FIM -- FIM -- FIM");
	}
}