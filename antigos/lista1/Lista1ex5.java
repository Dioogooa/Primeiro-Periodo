import java.util.Scanner;

public class Lista1ex5 {
	public static void main(String[] args) {
		Scanner d = new Scanner(System.in);
		float dist, vel,lts,temp;
		System.out.println("\n\nCalculo de quantidade de litros gastos!!");
		System.out.println("-----------------------------------------");
		System.out.print("Digete o tempo gasto para percorrer o caminho(Horas): ");
		temp = d.nextFloat();
		System.out.print("Digite qual foi a velocidade media duranto o percurso(Km): ");
		vel = d.nextFloat();
		dist = temp * vel;
		lts = dist/12;
		System.out.println("Tempo gasto na viagem " +temp+ "Hrs");
		System.out.println("Velocidade Media: "+vel+ "Km/hr" );
		System.out.println("DIstancia percorrida: "+dist+"Km");
		System.out.println("Consumo de combustivel: " +lts+ "Litros");
	}
}