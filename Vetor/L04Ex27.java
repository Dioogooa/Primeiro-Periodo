import java.util.Scanner;
//Faça um programa que calcule a soma de dois vetores, elemento a e
//armazene os resultados obtidos em um terceiro vetor. O usuário deve escolher a 
//dimensão dos vetores. Seu programa termina quando dimensão for igual a zero. Valide
//para a dimensão não ser negativa.

public class L04Ex27 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int size;
        System.out.println("Bem vindo -- para finalizar size = 0 || -size");
        System.out.println("Qual sera o tamanho dos vetores?");
        System.out.print("--> ");
        size = input.nextInt();
        if (size <= 0) {
            System.out.println("Saindo..");
        } else {
            int [] vetor1 = new int[size];
            int [] vetor2 = new int[size];
            int [] resultado = new int[size];
            while (size > 0) {
                System.out.println(" ");
                for (int v1=0; v1 < vetor1.length ; v1++) {
                    System.out.println("Digite o "+(v1+1)+"º do vetor 1");
                    System.out.print("--> ");
                    vetor1[v1] = input.nextInt();
                    while (vetor1[v1] <= 0) {
                        System.out.println("\nNumero deve ser positivo!");
                        System.out.println("Digite o "+(v1+1)+"º do vetor 1");
                        System.out.print("--> ");
                        vetor1[v1] = input.nextInt();
                    }
                }
                System.out.println( " ");
                for (int v2=0; v2 < vetor2.length ; v2++ ) {
                    System.out.println("Digite o "+(v2+1)+"º do vetor 2");
                    System.out.print("--> ");
                    vetor2[v2] = input.nextInt();
                    while (vetor2[v2] <= 0) {
                        System.out.println("\nNumero deve ser positivo!");
                        System.out.println("Digite o "+(v2+1)+"º do vetor 1");
                        System.out.print("--> ");
                        vetor2[v2] = input.nextInt();
                    }
                }
                System.out.println(" ");
                for (int r=0; r < resultado.length ; r++) {
                    resultado[r] = vetor1[r] + vetor2[r];
                    System.out.println("Resultado da soma "+(r+1)+"º :"+resultado[r]);
                }
                System.out.println("\nBem vindo -- para finalizar size = 0 || -size");
                System.out.println("Qual sera o tamanho dos vetores?");
                System.out.print("--> ");
                size = input.nextInt();
            }
        }
    }
}

