import java.util.Scanner;
class Lista2ex20 {
	public static void lista2ex20() {
		Scanner d = new Scanner(System.in);
		int dia, mes, ano;
		String nMes = " ";
		System.out.println("==============");
		System.out.println("CABEÇARIO");
		System.out.print("Informe o dia:");
		dia = d.nextInt();
		if (dia>= 1 && dia <= 31) {
			System.out.print("Mes:");
			mes = d.nextInt();
			if (mes >= 1 && mes <= 12) {
				System.out.print("Ano:");
				ano = d.nextInt();
				switch (mes) {
					case 1:
						nMes = "Janeiro";
						break;
					case 2:
						nMes = "Fevereiro";
						break;
					case 3:
						nMes = "Março";
						break;
					case 4:
						nMes = "Abril";
						break;
					case 5:
						nMes = "Maio";
						break;
					case 6:
						nMes = "Junho";
						break;
					case 7:
						nMes = "Julho";
						break;
					case 8:
						nMes = "Agosto";
						break;
					case 9: 
						nMes = "Setembro";
						break;
					case 10:
						nMes = "Outubro";
						break;
					case 11:
						nMes = "Novembro";
						break;
					case 12:
						nMes = "Dezembro";
						break;
				}
				System.out.println("\nGoiania, "+dia+" de "+nMes+ " de "+ano);
				System.out.println("\nFIM -- FIM -- FIM -- FIM");
			} else {
				System.out.println("Erro - Mes Invalido");
			}
		} else {
			System.out.println("Erro - dia Invalido");
		}
	}
}