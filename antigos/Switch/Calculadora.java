import java.util.Scanner;

public class Calculadora {
	public static void main(String[] args) {
		Scanner d = new Scanner(System.in);
		int escolha1;
		String escolha2 = " ";
		float n1, n2, result = 0;
		System.out.println("CALCULADORA");
		System.out.println("Escolha uma opção: ");
		System.out.println("[1] Soma \n[2] Subtração \n[3] Multiplicação \n[4] Divisão \n[5] Sair");
		System.out.print("Opção: ");
		escolha1 = d.nextInt();	
		if (escolha1 >= 1 && escolha1<=5) {		
			System.out.print("Digite o primeiro numero: ");
			n1 = d.nextFloat();
			System.out.print("Digite o segundo numero: ");
			n2 = d.nextFloat();
			switch (escolha1) {
				case 1:
					escolha2 = "soma";
					result = n1+n2;
					break;
				case 2: 
					escolha2 = "Subtração";
					result = n1-n2;
					break;
				case 3:
					escolha2 = "Multiplicação";
					result = n1*n2;
					break;
				case 4:
					escolha2 = "Divisão";
					result = n1/n2;
					break;
				case 5:
					System.out.println("Saindo do programa...");
					break;
			}
		} else {
			System.out.println("Escolha invalida");
		}
		System.out.println("\nVocê escolheu: "+escolha2);
		System.out.println("\nResultado: " +result);
		System.out.println("\nFDP");
	}
}