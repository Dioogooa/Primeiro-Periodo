import java.util.Scanner;

public class Ex4 {
	public static void main(String[] args) {
		Scanner D = new Scanner(System.in);
		// Variaveis
		String nome;
		int hora,segundos, min, qtdBatimentos;
		int dia, mes, anoNasc, anoAtual = 2025;
		int idade, qtdMeses, qtdDias, qtdHoras, qtdMinutos;
		float peso, altura, horario, minuto;
		double imc;
		char sexo;
		//Dados
		System.out.println("\n\n****   HUGOL    ****");
		System.out.println("------ FICHA DENGOSO ------");
		System.out.print("Chegou as:(hr, min) ");
		horario = D.nextFloat();
		D.nextLine(); //Essa linha serve para 
		System.out.print("Nome: ");
		nome = D.nextLine();
		System.out.print("Sexo: ");
		sexo = D.next().charAt(0);
		System.out.println("---- Data de Nascimento: -----");
		System.out.print("Dia: ");
		dia = D.nextInt();
		System.out.print("Mes: ");
		mes = D.nextInt();
		System.out.print("Ano (****): ");
		anoNasc = D.nextInt();
		System.out.println("----- Dados Clinicos ----");
		System.out.print("Peso: ");
		peso = D.nextFloat();
		System.out.print("Altura(*,**): ");
		altura = D.nextFloat();
		//processamento
		hora = (int)horario;
		minuto = (horario - hora) * 100;
		min = (hora * 60) + (int)minuto;
		segundos = min * 60;
		idade = anoAtual- anoNasc;
		qtdMeses = idade*12;
		qtdDias = (qtdMeses*30) + dia;
		qtdHoras = qtdDias*24;
		qtdMinutos = qtdHoras * 60;
		qtdBatimentos = qtdMinutos * 70;
		imc = peso / (Math.pow(altura,2)); //exp
		//saida de dados
		System.out.println("\n\nsenha: " + segundos);
		System.out.println("****    HUGOL    ****  " + hora+  "h" + (int)minuto);
		System.out.println("Nome........: " + nome);
		System.out.println("Sexo........: " + sexo);
		System.out.println("Nascimento..: " + dia + "/" + mes + "/" + anoNasc);
		System.out.println("Idade.......: " + idade);
		System.out.println("Batimentos..: " + qtdBatimentos);
		System.out.println("IMC.........: " + imc);
		System.out.println("Obeso.......: " + (imc >= 40) + "\n\n");
	}
}				