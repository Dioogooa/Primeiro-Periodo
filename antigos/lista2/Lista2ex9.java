import java.util.Scanner;

public class Lista2ex9 {
	public static void main(String[] args) {
		Scanner d = new Scanner(System.in);
		float precof;
		int preco = 0, aum = 0, desc = 0, dia, escolha;
		System.out.println("---------------------------------");
		System.out.println("LOCADORA GAMERS AGAINST THE WORLD");
		System.out.println("Seja bem vindo!! o que procura aqui?");
		System.out.println("[1] Lancamentos \n[2] Catalogo de jogos");
		System.out.print("Sua escolha [1 - 2]: ");
		escolha = d.nextInt();
		if (escolha < 1 || escolha > 2) {
			System.out.println("Escolha invalida");
		} else {
			System.out.print("\nQual valor do jogo selecionado: R$");
			preco = d.nextInt();
			System.out.println("Qual dia é hoje");
			System.out.println("[1] Domingo \n[2] Segunda-feira \n[3] Terca-feira \n[4] Quarta-feira \n[5] Quinta-feira \n[6] Sexta-feira \n[7] Sabado");
			System.out.print("Escolha: ");
			dia = d.nextInt();
			if (dia >= 1 && dia <=7) {
				if (dia == 2 || dia == 3 || dia == 5) {
					desc = preco * 40/100;
				}
				if (escolha == 1) {
					aum = preco * 15/100;
				}
			precof = preco - desc + aum;
			System.out.println("Valor total da compra: R$"+precof+"-"+aum+"-"+desc);
			} else {
				System.out.println("Dia invalido");
			}
		} 
		System.out.println("\nFDP - FDP - FDP - FDP - FDP");
	}
}