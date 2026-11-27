import java.util.Scanner;

public class Lista1ex14 { 
	public static void main(String[] args) {
		Scanner d = new Scanner(System.in);
		//var
		double F, C, Pol, mm;
		int escolha;
		//entrada de dados
		System.out.println("\n\nPROGRAMA CONVERSOR");
		System.out.println("\nDigite o que deseja converter \n1.CELSIUS PARA FAHRENHEIT \n2.POLEGADAS PARA MILIMETROS");
		escolha = d.nextInt();
		if (escolha == 1) {
			System.out.print("\nDigite quantos graus celsius: ");
			C = d.nextFloat();
			F = C*1.8+32;
			System.out.println("Celsius para Fahreheit  \nFAHREHEIT: "+F);
		} else if (escolha == 2) {
			System.out.print("\nDigite quantas Polegadas: ");
			Pol = d.nextFloat();
			mm = Pol * 25.4;
			System.out.println("Polegadas para mm  \nMM :"+mm);
		} else {
			System.out.println("Escolha invalida!");
		}
	}
}