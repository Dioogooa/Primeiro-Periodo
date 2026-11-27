import java.util.Scanner;

//Fazer um programa que leia idada de uma pessoa e:
//- Não-eleitor (abaixo de 16 anos);
//- Eleitor Obrigatório (entre 18 e 65 anos);
//- Eleitor facultativo (entre 16 e 18 anos e maior de 65 anos).

public class Lista2ex14 {
	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		int idade;
		String msg;
		System.out.println("--------");
		System.out.println("Bem vindo");

		System.out.print("\nDigite sua idade -->");
		idade = input.nextInt();

		while (idade != 0) 
		{
			if (idade < 16) {
				msg = "Nao eleitor";
			} else {
				if ((idade >= 16 && idade <= 18) || (idade > 65 && idade < 100)) {
					msg = "Eleitor nao facultativo";
				} else {
					if (idade >= 100) {
						msg = "Voce ta vivo ainda?";
					} else {
						msg = "Eleitor obrigatorio";
					}
				}
			}
			System.out.printf("Seu status eleitoral [ %s ]", msg);
			System.out.print("\n\nDigite sua idade (0 p sair) -->");
			idade = input.nextInt();
			if (idade == 0) {
				System.out.println("Saindo...");
			}
		}
	}
}