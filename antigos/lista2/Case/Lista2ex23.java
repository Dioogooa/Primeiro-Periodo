import java.util.Scanner;
class Lista2ex23 {
	public static void lista2ex23() {
		Scanner d = new Scanner(System.in);
		char conceito;
		String msg;
		float nLab, nAv, nEx, nfLab, nfAv, nfEx, media, peso1, peso2, peso3;
		System.out.println("--------------------------");
		System.out.println("MEDIA - AVALIAÇÃO CONCEITO");
		System.out.print("\nDigite sua nota de Laboratorio(0-10): ");
		nLab = d.nextFloat();
		if (nLab >= 1 && nLab <= 10) {
			System.out.print("Digite sua nota de Avaliação Semestral(0-10): ");
			nAv = d.nextFloat();
			if (nAv >= 1 && nAv <= 10) {
				System.out.print("Digite sua nota do Exame final(0-10): ");
				nEx = d.nextFloat();
				if (nEx >= 1 && nEx <= 10) {
					nfLab = nLab / 5;
					nfAv = nAv * 0.3f;
					nfEx = nEx / 2;
					media = nfLab + nfAv + nfEx;
					if (media >= 8 && media <= 10) {
						conceito = 'A';
						msg = "Parabens, você é um otimo aluno!";
					} else
						if (media >= 7 && media <8) {
							conceito = 'B';
							msg = "Parabens!";
						} else
							if (media >=6 && media < 7) {
								conceito = 'C';
								msg = "Aprovado!";
							} else 
								if (media >= 5 && media < 6) {
									conceito = 'D';
									msg = "Reprovado :/";
								} else {
									conceito = 'E';
									msg = "Reprovado :/";
								}
				System.out.printf("\nSua media final é: %.1f!",media);
				System.out.println("\nSeu conceito: "+conceito+","+msg);
				} else {
					System.out.println("\nErro - nEx Invalida");
				}
			} else {
				System.out.println("\nErro - nAv Invalida");
			}
		} else {
			System.out.println("\nErro - nLab Invalida");
		}
	System.out.println("\nFIM -- FIM -- FIM -- FIM");
	} 
}