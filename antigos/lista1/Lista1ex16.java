import java.util.Scanner;

public class Lista1ex16 {
	public static void main(String[] args) {
		Scanner d = new Scanner(System.in);
		//var
		String nome1, nome2, nome3;
		int p1, p2 ,p3, id1, id2, id3;
		float pmed, idmed;
		//Entrada de dados
		System.out.print("Digete o nome da primeira pessoa: ");
		nome1 = d.nextLine();
		System.out.print("Digete o peso da primeira pessoa(Kg): " );
		p1 = d.nextInt();
		System.out.print("Digete a idade da primeira pessoa: " );
		id1 = d.nextInt();
		d.nextLine();
		System.out.print("\nDigete o nome da segunda pessoa: ");
		nome2 = d.nextLine();
		System.out.print("Digete o peso da segunda pessoa(Kg): " );
		p2 = d.nextInt();
		System.out.print("Digete a idade da segunda pessoa: " );
		id2 = d.nextInt();
		d.nextLine();
		System.out.print("\nDigete o nome da terceira pessoa: ");
		nome3 = d.nextLine();
		System.out.print("Digete o peso da terceira pessoa(Kg): " );
		p3 = d.nextInt();
		System.out.print("Digete a idade da terceira pessoa: " );
		id3 = d.nextInt();
		//processamento
		pmed = (p1+p2+p3) / 3;
		idmed = (id1+id2+id3)/3;
		//saida de dados
		System.out.println("\n\nIntegrante 1: "+nome1+ ",idade: "+id1+ " Anos, Peso: " +p1+ "Kg");
		System.out.println("Integrante 2: "+nome2+ ",idade: "+id2+ " Anos, Peso: " +p2+ "Kg");
		System.out.println("Integrante 3: "+nome3+ ",idade: "+id3+ " Anos, Peso: " +p3+ "Kg");
		System.out.println("Juntando a idade e peso dos integrantes temos: ");
		System.out.println("Peso Medio:" +pmed+ "Kg / Idade Media: " +idmed+ " Anos");
	}
}