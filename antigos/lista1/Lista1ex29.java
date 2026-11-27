import java.util.Scanner;

public class Lista1ex29 {
	public static void main(String[] args) {
		Scanner d = new Scanner(System.in);
		int n, n1;
		System.out.print("\n\nDigite o primeiro valor: ");
		n = d.nextInt();
		System.out.print("Digete o segundo valor: ");
		n1 = d.nextInt();
		n = n + n1;
		n1 = n - n1;
		n = n - n1;
		System.out.println("\n\nApos a troca");
		System.out.println("Valor do primeiro numero: "+n+"\nValor do segundo numero: "+n1);
	}
}