import java.util.Scanner;

public class Lista1ex23 {
	public static void main(String[] args) {
		Scanner d = new Scanner(System.in);
		//variaveis
		double real, dol;
		//entrada de dados
		System.out.println("============================");
		System.out.println("Conversor de dolar para real");
		System.out.println("============================");
		System.out.print("Digete o valor em Dolar($): ");
		dol = d.nextDouble();
		//processamento
		real= dol * 5.89;
		//saida de dados
		System.out.print("\nO valor em real para o essa quantia em dollar e de: "+real+ "R$\n");
	}
}