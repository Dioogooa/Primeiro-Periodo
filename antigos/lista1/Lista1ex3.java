import java.util.Scanner;

public class Lista1ex3 {
	public static void main(String[] args) {
		Scanner d = new Scanner(System.in);
		//variaveis 
		float gb, tb, mb, kb;
		//entrada de dados
		System.out.println("=======================");
		System.out.println("Conversor de terabyte  ");
		System.out.println("=======================");
		System.out.print("\n\nQuantos terabytes deseja converter: ");
		tb = d.nextFloat();
		//processamento de dados
		gb = tb * 1024;
		mb = gb * 1024;
		kb = mb * 1024;
		//saida de dados
		System.out.println("\nDado o valor de terabytes: " +tb+ "TB");
		System.out.println("Temos as seguintes conversoes\n" +gb+ " GB\n" +mb+ " MB\n" +kb+ " KB");
	}
}