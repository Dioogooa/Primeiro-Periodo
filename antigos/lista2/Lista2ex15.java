import java.util.Scanner;

public class Lista2ex15 {
	public static void main(String[] args) {
		Scanner d = new Scanner(System.in);
		String plano = " ",nome = " ", tarifa = " ";
		int cc, ss;
		System.out.println("=====================");
		System.out.println("VERIFICADOR DE TARIFA");
		System.out.print("\n    CADASTRO     \nDigite seu nome: ");
		nome = d.nextLine();
		System.out.print("Digite o numero da sua conta(****): ");
		cc = d.nextInt();
		if (cc >999 && cc <= 9999) {
			System.out.print("Digite o valor semestral acordado no contrato(R$): ");
			ss = d.nextInt();
			if (ss / 6 < 1000) {
				plano = "Basico";
				tarifa ="R$ 25";
			} else 
				if (ss / 6 >= 1000 && ss/6 < 2000) {
					plano = "Prata";
					tarifa = "R$20";
				} else 
					if (ss / 6 >= 2000 && ss / 6 < 3500) {
						plano = "Ouro";
						tarifa = "R$13";
					} else {
						plano = "VIP";
						tarifa = "Isenta";
					}
		System.out.println("\n\nCliente: "+nome);
		System.out.println("Conta: "+cc+ "\nPlano: "+plano+"\nValor da tarifa: "+tarifa);
		
		} else {
			System.out.println("Conta invalida! 4 digitos(xxxx)");
		}
	System.out.println("\n\nFDP - FDP - FDP - FDP - FDP");
	}
}