import java.util.Scanner;

public class Lista1ex15 {
	public static void main(String[] args) {
		Scanner d = new Scanner(System.in);
		// var
		float delta, A,B,C;
		//Entrada de Dados
		System.out.print("Digete o valor de A : ");
		A = d.nextFloat();
		System.out.print("Digete o valor de B : ");
		B = d.nextFloat();
		System.out.print("Digete o valor de C : ");
		C = d.nextFloat();
		//Processamento de dados
		delta = (B*B)-4*A*C;
		//Saida de dados
		System.out.println("O valor de delta dados os valores de A,B e C e: " +delta);
	}
}