import java.util.Scanner;

public class Lista1ex2 {
	public static void main(String[] args) {
		Scanner d = new Scanner(System.in);
		int by, bi;
		System.out.println("++++++++++++++++++++++++++++");
		System.out.println("CONVERSOR DE BYTES PARA BITS");
		System.out.print("Quantos bytes tem o arquivo: ");
		by = d.nextInt();
		bi = by * 8;
		System.out.println("\nE o valor correspondem em bites: "+bi+ "b");
	}
}