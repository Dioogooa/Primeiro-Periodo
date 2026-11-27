import java.util.Scanner;

public class Lista2ex2 {
	public static void main(String[] args) {
		Scanner d = new Scanner(System.in);
		String nome, cond;
		int idade;
		System.out.println("=====================");
		System.out.println("Sistema de Maioridade");
		System.out.print("Digite seu nome completo: ");
		nome = d.nextLine();
		System.out.print("Digite sua idade: ");
		idade = d.nextInt();
		if (idade >= 18) {
			cond = "Maior";
		} else {
			cond = "Menor";
		}
		System.out.println("\nRESULTADO");
		System.out.println(nome+ " tem " +idade+ " anos e e de " +cond);
	}
}