import java.util.Scanner;

class Lista2ex18 {
	public static void lista2ex18() {
		Scanner d = new Scanner(System.in);
		String nome, tpPulv = "";
		int pulv, areaPulv, agroT;
		float valor = 0, valorNovo, desc1 = 0, desc2 = 0, valorFinal, aum =0;
		System.out.println("======================");
		System.out.println("CAMPANHA FAZ TUDO LTDA");
		System.out.println("Preencha os campos para registro!");
		System.out.print("Nome: ");
		nome = d.nextLine();
		System.out.println("\nQual o tipo de pulverizacao desejada?");
		System.out.println("[1]: Ervas daninhas (R$5,00 por acre) \n[2]: Gafanhotos (R$10,00 por acre) \n[3]: Broca (R$15,00 por acre) \n[4]: Mata-tudo (R$25,00 por acre)");
		System.out.print("Escolha: ");
		pulv = d.nextInt();
		if (pulv < 1 || pulv > 4) {
			System.out.println("Escolha invalida - ERRO-PULV");
		}
		else {
			System.out.print("\nArea a ser pulverizada(Acres)");
			areaPulv = d.nextInt();
			System.out.println("Deseja agrotoxico? \n1.Sim \n2.Nao");
			System.out.print("Escolha: ");
			agroT = d.nextInt();
			if (agroT >= 1 && agroT <=2) {
				switch (pulv) {
					case 1:
						tpPulv = "Erva daninhas";
						valor = areaPulv * 5;
						break;
					case 2:
						tpPulv = "Gafanhotos";
						valor = areaPulv * 10;
						break;
					case 3:
						tpPulv = "Broca";
						valor = areaPulv * 15;
						break;
					case 4:
						tpPulv = "Matar tudo";
						valor = areaPulv * 25;
						break;
				}
				if (areaPulv > 300) {
					desc1 = valor * 5/100;
				}
				if (valor >= 1750) {
					valorNovo = valor - 1750;
					desc2 = valorNovo * 10/100;
				}
				if (agroT == 1) {
					desc1 = 0;
					desc2 = 0;
					aum = valor * 13/100;
				}
				valorFinal = valor - desc1 - desc2 + aum;
				System.out.println("\nFazendeiro: " +nome);
				System.out.println("Voce optou pela opcao de pulverizacao: "+tpPulv);
				System.out.println("Valor total: R$"+valorFinal);
			} else {
				System.out.println("Escolha invalida - ERRO AGROT");
			}
		} 
		System.out.println("\nFIM -- FIM -- FIM -- FIM");
	}
}