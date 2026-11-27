import java.util.Scanner;

class Lista2ex14 {
	public static void lista2ex14() {
		Scanner d = new Scanner(System.in);
		int idade, anoNasc, anoAtual = 2025;
		String cond = " ";
		System.out.println("================");
		System.out.println("CLASSE ELEITORAL");
		System.out.println("================");
		System.out.print("\nDigite seu ano de nascimento: ");
		anoNasc = d.nextInt();
		idade = anoAtual - anoNasc;
		if (idade < 16) {
			cond = "Nao-eleitor ";
		} else 
			if (idade >= 18 && idade<= 65) {
				cond = "Eleitor obrigatorio ";
			} else {
				cond = "Eleitor facultativo ";
			}
		System.out.println("Sua condicao eleitoral: "+cond);
		System.out.println("\nFIM -- FIM -- FIM -- FIM");
	}
}