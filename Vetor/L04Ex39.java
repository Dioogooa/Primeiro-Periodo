//Faça um programa que armazene o nome e a idade de 30 pessoas (cada
//informação em um vetor). Emita um relatório com o nome das pessoas que
//podem votar (acima de 16 anos) mas não podem tirar carteira de motorista.
import java.util.Scanner;

public class L04Ex39 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String[] nome = new String[3];
        int[] idade = new int[3]; 
        System.out.println("-----------");
        System.out.println("Bem vindo!");
        System.out.println("Analise de aptos a votar, mas não a tirar CNH!");
        for (int i=0; i < 3; i++ ) {
            System.out.println(" ");
            System.out.print("Nome da "+(i+1)+"º pessoa:");
            nome[i] = input.nextLine();
            System.out.print("Idade --> ");
            idade[i] = input.nextInt();
            input.nextLine();
            while (idade[i] <= 0) {
                System.out.println("Idade nao pode ser 0 ou negativa!");
                System.out.print("Idade --> ");
                idade[i] = input.nextInt();
                input.nextLine();
            }
        }
        for (int i=2 ; i>=0 ; i-- ) {
            if (idade[i]>=16 && idade[i]<18) {
                System.out.println(" ");
                System.out.println(nome[i]+", apto! ("+idade[i]+")");
            }
        }
        input.close();
    }
}