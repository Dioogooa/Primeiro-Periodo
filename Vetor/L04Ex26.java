import java.util.Scanner;
//Faça um programa que leia 2 vetores com 10 números inteiros cada. Crie um
//terceiro vetor que receba a união dos dois primeiros (todos os elementos dos
//dois vetores). Crie um quarto vetor que receba a interseção entre os dois primeiros (n's que repetem)

public class L04Ex26 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        final int SIZE = 5;
        int [] vetor1 = new int[SIZE];
        int [] vetor2 = new int[SIZE];
        int [] vetor3 = new int[SIZE];
        int [] vetor4 = new int[SIZE];
        for (int i=0 ; i < SIZE ; i++) {
            System.out.println("Digite o "+(i+1)+"º numero do v1");
            System.out.print("-->");
            vetor1[i] = input.nextInt();
            while (vetor1[i] <= 0) {
                System.out.println("\nNumero deve ser positivo!");
                System.out.println("Digite o "+(i+1)+"º numero do v1");
                System.out.print("-->");
                vetor1[i] = input.nextInt();
            }
        }
        System.out.println(" ");
         for (int i=0 ; i < SIZE ; i++) {
            System.out.println("Digite o "+(i+1)+"º numero do v2");
            System.out.print("-->");
            vetor2[i] = input.nextInt();
            while (vetor2[i] <= 0) {
                System.out.println("\nNumero deve ser positivo!");
                System.out.println("Digite o "+(i+1)+"º numero do v1");
                System.out.print("-->");
                vetor2[i] = input.nextInt();
            }
        }
        System.out.println(" ");
        for (int i=0; i < SIZE ; i++) {
            vetor3[i] = vetor1[i] + vetor2[i];
            System.out.println("Resultado da soma "+(i+1)+" :"+vetor3[i]);
        }
        for (int i=0 ; i < SIZE ; i++) {
            if (vetor1[i] == vetor2[i]){
                vetor4[i] = vetor1[i];
            }
        }
        System.out.println(" ");
        System.out.println("Valores que se repetem!");
        for (int i=0; i < SIZE ; i++) {
            if (vetor4[i] > 0) {
                System.out.println("-->"+vetor4[i]);
            }
        } 
    }
}
