/* Programa para calcular idade e dias vividos!
Aluno: Diogo Oliveira 
Exercicio de Estruturas sequencias 03 */

import java.util.Scanner; // Bliblioteca resposavel para o funcionamento do teclado!

public class Idade {
		public static void main(String[] args) {
			// Variaveis
			Scanner dado = new Scanner(System.in);
			int ano = 2025, anoNasc, idade;
			final int dias = 365;
			long diasOn;
			String nome, morte;
			//Dados
			System.out.println(" ");
			System.out.println("                  BEM VINDO AO PURGATORIO!                 ");
			System.out.println(" ");
			System.out.println("Morte: Sua morte foi tragica e nao conseguimos te reconhecer...\nResponda esse questionario para podermos dar sua sentenca\n(ou morra para sempre no limbo hahahahah)");
			System.out.println(" ");
			System.out.print("Qual e o seu nome? ");
			nome = dado.nextLine();
			System.out.print("Qual o motivo da morte? ");
			morte = dado.nextLine();
			System.out.print("Qual o seu ano de nascimento? ");
			anoNasc = dado.nextInt();
			//Processamento
			idade = ano - anoNasc;
			diasOn = idade * ano;
			//Saida de Dados
			System.out.println("\n\n ***** SENTENCA *****");
			System.out.println(" ");
			System.out.println("Nome do Falecido.........: " + nome);
			System.out.println("Idade em que veio a obito: " + idade);
			System.out.println("Dias sem morrer..........: " + diasOn);
			System.out.println("Morreu de: " + morte);
			System.out.println("Morte: Ate que voce foi bem..hahahaha, mas vai descer.");
			System.out.println(" ");
			System.out.println("*************************************");
		}
}