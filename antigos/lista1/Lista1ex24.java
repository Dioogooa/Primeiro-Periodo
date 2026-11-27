import java.util.Scanner;

public class Lista1ex25 {
	public static void main(String[] args) {
		Scanner d = new Scanner(System.in) ;
		float valor, aVista, cartao, vezes2, vezes3, vezes4, vezes5, descVista, descCartao;
		float parc2, parc3, parc4, parc5;
		int escolha;
		System.out.print("Qual o valor da compra? (R$) ");
		valor = d.nextFloat();
		System.out.println("Qual a forma de pagamento desejada? \n(1) A vista \n(2) Cartão \n(3) 2x \n(4) 3x \n(5) 4x \n(6) 5x");
		System.out.print("Escolha o numero referente a forma de pagamento: ");
		escolha = d.nextInt();
		if (escolha == 1) {
			aVista = valor - (valor * 10 / 100);
			descVista = valor - aVista;
			System.out.println("A vista: R$"+aVista);
			System.out.println("Voce recebe desconto no valor de: R$" +descVista);
		} 
		else if (escolha == 2) {
			cartao = valor - (valor * 5 / 100);
			descCartao = valor - cartao;
			System.out.println("No cartão: R$"+cartao);
			System.out.println("Voce recebe um desconto no valor de: R$" +descCartao);
		} 
		else if (escolha == 3) {
			vezes2 = valor + (valor * 3 / 100);
			parc2 = vezes2 / 2;
			System.out.println("O valor parcelado ficará um total de: R$"+vezes2);
			System.out.println("Sendo duas parcelas de: R$"+parc2);
		} 
		else if (escolha == 4) {
			vezes3 = valor + (valor * 5 / 100);
			parc3 = vezes3 / 3;
			System.out.println("O valor parcelado ficará um total de: R$"+vezes3);
			System.out.println("Sendo três parcelas de: R$"+parc3);
		}
		else if (escolha == 5) {
			vezes4 = valor + (valor * 7 / 100);
			parc4 = vezes4 / 4;
			System.out.println("O valor parcelado ficará um total de: R$"+vezes4);
			System.out.println("Sendo quatro parcelas de: R$"+parc4);
		} 
		else if (escolha == 6) {
			vezes5 = valor + (valor * 10 / 100);
			parc5 = vezes5 / 5;
			System.out.println("O valor parcelado ficará um total de: R$"+vezes5);
			System.out.println("Sendo cinco parcelas de: R$"+parc5);
		}
		System.out.println("\nFDP");
	}
}