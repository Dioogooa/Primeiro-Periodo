import java.util.Scanner;

public class Lista2ex16 {
	public static void main(String[] args) {
		Scanner d = new Scanner(System.in);
		String escolha = " ", combus = " ";
		float lts = 0, precoTotal = 0, G = 6.328f, D = 4.784f, A = 4.644f; 
		System.out.println("***********************");
		System.out.println("POSTO MANGUEIRAO ONLINE");
		System.out.println("***********************");
		System.out.println("\nCOMBUSTIVEIS \nA - Alcool (R$4,644) \nD - Diesel (R$4,784) \nG - Gasolina (R$6,328)");
		System.out.print("\nDigite o letra correspondete a escolha\n[A - D - G]: ");
		escolha = d.nextLine();
		if (escolha.equals("A") || escolha.equals("D") || escolha.equals("G")) {
			System.out.print("Quantos litros deseja abastecer: ");
			lts = d.nextFloat();
			if (escolha.equals("A")) {
				precoTotal = lts * A;
				combus = "Alcool";
			} 
			else 
				if (escolha.equals("D")) {
					precoTotal = lts * D;
					combus = "Diesel";
				} 
				else
					if (escolha.equals("G")) {
						precoTotal = lts * G;
						combus = "Gasolina";
					} 
			System.out.println("\nVoce optou por "+combus);
			System.out.println("Quantidade desejada: "+lts+" litros");
			System.out.println("Valor total: R$"+precoTotal);
		} else {
			System.out.println("Escolha invalida [A - D - G]");
		}
		System.out.println("\n\nFDP - FDP - FDP - FDP - FDP");
	}
}	