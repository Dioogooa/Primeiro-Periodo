import java.util.Scanner;
import java.io.IOException;
//If monitorPol > 21 --> Recomendo utilizar a tela divida ao meio, em um dos lados o pdf e ao outro o prompt! Ass: Diogo Oliveira.
//If monitorPol < 21 --> Recomento utilizar tela cheia! Ass: Diogo Oliveira.
public class Lista2 {
	public static void main(String[] args) throws IOException, InterruptedException {
		Scanner d = new Scanner(System.in);
		int escolha;
		do {
			new ProcessBuilder("cmd", "/c", "pause").inheritIO().start().waitFor();
			new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
			System.out.println("");
			System.out.println("                           Aluno: Diogo Oliveira Almeida.                                             ");
			System.out.println("");
			System.out.println("                                       ,MMM8&&&.                                                      ");
			System.out.println("                                  _...MMMMM88&&&&..._                                                 ");
			System.out.println("                               .::'''MMMMM88&&&&&&'''::.                                              ");
			System.out.println("                              ::     MMMMM88&&&&&&     ::                                             ");
			System.out.println("                              '::....MMMMM88&&&&&&....::'                                             ");
			System.out.println("                                 `''''MMMMM88&&&&''''`                                                ");
			System.out.println("                                       'MMM8&&&'                                                      ");
			System.out.println("");
			System.out.println("                           Qual exercicio deseja executar?                                            ");
			System.out.println("");
			System.out.println("| [1]  -L2Ex01- -- Número Maior                    | | [11] -L2Ex16- -- Posto Mangueirão             |");
			System.out.println("| [2]  -L2Ex02- -- Verificador de caracteristica   | | [12] -L2Ex18- -- Calculo de Pulverização      |");
			System.out.println("| [3]  -L2Ex03- -- Verificador de Triangulo        | | [13] -L2Ex19- -- Numeros em ordem crescente   |");
			System.out.println("| [4]  -L2Ex05- -- Palindromos                     | | [14] -L2Ex20- -- Cabecario                    |");
			System.out.println("| [5]  -L2Ex06- -- Quadrado Perfeito               | | [15] -L2Ex21- -- Auxilio dosagem              |");
			System.out.println("| [6]  -L2Ex09- -- Locadora de games               | | [16] -L2Ex20- -- Renovacao de placa           |");
			System.out.println("| [7]  -L2Ex10- -- Posto Shelf                     | | [17] -L2Ex23- -- Media & Avaliação conceito   |");
			System.out.println("| [8]  -L2ex12- -- Sistema de telefonia OIE        | | [18] -L2Ex24- -- Numeros Crescetente + 1      |");
			System.out.println("| [9]  -L2Ex14- -- Classe Eleitoral                | | [19] -L2Ex25- -- Senha & Sexo                 |");                                               
			System.out.println("| [10] -L2Ex15- -- Verificador de Tarifa           | | [0] -- SAIR DO PROGRAMA --                    |");
			System.out.println("");
			System.out.print("                Numero inteiro correspondente ao exercicio desejado:");
			escolha = d.nextInt();
			System.out.println("");
				switch (escolha) {
					case 0:
						System.out.println("Saindo...");
						break;
					case 1:
						Lista2ex1.lista2ex1();
						break;
					case 2:
						Lista2ex2.lista2ex2();
						break;
					case 3:
						Lista2ex3.lista2ex3();
						break;
					case 4:
						Lista2ex5.lista2ex5();
						break;
					case 5:
						Lista2ex6.lista2ex6();
						break;
					case 6:
						Lista2ex9.lista2ex9();
						break;
					case 7:
						Lista2ex10.lista2ex10();
						break;
					case 8:
						Lista2ex12.lista2ex12();
						break;
					case 9:
						Lista2ex14.lista2ex14();
						break;
					case 10:
						Lista2ex15.lista2ex15();
						break;
					case 11:
						Lista2ex16.lista2ex16();
						break;
					case 12:
						Lista2ex18.lista2ex18();
						break;
					case 13:
						Lista2ex19.lista2ex19();
						break;
					case 14:
						Lista2ex20.lista2ex20();
						break;
					case 15:
						Lista2ex21.lista2ex21();
						break;
					case 16:
						Lista2ex22.lista2ex22();
						break;
					case 17:
						Lista2ex23.lista2ex23();
						break;
					case 18:
						Lista2ex24.lista2ex24();
						break;
					case 19:
						Lista2ex25.lista2ex25();
						break;
					default:
						System.out.println("Escolha invalida!");
						break;
				}
			} while (escolha != 0);
		} 
	}