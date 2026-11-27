import java.util.Scanner;

class Lista2ex10 {
	public static void lista2ex10() {
		Scanner d = new Scanner(System.in);
		String nP;
		int consAno;
		float vLts = 5.40f, novoVLts, consMes, aum;
		System.out.println("--------------------");
		System.out.println("SHELF DISTRIBUIDORA");
		System.out.println("Preço antigo --> R$5,40 por Litro");
		System.out.print("Nome do posto: ");
		nP = d.nextLine();
		System.out.println("\nQual seu consumo anual (lts)?");
		System.out.print("CONSUMO: ");
		consAno = d.nextInt();
		consMes = consAno / 12;
		if (consMes < 50000) {
			aum = vLts * 20/100;
		} 
		else {
			aum = vLts  * 12/100;
		}
		novoVLts = vLts + aum;
		System.out.println("\nPosto: "+nP);
		System.out.printf("Novo valor reajustado: R$ %.2f por Litro", novoVLts);
		System.out.println("");
		System.out.println("FIM -- FIM -- FIM -- FIM");
	}
}