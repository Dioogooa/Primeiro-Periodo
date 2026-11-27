import java.util.Scanner;

public class Lista1ex17 {
	public static void main(String[] args) {
		Scanner d = new Scanner(System.in);
		//var
		double V , B , H;
		//entrada de Dados
		System.out.println("-----------------------------");
		System.out.println("Calculo de volume de piramede");
		System.out.println("-----------------------------");
		System.out.print("\nDigite a altura da piramede(Metros): ");
		H = d.nextFloat();
		System.out.print("Digite o valor da base da piramede(Metros): ");
		B = d.nextFloat();
		//processamento de dados
		V = (1.0 / 3.0) * B * H;
		//saida de dados
		System.out.println("Dados os valores Base: "+B+" e Altura: "+H);
		System.out.println("Temos um volume de: " + V);
	}
}