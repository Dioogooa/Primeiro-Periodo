import java.util.Scanner;

public class Menu {
	public static void main(String[] args) {
		Scanner d = new Scanner(System.in);
		int opcao;
		System.out.print("\n#ALGORITMO#\n");
		System.out.print("\n<1> baskara");
		System.out.print("\n<2> triangulo");
		System.out.print("\n<3> número mágico");
		System.out.print("\n<4> hi-lo");
		System.out.print("\n<5> Palindromo");
		System.out.print("\n<6> Locadora");
		System.out.print("\n<7> sair");
		System.out.print("\nopção----->");
		opcao = d.nextInt();
		switch(opcao) {
			case 1:
				int a, b, c;
				double delta, x1 = 0, x2 = 0; 
				System.out.print("Digite o valor do coeficiente A: ");
				a = d.nextInt();
				if (a != 0) {
					System.out.print("Digite o valor do coeficiente B: ");
					b = d.nextInt ();
					System.out.print("Digite o valor do coeficiente C: ");
					c = d.nextInt();
					delta = Math.pow(b,2f) - (4f * a * c); 
					if (delta < 0) {
						System.out.print("não existe solucao real");
					} 
					else {
						x1 = (-b + Math.sqrt(delta)) / (2.0f * a);
						if (delta == 0) {
							x2 = x1;
						} 
						else {
							x2 = (-b - Math.sqrt(delta)) / (2.0f * a);
						}
						System.out.print("x1 = " + x1 + " x2 = " + x2);
					}						
				} 
				else {
					System.out.print("Não forma equação do segundo grau");		
				}
				break;
			case 2:
				int a1, b1, c1;
				String tipo;
				System.out.print("Digite o valor do lado 1: ");
				a1 = d.nextInt();
				System.out.print("Digite o valor do lado 2: ");
				b1 = d.nextInt ();
				System.out.print("Digite o valor do lado 3: ");
				c1 = d.nextInt ();
				if ((a1 < (b1 + c1)) && (b1 < (a1 + c1)) && (c1 < (a1 + b1))) {
					if ((a1 == b1) && (b1 == c1)) {
						tipo = "equilatero";
					} 
					else {
						if ((a1 != b1) && (a1 != c1) && (b1 != c1)) {
							tipo = "escaleno";
						}
						else {
							tipo = "isosceles";
						}
					}
					System.out.print("Tipo do Triangulo: " + tipo);
				}
				else {
					System.out.print("Não forma um triangulo");
				}
				break;
			case 3:
				int num, p1, p2, s, quadr;
				System.out.print("Digite um número (entre 1000 e 9999): ");
				num = d.nextInt ();
				if ((num < 1000) || (num > 9999)) {
					System.out.print("Valor Inválido");
				}
				else {
					p1 = num / 100;
					p2 = num % 100;
					s = p1 + p2;
					quadr = s * s;
					if (quadr == num) {
						System.out.print("O número " + num + " é MÁGICO!!!");
					}
					else {
						System.out.print("O número " + num + " NÃO é MÁGICO!!!");
					}
				}
				break;
			case 4:
				final int segredo = 42;
				int score = 0, palpite;
				System.out.println("Palpite 1: ");
				palpite = d.nextInt ();
				if (palpite == segredo){
					score = 100;
				} else {
					if (palpite > segredo){
						System.out.print("HIGH");
					} else {
						System.out.print("LOW");
					}
					System.out.println("Palpite 2: ");
					palpite = d.nextInt ();
					if (palpite == segredo){
						score = 75;
					} else {
						if (palpite > segredo){
							System.out.print("HIGH");
						} else {
							System.out.print("LOW");
						}
						System.out.println("Palpite 3: ");
						palpite = d.nextInt ();
						if (palpite == segredo){
							score = 50;
						} else {
							System.out.print("Errou! O segredo: " + segredo);
						}
					}
				}
				if (score != 0) {
					System.out.print("Você ganhou!!! Score: " + score);
				}
				break;
			case 5:
				int num1, d1, d2, d3, d4, d5, r;
				System.out.print("Digite um número entre 10000 e 99999: ");
				num1 = d.nextInt ();
				if ((num1 < 10000) || (num1> 99999)) {
					System.out.print("Erro");
				}
				else {
					d1 = num1 / 10000;
					r = num1 % 10000;
					d2 = r / 1000;
					r = r % 1000;
					d3 = r / 100;
					r = r % 100;
					d4 = r / 10;
					d5 = r % 10;
					if ((d1 == d5) && (d2 == d4)) {
						System.out.println("palindromo");
					}
					else {
						System.out.print("Não é");
					}
				}
				break;
			case 6:
				int cat, dia;
				float valor, desc = 0, acresc = 0, novoValor;
				System.out.print("Dia? (1 - dom / 7 - sáb)");
				dia = d.nextInt ();
				if ((dia >= 1) && (dia <= 7)) {
					System.out.print("1 - lançamento ou 2 - normal: ");
					cat = d.nextInt ();
					if ((cat == 1) || (cat == 2)) {
						System.out.print("Valor do aluguel? ");
						valor = d.nextFloat ();
						if ((dia == 2) || (dia == 3) || (dia == 5)) {
							desc = 40f / 100f * valor;
						}
						if (cat == 1) {
							acresc = 15f / 100f * valor;
						}
						novoValor = valor + acresc - desc;
						System.out.print("Valor a pagar: " + novoValor);
					}
					else {
						System.out.print("ErroCAT");
					}
				}
				else {
					System.out.print("ErroDIA");
				}
				break;
			case 7:
				System.out.print("\n\n\n\n\nObrigada....");
				break;
			default:
				System.out.print("Opção inexistente.");	
		}
		System.out.println("\nFim do Programa");
	}
}