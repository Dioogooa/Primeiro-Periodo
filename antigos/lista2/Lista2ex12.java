import java.util.Scanner;

public class Lista2ex12 {
	public static void main(String[] args) {
		Scanner d = new Scanner(System.in);
		String nome, nBairro="", cond = "";
		int nmrTel, bairro, prefixo = 0;
		System.out.println("------------------------");
		System.out.println("SISTEMA DE TELEFONIA OIE");
		System.out.println("\n|Cadastro|");
		System.out.print("Digite seu nome: ");
		nome = d.nextLine();
		System.out.println("Digite seu numero de telefone (8 digitos)");
		System.out.print("Telefone: ");
		nmrTel = d.nextInt();
		if (nmrTel >= 10000000 && nmrTel <= 99999999 ) {
			prefixo = nmrTel / 10000;
			System.out.println("Qual bairro voce reside?");
			System.out.println("Lista de bairros: \n[1]Oeste \n[2]Centro \n[3]Sul \n[4]Bueno \n[5]Campinas");
			System.out.print("Bairro: ");
			bairro = d.nextInt();
			if (bairro >= 1 && bairro <=5) {
				if (bairro == 1) {
					nBairro = "Oeste";
					if (prefixo == 6223 || prefixo == 6225 || prefixo == 6212) {
						cond = "Correto";
					} 
					else {
						cond = "Incorreto";
					}
				}
				else 
					if (bairro == 2) {
						nBairro = "Centro";
						if (prefixo == 6223 || prefixo == 6224 || prefixo == 6212) {
							cond = "Correto";
						}
						else {
							cond = "Incorreto";
						}
					}
					else
						if (bairro == 3) {
							nBairro = "Sul";
							if (prefixo == 6241 || prefixo == 6242 || prefixo == 6243 || prefixo == 6281) {
								cond = "Correto";
							}
							else {
								cond = "Incorreto";
							}
						}
						else 
							if (bairro == 4) {
								nBairro = "Bueno";
								if (prefixo == 6251 || prefixo == 6285) {
									cond = "Correto";
								}
								else {
									cond = "Incorreto";
								}
							}
							else
								if (bairro == 5) {
									nBairro = "Campinas";
									if (prefixo == 6233 || prefixo == 6291) {
										cond = "Correto";
									}
									else {
										cond = "Incorreto";
									}
								}
				System.out.println("\nOla, "+nome+" !");
				System.out.println("Voce reside no setor, "+nBairro+" e seu prefixo esta "+cond);
				System.out.println("Seu numero: "+nmrTel+" e seu prefixo: "+prefixo);
			}
			else {
				System.out.println("Escolha invalida - ERRO BAIRRO");
			}
		}
		else {
			System.out.println("Escolha invalida - ERRO NUMERO");
		}
		System.out.println("\nFDP == FDP == FDP == FDP == FDP");
	}
}