import java.util.Scanner;
class Lista2ex25 {
	public static void lista2ex25() {
		Scanner d = new Scanner(System.in);
		String pass = " ", nome, msg;
		char sexo;
		System.out.println("=====================================");
		System.out.println("COLOQUE A SENHA PARA ACESSO (RISADAS)");
		System.out.print("Senha: ");
		pass = d.nextLine();
		if (pass.equals("RSRSRS") || pass.equals("rsrsrs")){
			System.out.println("\nACESSO PERMITIDO");
			System.out.print("Digite seu nome:");
			nome = d.nextLine();
			System.out.print("Digite seu sexo [M - F]:");
			sexo = d.next().charAt(0);
			if (sexo == 'M' || sexo == 'F' || sexo == 'm' || sexo == 'f') {
				if (sexo == 'M' || sexo == 'm') {
					msg = "Seja bem vindo, ";
				} else {
					msg = "Seja bem vinda, ";
				}
			System.out.println();	
			System.out.println(msg+nome+"!");
			} else {
				System.out.println("\nErro - Sexo invalido!");
			}
		} else {
			System.out.println("\nACESSO NEGADO\nSENHA INCORRETA!");
		}
	System.out.println("\nFIM -- FIM -- FIM -- FIM");
	}
}