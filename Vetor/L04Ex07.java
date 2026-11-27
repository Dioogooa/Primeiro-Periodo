//Dado o vetor a seguir: aleatorio[10] = { 1, 7, 3, 10, 5, 9, 2, 8, 6, 4}.
//Faça um algoritmo que leia um valor entre 1 e 10 e verifique em qual posição do
//vetor aleatório este número se encontra.
import java.util.Scanner;

public class L04Ex07 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n, op;
        int aleatorio[] = new int[10];
        //Coloando os valores nas posicoes de vetor
        aleatorio[0] = 1; aleatorio[1] = 7; aleatorio[2] = 3;
        aleatorio[3] = 10; aleatorio[4] = 5; aleatorio[5] = 9;
        aleatorio[6] = 2; aleatorio[7] = 8; aleatorio[8] = 6; 
        aleatorio[9] = 4;
        do {
            System.out.println("Qual numero de 1 a 10 deseja saber a possicao?");
            System.out.print("Numero--> ");
            n = input.nextInt();
            while (n<1 && n>10) {
                System.out.println("Posicao de 1 a 10!");
                System.out.println("Digite numero --> ");
                n = input.nextInt();
            }
            for (int i=(10-1) ; i>=0 ; i--) {
                if (aleatorio[i] == n) {
                    System.out.println("O numero esta na posicao -> "+(i+1));
                }
            }
            System.out.println("\nDeseja ver outra posicao?");
            System.out.println("para sim digite 1, para nao digite 0");
            System.out.print("Escolha -->");
            op = input.nextInt();
        } while (op != 0);
        input.close();
    }
}
