import java.util.Scanner;
public class doWhile {
	public static void main(String[] args) {
		Scanner d = new Scanner(System.in);
		int idade, pessoas = 0, menorIdade = 0, idosos = 0, somaIdades = 0;
		float mediaIdades;
		System.out.print("\nDigite a idade ou zero pra finalizar: ");
		idade = d.nextInt();
		while (idade != 0) {
			if (idade < 18) {
				menorIdade++;
			}
			if (idade >= 60) {
				idosos++;
			}
			somaIdades = somaIdades + idade;
			pessoas = pessoas + 1;
			System.out.print("Digite a idade ou zero para finalizar: ");
			idade = d.nextInt();
		}
		if (pessoas == 0) {
			System.out.println("Sem idade, sem pessoas!");
		} else {
			mediaIdades = (float) somaIdades / pessoas;
			System.out.println("\nA media das idades: "+mediaIdades);
			System.out.println("Quantidade de menores: "+menorIdade);
			System.out.println("Quantidade de idosos: "+idosos);
		}
	}
}