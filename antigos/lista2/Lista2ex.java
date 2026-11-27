import java.util.Scanner;
import java.io.IOException;
public class Lista2ex {
	public static void main(String[] args)throws IOException, InterruptedException {
		Scanner d = new Scanner(System.in);
		int escolha;
		do {
			System.out.println();
			new ProcessBuilder("cmd", "/c", "pause").inheritIO().start().waitFor();
			new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
			System.out.println("         ,MMM8&&&.          ");
			System.out.println("    _...MMMMM88&&&&..._     ");
			System.out.println(" .::'''MMMMM88&&&&&&'''::.  ");
			System.out.println("::     MMMMM88&&&&&&     :: ");
			System.out.println("'::....MMMMM88&&&&&&....::' ");
			System.out.println("   `''''MMMMM88&&&&''''`    ");
			System.out.println("         'MMM8&&&'          ");
			System.out.println("\nAluno: Diogo O. lista2SwitchCase");
			System.out.println("Qual exercicio deseja executar?");
			System.out.println("[0] Sair \n[1] L2Ex1 (Número Maior)\n[2] L2Ex2 (Verificador de caracteristica)\n[3] L2Ex3 (Verificador de Triangulo)");
			System.out.println("[4] L2Ex5 (Palindromos) \n[5] L2Ex6 (Quadrado Perfeito) \n[6] L2Ex9 (Locadora de games) \n[7] L2Ex10 (Posto Shelf)");
			System.out.println("[8] L2ex12 (Sistema de telefonia OIE)\n[9] L2Ex14 (Classe Eleitoral)\n[10] L2Ex15 (Verificador de Tarifa)\n[11] L2Ex16 (Posto Mangueirão)");
			System.out.println("[12] L2Ex18 (Calculo de Pulverização)\n[13] L2Ex19 (Numero maior, meio, menor)\n[14] L2Ex20 (Cabeçario)\n[14] L2Ex21 (Auxilio Dosagem)");
			System.out.println("[15] L2Ex22 (Renovação de placa)\n[16] L2Ex23(Media - Avaliação conceito)\n[17] L2Ex24 (3 números em crescente)\n[18] L2Ex25 (Senha - Sexo)");
			System.out.println("[19] L2Ex27 (Calculadora de Salário)");
			System.out.print("Numero inteiro correspondente ao exercicio desejado: ");
			escolha = d.nextInt();
			switch (escolha) {
				case 1:
					int n1, n2, n3, nMaior;
					System.out.println("=========================");
					System.out.println("APONTADOR DE MAIOR NUMERO");
					System.out.print("\nDigete o primeiro número: ");
					n1 = d.nextInt();
					System.out.print("\nDigete o segundo número: ");
					n2 = d.nextInt();
					System.out.print("\nDigete o terceiro número: ");
					n3 = d.nextInt();
					if (n1 > n2 && n1>n3) {
						System.out.println("\nO maior número é: " +n1+" e corresponde ao n1");
					} else {
						if (n2 > n1 && n2 > n3) {
							System.out.println("O maior número é: "+n2+ " e corresponde ao n2");
						} else {
							System.out.println("O maior número é: "+n3+ " e corresponde ao n3");
						}
					}
					break;
				case 2:
					int nmr, pt1 = 0, pt2 = 0, s1 = 0;
					float rzq = 0;
					String cond = " ";
					System.out.println("\nVERIFICADOR");
					System.out.print("Digite um numero de 4 digitos (xxxx)");
					nmr = d.nextInt();
					if (nmr > 999 && nmr <= 9999) {
						pt1 = nmr / 100;
						pt2 = nmr % 100;
						s1 = pt1 + pt2;
						rzq = s1 * s1;
						if (rzq == nmr) {
							cond = "Possui a caracteristica";
						} else {
							cond = "Nao possui a caracteristica";
						}
					System.out.println("O numero: "+nmr+ " ,"+cond);
					} else {
						System.out.println("Numero digitado invalido!");
					}
					break;
				case 3:
					float a, b, c;
					String cond1 = " ", msg = " ";
					System.out.println("=========================");
					System.out.println("VERIFICADOR DE TRIANGULOS");
					System.out.print("\nDigite um lado: ");
					a = d.nextFloat();
					System.out.print("Digete o valor do outro lado: ");
					b = d.nextFloat();
					System.out.print("Digite o valor da base: ");
					c = d.nextFloat();
					if (a < b + c && b < a + c && c < a + b) {
						msg = " e possivel formar um triangulo!! ";
						if (a == b && a == c) {
							cond1 = "Equilatero! ";
						} else 
							if (a == b || c == a || b == c) {
								cond1 = "Isoceles! ";
							} else 
								if (a != b || a!=c) {
									cond1 = "Escaleno ";
								}		
					} else {
						msg = " ,nao forma um triangulo :/ ";
					}
					if (msg.equals(" e possivel formar um triangulo!! ")) {
						System.out.println("\nDados os numeros" +msg+ "\nE forma um triangulo: "+cond1);
					} else {
						System.out.println("\nDados os numeros" +msg);
					}
					System.out.println("\nFDP - FDP - FDP - FDP - FDP");
					break;
				case 4:
					int nmr1, nmrE, d1,d2,d3,d4,d5, sobra;
					System.out.println("--------------------------");
					System.out.println("VERIFICADOR DE PALINDROMOS");
					System.out.println("\nDigite um numero de 5 digitos!");
					System.out.print("Numero: ");
					nmr1 = d.nextInt();
					if (nmr1 < 10000 || nmr1 > 99999) {
						System.out.println("Numero invalido [xxxxx]");
					}
					else {
						nmrE = nmr1;
						d1 = nmr1 / 10000;
						sobra = nmr1 % 10000;
						d2 = sobra / 1000;
						sobra = sobra % 1000;
						d3 = sobra / 100;
						sobra = sobra % 100;
						d4 = sobra / 10;
						d5 = sobra % 10;
						if (d1 == d5 && d2 == d4) {
							System.out.println("Dado o numero: "+nmrE);
							System.out.println("Forma um Polindromo!!");
						}
						else {
							System.out.println("Dado o numero: "+nmrE);
							System.out.println("Nao forma um Polindromo :/ ");
						}
					}
					System.out.println("\nFDP -- FDP -- FDP -- FDP -- FDP");
					break;
				case 5:
					int n;
					double rq = 0;
					String cond2 = " ";
					System.out.println("-----------------");
					System.out.println("QUADRADO PERFEITO");
					System.out.print("\nDigite um numero inteiro: ");
					n = d.nextInt();
					rq = Math.sqrt(n);
					if (rq > 0) {
						if ((n % 10 == 2) || (n % 10 == 3) || (n % 10 == 7 ) || (n % 10 == 8)) {
							cond2 = "Nao e um quadrado perfeito";
						} else {
							cond2 = "forma um Quadrado pefeito";
						}
					System.out.printf("\nO numero inteiro: %d\nQue tem como raiz %.1f ,%s%n", n ,rq, cond2);	
					} else {
						System.out.println("Raiz negativa, nao forma quadrado perfeito");
					}
					break;
				case 6:
					float precof;
					int preco = 0, aum = 0, desc = 0, dia, escolha1 = 0;
					System.out.println("---------------------------------");
					System.out.println("LOCADORA GAMERS AGAINST THE WORLD");
					System.out.println("Seja bem vindo!! o que procura aqui?");
					System.out.println("[1] Lancamentos \n[2] Catalogo de jogos");
					System.out.print("Sua escolha [1 - 2]: ");
					escolha = d.nextInt();
					if (escolha1 < 1 || escolha1 > 2) {
						System.out.println("Escolha invalida");
					} else {
						System.out.print("\nQual valor do jogo selecionado: R$");
						preco = d.nextInt();
						System.out.println("Qual dia é hoje");
						System.out.println("[1] Domingo \n[2] Segunda-feira \n[3] Terca-feira \n[4] Quarta-feira \n[5] Quinta-feira \n[6] Sexta-feira \n[7] Sabado");
						System.out.print("Escolha: ");
						dia = d.nextInt();
						if (dia >= 1 && dia <=7) {
							if (dia == 2 || dia == 3 || dia == 5) {
								desc = preco * 40/100;
							}
							if (escolha1 == 1) {
								aum = preco * 15/100;
							}
						precof = preco - desc + aum;
						System.out.println("Valor total da compra: R$"+precof+"-"+aum+"-"+desc);
						} else {
							System.out.println("Dia invalido");
						}
					} 
					System.out.println("\nFDP - FDP - FDP - FDP - FDP");
					break;
				case 7:
					String nP;
					int consAno;
					float vLts = 5.40f, novoVLts, consMes, aum1;
					System.out.println("--------------------");
					System.out.println("SHELF DISTRIBUIDORA");
					System.out.print("Nome do posto: ");
					nP = d.nextLine();
					System.out.println("Qual seu consumo anual (lts)?");
					System.out.print("CONSUMO: ");
					consAno = d.nextInt();
					consMes = consAno / 12;
					if (consMes < 50000) {
						aum1 = vLts * 20/100;
					} 
					else {
						aum1 = vLts  * 12/100;
					}
					novoVLts = vLts + aum1;
					System.out.println("\nPosto: "+nP);
					System.out.printf("Novo valor reajustado: R$ %.2f por Litro", novoVLts);
					break;
				case 8:
					String nome, nBairro="", cond3 = "";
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
									cond3 = "Correto";
								} 
								else {
									cond3 = "Incorreto";
								}
							}
							else 
								if (bairro == 2) {
									nBairro = "Centro";
									if (prefixo == 6223 || prefixo == 6224 || prefixo == 6212) {
										cond3 = "Correto";
									}
									else {
										cond3 = "Incorreto";
									}
								}
								else
									if (bairro == 3) {
										nBairro = "Sul";
										if (prefixo == 6241 || prefixo == 6242 || prefixo == 6243 || prefixo == 6281) {
											cond3 = "Correto";
										}
										else {
											cond3 = "Incorreto";
										}
									}
									else 
										if (bairro == 4) {
											nBairro = "Bueno";
											if (prefixo == 6251 || prefixo == 6285) {
												cond3 = "Correto";
											}
											else {
												cond3 = "Incorreto";
											}
										}
										else
											if (bairro == 5) {
												nBairro = "Campinas";
												if (prefixo == 6233 || prefixo == 6291) {
													cond3 = "Correto";
												}
												else {
													cond3 = "Incorreto";
												}
											}
							System.out.println("\nOla, "+nome+" !");
							System.out.println("Voce reside no setor, "+nBairro+" e seu prefixo esta "+cond3);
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
					break;
				case 9:
					int idade, anoNasc, anoAtual = 2025;
					String cond4 = " ";
					System.out.println("================");
					System.out.println("CLASSE ELEITORAL");
					System.out.println("================");
					System.out.println("\nDigite seu ano de nascimento: ");
					anoNasc = d.nextInt();
					idade = anoAtual - anoNasc;
					if (idade < 16) {
						cond4 = "Nao-eleitor ";
					} else 
						if (idade >= 18 && idade<= 65) {
							cond4 = "Eleitor obrigatorio ";
						} else {
							cond4 = "Eleitor facultativo ";
						}
					System.out.println("Sua condicao eleitoral: "+cond4);
					break;
				case 10:
					String plano = " ",nome3 = " ", tarifa = " ";
					int cc, ss;
					System.out.println("=====================");
					System.out.println("VERIFICADOR DE TARIFA");
					System.out.print("\n    CADASTRO     \nDigite seu nome: ");
					nome3 = d.nextLine();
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
					System.out.println("\n\nCliente: "+nome3);
					System.out.println("Conta: "+cc+ "\nPlano: "+plano+"\nValor da tarifa: "+tarifa);
					
					} else {
						System.out.println("Conta invalida! 4 digitos(xxxx)");
					}
				System.out.println("\n\nFDP - FDP - FDP - FDP - FDP");
				break;
			case 11:
				String escolha2 = " ", combus = " ";
				float lts = 0, precoTotal = 0, G = 6.328f, D = 4.784f, A = 4.644f; 
				System.out.println("***********************");
				System.out.println("POSTO MANGUEIRAO ONLINE");
				System.out.println("***********************");
				System.out.println("\nCOMBUSTIVEIS \nA - Alcool (R$4,644) \nD - Diesel (R$4,784) \nG - Gasolina (R$6,328)");
				System.out.print("\nDigite o letra correspondete a escolha\n[A - D - G]: ");
				escolha2 = d.nextLine();
				if (escolha2.equals("A") || escolha2.equals("D") || escolha2.equals("G")) {
					System.out.print("Quantos litros deseja abastecer: ");
					lts = d.nextFloat();
					if (escolha2.equals("A")) {
						precoTotal = lts * A;
						combus = "Alcool";
					} 
					else 
						if (escolha2.equals("D")) {
							precoTotal = lts * D;
							combus = "Diesel";
						} 
						else
							if (escolha2.equals("G")) {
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
				break;
			case 12:
				String nome2, tpPulv = "";
				int pulv, areaPulv, agroT;
				float valor = 0, valorNovo, desc1 = 0, desc2 = 0, valorFinal, aum2 =0;
				System.out.println("======================");
				System.out.println("CAMPANHA FAZ TUDO LTDA");
				System.out.println("Preencha os campos para registro!");
				System.out.print("Nome: ");
				nome2 = d.nextLine();
				System.out.println("Qual o tipo de pulverizacao desejada?");
				System.out.println("Tipo 1: Ervas daninhas (R$5,00 por acre) \nTipo 2: Gafanhotos (R$10,00 por acre) \nTipo 3: Broca (R$15,00 por acre) \nTipo 4: Mata-tudo (R$25,00 por acre)");
				System.out.print("Escolha: ");
				pulv = d.nextInt();
				if (pulv < 1 || pulv > 4) {
					System.out.println("Escolha invalida - ERRO-PULV");
				}
				else {
					System.out.print("\nArea a ser pulverizada(Acres)");
					areaPulv = d.nextInt();
					System.out.println("Deseja agrotoxico? \n1.Sim \n2.Nao");
					System.out.print("Escolha: ");
					agroT = d.nextInt();
					if (agroT >= 1 && agroT <=2) {
						switch (pulv) {
							case 1:
								tpPulv = "Erva daninhas";
								valor = areaPulv * 5;
								break;
							case 2:
								tpPulv = "Gafanhotos";
								valor = areaPulv * 10;
								break;
							case 3:
								tpPulv = "Broca";
								valor = areaPulv * 15;
								break;
							case 4:
								tpPulv = "Matar tudo";
								valor = areaPulv * 25;
								break;
						}
						if (areaPulv > 300) {
							desc1 = valor * 5/100;
						}
						if (valor >= 1750) {
							valorNovo = valor - 1750;
							desc2 = valorNovo * 10/100;
						}
						if (agroT == 1) {
							desc1 = 0;
							desc2 = 0;
							aum2 = valor * 13/100;
						}
						valorFinal = valor - desc1 - desc2 + aum2;
						System.out.println("\nFazendeiro: " +nome2);
						System.out.println("Voce optou pela opcao de pulverizacao: "+tpPulv);
						System.out.println("Valor total: R$"+valorFinal);
					} else {
						System.out.println("Escolha invalida - ERRO AGROT");
					}
				} 
				break;
			case 13:
				int num1, num2 , num3, numMaior, nMeio=0, nMenor;
				System.out.println("=========================");
				System.out.println("APONTADOR DE MAIOR NUMERO");
				System.out.print("\nDigete o primeiro número: ");
				num1 = d.nextInt();
				System.out.print("\nDigete o segundo número: ");
				num2 = d.nextInt();
				System.out.print("\nDigete o terceiro número: ");
				num3 = d.nextInt();
				if (num1 > num2 && num1 > num3) {
					numMaior = num1;
				}
				else 
					if (num2 > num1 && num2 > num3) {
						numMaior = num2;
					} 
					else {
						numMaior = num3;
					}
				
				if (numMaior == num1) {
					if (num2 > num3) {
						nMeio = num2;
					} else {
						nMeio = num3; 
					}
				}
				if (numMaior == num2) {
					if (num1 > num3) {
						nMeio = num1;
					}
					else {
						nMeio = num3;
					}
				}
				if (numMaior == num3) {
					if (num1 > num2) {
						nMeio= num1;
					} 
					else  {
						nMeio = num2;
					}
				}
				
				if (num1 < num2 && num1<num3) {
					nMenor = num1;
				} 
				else
					if (num2 < num1 && num2 < num3) {
						nMenor = num2;
					} 
					else {
						nMenor = num3;
					}
				System.out.println(numMaior+ "-" +nMeio+ "-" +nMenor);
				break;
			case 14:
				int dia1, mes, ano;
				String nMes = " ";
				System.out.println("==============");
				System.out.println("CABEÇARIO");
				System.out.print("Informe o dia:");
				dia1 = d.nextInt();
				if (dia1>= 1 && dia1 <= 31) {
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
						System.out.println("\nGoiania, "+dia1+" de "+nMes+ " de "+ano);
					} else {
						System.out.println("Erro - Mes Invalido");
					}
				} else {
					System.out.println("Erro - dia Invalido");
				}
					break;
			case 15:
				String nome4;
				int  dosagem = 0, idade1;
				float peso, qtdGotas;
				System.out.println("---------------------");
				System.out.println("UNIMED MEDICOS UNIDOS");
				System.out.println("---Auxilio Dosagem---");
				System.out.println("\nCADASTRO ");
				System.out.print("Nome: ");
				nome4 = d.nextLine();
				System.out.print("Digite sua idade: ");
				idade1 = d.nextInt();
				System.out.print("Qual seu peso atual: ");
				peso = d.nextInt();
				if (idade1 >= 12 && peso >= 60) {
					dosagem = 1000;
				}
				else 
					if (idade1 >=12 && peso <60) {
						dosagem = 875;
					}
					else 
						if (idade1 < 12) {
							if (peso >= 5 && peso <= 9) {
								dosagem = 125;
							} else
								if (peso >= 9.1 && peso <=16) {
									dosagem = 250;
								} else 
									if (peso >= 16.1 && peso <= 24) {
										dosagem = 375;
									} else 
										if (peso >= 24.1 && peso <= 30) {
											dosagem = 500;
										} else 
											if (peso > 30) {
												dosagem = 750;
											}
						}
				qtdGotas = dosagem / 25;
				System.out.println("Ola, "+nome4+", dado a sua dosagem: "+dosagem+"mg");
				System.out.println("Quantidade de gotas: "+qtdGotas);
				System.out.println("\n\nFDP == FDP == FDP == FDP == FDP");
				break;
			case 16:
				break;
			case 17:
				char conceito;
				String msg1;
				float nLab, nAv, nEx, nfLab, nfAv, nfEx, media, peso1, peso2, peso3;
				System.out.println("--------------------------");
				System.out.println("MEDIA - AVALIAÇÃO CONCEITO");
				System.out.print("\nDigite sua nota de Laboratorio(0-10): ");
				nLab = d.nextFloat();
				if (nLab >= 1 && nLab <= 10) {
					System.out.print("Digite sua nota de Avaliação Semestral(0-10): ");
					nAv = d.nextFloat();
					if (nAv >= 1 && nAv <= 10) {
						System.out.print("Digite sua nota do Exame final(0-10): ");
						nEx = d.nextFloat();
						if (nEx >= 1 && nEx <= 10) {
							nfLab = nLab / 5;
							nfAv = nAv * 0.3f;
							nfEx = nEx / 2;
							media = nfLab + nfAv + nfEx;
							if (media >= 8 && media <= 10) {
								conceito = 'A';
								msg1 = "Parabens, você é um otimo aluno!";
							} else
								if (media >= 7 && media <8) {
									conceito = 'B';
									msg1 = "Parabens!";
								} else
									if (media >=6 && media < 7) {
										conceito = 'C';
										msg1 = "Aprovado!";
									} else 
										if (media >= 5 && media < 6) {
											conceito = 'D';
											msg1 = "Reprovado :/";
										} else {
											conceito = 'E';
											msg1 = "Reprovado :/";
										}
						System.out.printf("\nSua media final é: %.1f!",media);
						System.out.println("\nSeu conceito: "+conceito+","+msg1);
						} else {
							System.out.println("Erro - nEx Invalida");
						}
					} else {
						System.out.println("Erro - nAv Invalida");
					}
				} else {
					System.out.println("Erro - nLab Invalida");
				} 
				break;
			case 18:
				int nu1, nu2, nu3, n4;
				System.out.println("----------------------------------------");
				System.out.println("Escreva tres numeros em ordem crescente!");
				System.out.print("N1: ");
				nu1 = d.nextInt();
				System.out.print("N2: ");
				nu2 = d.nextInt();
				if (nu2 > nu1) {
					System.out.print("N3: ");
					nu3 = d.nextInt();
					if (nu3 > nu2) {
						System.out.println("Agora digite qualquer numero!");
						System.out.print("N4: ");
						n4 = d.nextInt();
						if (n4 <= nu1) {
							System.out.println("Em ordem decresente: "+nu3+","+nu2+","+nu1+","+n4+".");
						} else
							if (n4 > nu1 && n4 <= nu2) {
								System.out.println("Em ordem decresente: "+nu3+","+nu2+","+n4+","+nu1+".");
							} else 
								if (n4 > nu2 && n4 <= nu3) {
									System.out.println("Em ordem decresente: "+nu3+","+n4+","+nu2+","+nu1+".");
								} else {
									System.out.println("Em ordem decresente: "+n4+","+nu3+","+nu2+","+nu1+".");
								}
					} else {
						System.out.println("Erro - ORDEM CRESCENTE!");
					}
				} else {
					System.out.println("Erro - ORDEM CRESCENTE!");
				} 
				break;
			case 19:
				String pass = " ", nome5, msg2 = " ";
				char sexo;
				System.out.println("=====================================");
				System.out.println("COLOQUE A SENHA PARA ACESSO (RISADAS)");
				System.out.print("Senha: ");
				pass = d.nextLine();
				if (pass.equals("RSRSRS") || pass.equals("rsrsrs")){
					System.out.println("\nACESSO PERMITIDO");
					System.out.print("Digite seu nome:");
					nome5 = d.nextLine();
					System.out.print("Digite seu sexo [M - F]:");
					sexo = d.next().charAt(0);
					if (sexo == 'M' || sexo == 'F') {
						if (sexo == 'M') {
							msg2 = "Seja bem vindo, ";
						} else {
							msg2 = "Seja bem vinda, ";
						}
					System.out.println();	
					System.out.println(msg2+nome5);
					} else {
						System.out.println("Erro - Sexo invalido!");
					}
				} else {
					System.out.println("ACESSO NEGADO\nSENHA INCORRETA!");
				}
				break;
			case 20:
				float salarioMin = 1420, valorhrsT, valorDp, horasExtra, valorHrExtra = 0, salarioBruto, salarioLiquido, salarioFinal;
				float salarioMes, imposto = 0;
				int horasT, horasE, dp, grat;
				System.out.println("======================");
				System.out.println("CALCULADORA DE SALARIO");
				System.out.print("Informe a quantidade de horas trabalhadas: ");
				horasT = d.nextInt();
				System.out.print("Infome a quantidade de dependes: ");
				dp = d.nextInt();
				System.out.print("Informe a quantidade de horas extras: ");
				horasE = d.nextInt();
				valorhrsT = salarioMin / 5;
				salarioMes = horasT * valorhrsT;
				valorDp = dp * 32;
				valorHrExtra =  valorhrsT + (valorhrsT * 50/100);
				horasExtra = valorHrExtra * horasE;
				salarioBruto = salarioMes + valorDp + horasExtra;
				if (salarioBruto >= 5000) {
					imposto = salarioBruto * 20/100;
				} else
					if (salarioBruto >= 2000 && salarioBruto < 5000) {
						imposto = salarioBruto * 10/100;
					}
				salarioLiquido = salarioBruto - imposto;
				if (salarioLiquido <= 3500) {
					grat = 100;
				} else {
					grat = 50;
				}
				salarioFinal = salarioLiquido + grat;
				System.out.printf("\nSalario:R$ %.2f ",salarioFinal);
				break;
			case 0:
				System.out.println("Saindo....");
				break;
			default:
				System.out.println("Escolha invalida..");
				break;
			}
		} while (escolha != 0);
	}
}