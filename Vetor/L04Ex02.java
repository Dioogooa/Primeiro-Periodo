import java.util.Scanner;
//Elabore um algoritmo que dada uma sequência de 20 números, indique qual a 
//porcentagem que cada um representa em relação ao total 15 + 25 + 35 + 5 + 20

public class L04Ex02 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[] numeros = new int[10];
        int somaNumeros=0;
        float porc;
        for (int i=0; i < numeros.length; i++) {
            System.out.print("digite o "+(i+1)+" numero: ");
            numeros[i] = input.nextInt();
            somaNumeros += numeros[i];
        }
        System.out.println("Indices e suas respectivas porcentagens em relacao ao total!");
        System.out.println("TOTAL --> "+somaNumeros);
        for (int i=0; i < numeros.length ; i++) {
            porc = (float) numeros[i] / somaNumeros * 100;
            System.out.printf("\nNumero indice %d, porcentagem ao total -->%.1f%%",(i+1),porc);
        }
    }
}
