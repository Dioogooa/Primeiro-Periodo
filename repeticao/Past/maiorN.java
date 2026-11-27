import java.util.Scanner;

public class maiorN {
	public static void main(String[] args) {
		Scanner d = new Scanner(System.in);
		int n, nMaior = 0, qtdN = 0, nMenor=0, media, somaNumeros=0;
		System.out.print("Digite um numero inteiro ou zero para finalizar: ");
		n = d.nextInt();
		if (n == 0){
			System.out.println("Saindo..");
		} else {
			somaNumeros = somaNumeros + n;
			nMaior=n;
			nMenor=n;
			while (n != 0) {
				if (n > nMaior) {
					nMaior = n;
				}
				if (n<nMenor){
					nMenor = n;
				}
				System.out.print("Digite um numero inteiro ou zero para finalizar: ");
				n = d.nextInt();
				qtdN++;
				somaNumeros = somaNumeros + n;
			}
			media = somaNumeros / qtdN;
			System.out.println("Dados a quantidade de numeros:"+qtdN);
			System.out.println("Media dos numeros digitados:"+media);
			System.out.println("Soma total dos numeros:"+somaNumeros);
			System.out.println("O maior numero: "+nMaior);
			System.out.println("O menor numero:"+nMenor);
			System.out.println("\nFIM");
		}
	System.out.println("\nFIM");
	}
}