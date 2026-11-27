import java.util.Scanner;

public class Lista1ex1 {
	public static void main(String[] args) {
		Scanner d = new Scanner(System.in);
		//variaveis 
		int hora, dtg;
		//dados
		System.out.print("\nQuanto horas o usuario ficou logado(Horas)? ");
		hora = d.nextInt();
		dtg = hora * 3;
		//saida
		System.out.print("\nO usuario ficou logado por " + hora +  " Horas, e usou " +dtg+ " Datagramas!");
	}
 