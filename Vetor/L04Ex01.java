import java.util.Scanner;
//Elabore um Programa que leia uma sequência de números, e os mostre por ordem inversa.

public class L04Ex01 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[] numero = new int[5];
        for (int i=0; i < numero.length ; i++ ) {
            System.out.print("Digite o numero "+(i+1)+": ");
            numero[i] = input.nextInt();
        }
        System.out.println("\nSequencia dos numeros invertidas!");
        for (int i=(numero.length -1); i>=0; i--) {
            System.out.println((i+1)+"º Numero -> "+numero[i]);
        }
    }
}
