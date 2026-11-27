import java.util.Scanner;

public class Lista2ex3 {
	public static void main(String[] args) {
		Scanner d = new Scanner(System.in);
		float valor, desc, vparc, vtotal;
		int qtdparc, fpgm;
		String escolha = " ";
		System.out.print("Digite o valor da compra: R$");
		valor = d.nextFloat();
		System.out.println("\nQual a forma de pagamento desejada? \n[1] A vista \n[2] Cartao ");
		System.out.print("Qual a forma desejada []:");
		fpgm = d.nextInt();
		desc = 0;
		if (fpgm == 1) {
			vtotal = valor - (valor * 5/100);
			desc = valor - vtotal;
			escolha = "A vista";
			System.out.println("A compra no valor de: R$"+valor+ "\nForma de pagamento o escolhido: "+escolha);
			System.out.println("Ficou no valor total de: R$"+vtotal+ " com desconto de: R$"+desc);
		} else {
			if (fpgm == 2) {
				vtotal = 0;
				vparc = 0;
				System.out.println("\nEm quantas vezes deseja parcelar? \n[1] Uma vez \n[2] Duas vezes \n[3] Tres vezes");
				System.out.print("\nDigete o numero correspondente a quantidade de parcelas desejadas:");
				qtdparc = d.nextInt();
				if (qtdparc == 1) {
					vtotal = valor + (valor * 8/100);
					vparc = vtotal;
					escolha = "No cartao a vista";
				} else {
					if (qtdparc == 2) {
						vtotal = valor + (valor * 8/100);
						vparc = vtotal / qtdparc;
						escolha = "Parcelado em Duas vezes";
					} else {
						if (qtdparc == 3) {
							vtotal = valor + (valor * 8/100);
							vparc = vtotal / qtdparc;
							escolha = "Parcelado em tres vezes";
						} else {
							System.out.println("Escolha invalida");
						}
					}
				}
			System.out.println("A compra no valor de: R$"+valor+ "\nForma de pagamento escolhida: "+escolha);
			System.out.println("Ficou no valor total de: R$"+vtotal+ " com parcelas de: R$"+vparc);	
			} else {
				System.out.println("Forma de pagamento Invalida, Apenas [V/P]");
			}
		}
		System.out.println("fdP");
	}
}
