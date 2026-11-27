import java.util.Scanner;

public class Lista1ex22 {
	public static void main(String[] args) {
		Scanner d = new Scanner(System.in);
		// Variaveis
		float IMC, P, H;
		//Entrada de Dados
		System.out.println("--------------------");
		System.out.println(" Calculadora de IMC ");
		System.out.println("--------------------");
		System.out.print("\nDigete o seu peso(kg): ");
		P = d.nextFloat();
		System.out.print("Digite a sua altura(Metros): ");
		H = d.nextFloat();
		//Processamento de dados
		IMC = P /(H*H);
		//Saida de Dados
		System.out.println("\n------------");
		System.out.println("IMC: " + IMC );
		System.out.println("--------------");
	}
}