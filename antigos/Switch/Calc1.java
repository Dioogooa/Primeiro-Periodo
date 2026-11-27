import java.util.Scanner;

public class Calc1 {
	public static void main(String[] args) {
		Scanner d = new Scanner(System.in);
		int escolha1;
		String escolha2 = " ";
		float n1, n2, result = 0;
		System.out.println("Escolha uma opção: ");
		System.out.println("[1] Adição ");
		System.out.println("[2] Subtração ");
		System.out.println("[3] Multiplicação ");
		System.out.println("[4] Divisão ");
		System.out.println("[5] Sair ");
		System.out.print("Opção: ");
		escolha1= d.nextInt();
		if (escolha1 >= 1 && escolha1 <= 4) {
			System.out.print("Digite o valor de n1: ");
			n1 = d.nextFloat();
			System.out.print("Digite o valor de n2: ");
			n2 = d.nextFloat();
			switch (escolha1) {
				case 1:
					result = n1 + n2;
					escolha2= "Adição";
					break;
				case 2:
					result = n1 - n2;
					escolha2= "Subtração";
					break;
				case 3:
					result = n1 * n2;
					escolha2= "Multiplicação";
					break;
				case 4:
					result = n1 / n2;
					escolha2= "Divisão";
					break;
			}
		System.out.println("\nVoce escolheu "+escolha2);
		System.out.println("Resultado: "+result);
		} else {
			if (escolha1 == 5) {
				System.out.println("Saindo do programa...");
			} else {
				System.out.println("Escolha invalida");
			}
		}
	System.out.println("FDP");
	}
}
		