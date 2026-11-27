//Faça um programa que receba 10 números aleatórios e armazene-os em um
//vetor. Em seguida substitua todos os números ímpares por “0” e os números
//pares por “1”
import java.util.Scanner;

public class L04Ex36 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int op;
        do {
            int[] n = new int[10];
            for (int i=0; i<10;i++){
                System.out.print("Digite o ["+(i+1)+"º] numero inteiro --> ");
                n[i] = input.nextInt();
                while (n[i] <= 0){
                    System.out.println("Numero deve ser positivo, inteiro!");
                    System.out.print("Digite o ["+(i+1)+"º] numero inteiro --> ");
                    n[i] = input.nextInt();
                }
            }
            System.out.println(" ");
            for (int i=(n.length - 1); i>=0;i--) {
                if ( (n[i]%2) == 0) {
                    System.out.println("Seu numero -->"+(i+1)+"º --> 1");
                } else {
                    System.out.println("Seu numero -->"+(i+1)+"º --> 0");
                }
            }
            System.out.println("Deseja rodar novamente?");
            System.out.println("1 para SIM / 0 para NAO");
            System.out.print("Escolha --> ");
            op = input.nextInt();
            while (op!=0 && op !=1) {
                System.out.println("Escolha invalida!");
                System.out.println("1 para SIM / 0 para NAO");
                System.out.print("Escolha-->");
                op = input.nextInt();
            }
        } while (op != 0);
        input.close();
    } 
}