import java.util.Scanner;

public class L04Ex25 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        float[] pontuacao = new float[5];
        String[] nome = new String[5];
        for (int i=0; i < pontuacao.length; i++) {
            System.out.print("\nNome do jogador "+ (i+1) + " -->");
            nome[i] = input.nextLine();
            System.out.print("Pontuação desse jogador:");
            pontuacao[i] = input.nextFloat();
            input.nextLine();
            while (pontuacao[i]<0 || pontuacao[i]>10) {
                System.out.println("\nPontuação entre 0 a 10!");
                System.out.print("Pontuação ->");
                pontuacao[i] = input.nextFloat();
                input.nextLine();
            }
        }

        for (int i = 0; i < pontuacao.length -1; i++) {
            for (int j = 0; j < pontuacao.length -1 -i; j++) {
                if (pontuacao[j] < pontuacao[j+1]) {
                    float troca =  pontuacao[j];
                    pontuacao[j] = pontuacao[j +1];
                    pontuacao[j+1] = troca;
                }
            }
        }
        System.out.println("\nLista dos jogadores em ordem decrescente de pontuação.");
        System.out.println("Numeros\t\t\t\tPorcentagem");
        for (int i = (pontuacao.length-1); i >= 0; i--) {
            System.out.printf("%s\t\t\t\t%.1f pontos %n",nome[i],pontuacao[i]);
        }
        input.close();
    }
}