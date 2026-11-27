import java.util.Scanner;

class Lista2ex21 {
	public static void lista2ex21() {
		Scanner d = new Scanner(System.in);
		String nome;
		int  dosagem = 0, idade;
		float peso, qtdGotas;
		System.out.println("---------------------");
		System.out.println("UNIMED MEDICOS UNIDOS");
		System.out.println("---Auxilio Dosagem---");
		System.out.println("\nCADASTRO ");
		System.out.print("Nome: ");
		nome = d.nextLine();
		System.out.print("Digite sua idade: ");
		idade = d.nextInt();
		System.out.print("Qual seu peso atual: ");
		peso = d.nextInt();
		if (idade >= 12 && peso >= 60) {
			dosagem = 1000;
		}
		else 
			if (idade >=12 && peso <60) {
				dosagem = 875;
			}
			else 
				if (idade < 12) {
					if (peso >= 5 && peso <= 9) {
						dosagem = 125;
					} else
						if (peso >= 9.1 && peso <=16) {
							dosagem = 250;
						} else 
							if (peso >= 16.1 && peso <= 24) {
								dosagem = 375;
							} else 
								if (peso >= 24.1 && peso <= 30) {
									dosagem = 500;
								} else 
									if (peso > 30) {
										dosagem = 750;
									}
				}
		qtdGotas = dosagem / 25;
		System.out.println("\nOla, "+nome+", dado a sua dosagem: "+dosagem+"mg");
		System.out.println("Quantidade de gotas: "+qtdGotas);
		System.out.println("\nFIM == FIM == FIM == FIM == FIM");
	}
}
	