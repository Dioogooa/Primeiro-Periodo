import java.util.Scanner;

public class Lista2ex22 {
	public static void main(String[] args) {
		Scanner d = new Scanner(System.in);
		int mesAtual=0,data, r, d1, d2, d3, d4 = 0, placaB=0;
		String placaA, mesPgm = " ";
		System.out.println("---------------------------------");
		System.out.println("    Bem vindo ao DUT - 2025      ");
		System.out.println("Verificador de renovação de placa");
		System.out.print("\nDigite a primeira parte da sua placa(ex:ABC):");
		placaA = d.nextLine();
		if (placaA.length() > 3) {
				System.out.println("Erro placaA");
		} else {
			System.out.print("Digite a segunda parte da sua placa(ex:1234):");
			placaB = d.nextInt();
			if (placaB >= 0 && placaB <= 9999) {
			d1 = placaB / 1000;
			r = placaB % 1000;
			d2 = r / 100;
			r = r % 100;
			d3 = r / 10;
			d4 = r % 10;
			switch (d4) {
				case 1: case 2:
					mesPgm = "Janeiro";
					break;
				case 3: case 4:
					mesPgm = "Fevereiro";
					break;
				case 5: case 6:
					mesPgm = "Março";
					break;
				case 7: case 8:
					mesPgm = "Abril";
					break;
				case 9: case 0:
					mesPgm = "Maio";
					break;
			}
			System.out.println("\nDado sua placa final: "+d4);
			System.out.println("Você deverá renovar sua placa no mês: "+mesPgm);
			} else {
				System.out.println("Erro placaB");
			}
		}
	}
}
	