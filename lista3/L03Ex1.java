import java.util.Scanner;

public class L03Ex1 {
    public static void main(String[] args) {
		Scanner d = new Scanner(System.in);
		int idade, pessoas=0, menorDe21=0, somaIdades=0, qtd50Mais=0, peso, somaPesos=0;
        float pesoMed50Mais=0, mediaIdades=0;
        System.out.print("Digite sua idade ou zero para finalizar -->");
        idade = d.nextInt();
        while (idade < 0) {
            System.out.println("Idade deve ser positiva !");
            System.out.print("idade -->");
            idade = d.nextInt();
        }
        somaIdades = somaIdades + idade;
        while (idade!=0){
            while (idade < 0) {
                System.out.print("Idade deve ser positiva -->");
                idade = d.nextInt();
            }
            System.out.print("Digite seu peso: ");
            peso = d.nextInt();
            while (peso <= 0) {
                System.out.print("Peso deve ser positivo -->");
                peso = d.nextInt();
            }
            if (idade<21) {
                menorDe21++;
            } else {
                if (idade>50) {
                    qtd50Mais++;
                    somaPesos = somaPesos + peso;
                }
            }
            System.out.print("\nDigite sua idade ou zero para finalizar: ");
            idade = d.nextInt();
            while (idade < 0) {
                System.out.println("Idade deve ser positiva !");
                System.out.print("idade -->");
            idade = d.nextInt();
        }
            somaIdades = somaIdades + idade;
            pessoas++;
        }
        mediaIdades = somaIdades / pessoas;
        pesoMed50Mais = somaPesos / qtd50Mais;
    System.out.println("\nTotal de pessoas menores de 21 --> "+menorDe21);
    System.out.println("Media de idades --> "+mediaIdades);
    System.out.println("Peso medio acima de 50 anos --> "+pesoMed50Mais);
    }
}