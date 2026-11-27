import java.util.Scanner;

public class Lista1ex19 {
	public static void main(String [] args) {
		Scanner d = new Scanner(System.in);
		//var
		float Velsom, dist, t;
		//entrada de dados
		System.out.print("\nDigite quanto tempo demorou para chegar o som em relacao a luz do trovao(seg)? ");
		t = d.nextFloat();
		//processamento de dados
		dist = t * 340;
		//saida de dados
		System.out.println("\nSendo assim, o trovao esta a "+dist+ " Metros de voce");
	}
}
