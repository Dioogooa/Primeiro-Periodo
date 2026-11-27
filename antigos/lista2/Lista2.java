import java.util.Scanner;
import java.io.IOException;
public class Lista2 {
	public static void main(String[] args) throws IOException, InterruptedException {
		Scanner d = new Scanner(System.in);
		int escolha;
		System.out.println("     Bem vinda, Lucilia!    ");
		System.out.println("         ,MMM8&&&.          ");
		System.out.println("    _...MMMMM88&&&&..._     ");
		System.out.println(" .::'''MMMMM88&&&&&&'''::.  ");
		System.out.println("::     MMMMM88&&&&&&     :: ");
		System.out.println("'::....MMMMM88&&&&&&....::' ");
		System.out.println("   `''''MMMMM88&&&&''''`    ");
		System.out.println("         'MMM8&&&'          ");
		do {
			System.out.println("         ,MMM8&&&.          ");
			System.out.println("    _...MMMMM88&&&&..._     ");
			System.out.println(" .::'''MMMMM88&&&&&&'''::.  ");
			System.out.println("::     MMMMM88&&&&&&     :: ");
			System.out.println("'::....MMMMM88&&&&&&....::' ");
			System.out.println("   `''''MMMMM88&&&&''''`    ");
			System.out.println("         'MMM8&&&'          ");
			System.out.println("\nAluno: Diogo O. lista2SwitchCase");
			System.out.println("Qual exercicio deseja executar?");
			System.out.println("[1] L2Ex1 () \n[2] L2Ex2 () 2 \n[3] Exercicio 3 \n[4] Exercicio 5 \n[5] Exercicio 6 \n[6] Exerciocio 9 \n[7] Exercicio 10");
			System.out.println("[8] Exercicio 12 \n[9] Exerciocio 14 \n[10] Exercicio 15 \n[11] Exercicio 16 \n[12] Ex 18 \n[13] Ex 19 \n[14] Ex 21");
			System.out.print("Numero inteiro correspondente ao exercicio desejado: ");
			escolha = d.nextInt();
			if (escolha < 1 || escolha > 15) {
				System.out.print("Erro, escolha de exercicio invalida! (Eu sei que vai testar '-')");
			} else {
				switch (escolha) {
					case 1:
						Lista2Ex1.lista2Ex1();
						break;
					case 2:
						Lista2Ex2.lista2Ex2();
						break;
					case 3: 
						Lista2Ex3.lista2Ex3();
						break;
					case 4:
						Lista2Ex5.lista2Ex5();
						break;
					default:
						System.out.println("Escolha invalida!");
				}
			}
		}while (escolha != 0);
	}
}