import java.util.Scanner;
//Faça um vetor que receba 10 caracteres, mostre a quantidade de espaços em branco dentro do vetor.

public class L04Ex41 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Character[] vetor = new Character[10];
        String leitor;
        int spaces=0;
        for (int i=0 ; i < 10; i++) {
            System.out.print("Digite 1 caractere ou nada:");
            leitor = input.nextLine();
            if (leitor.isEmpty()) {
                spaces++;
            } else {
                vetor[i] = leitor.charAt(0);
            }
        }
        System.out.println("\nQuantiade de espacos em branco --> "+spaces);
        input.close();
    }
}
