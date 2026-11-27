import java.util.Scanner;

public class Lista1ex18 {
	public static void main(String[] args) {
		Scanner d = new Scanner(System.in);
		//variaveis
		int t, t2, preco10, preco5, precof;
		//Entrada de dados
		System.out.print("Digete quanto tempo a bicicleta foi usada(horas): ");
		t = d.nextInt();
		//Processamento
		t2 = t;
		preco10 = (t / 3) * 10;
		preco5 = (t % 3) * 5;
		precof = preco10 + preco5;
		//saida de dados
		System.out.print("\nA bicicleta foi usada por "+t2+ " horas e voce tera que pagar: "+precof+"R$");
	}
}