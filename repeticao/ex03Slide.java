import java.util.Scanner;

public class ex03Slide {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n, res;
            System.out.println("======================");
            System.out.println("=== TABUADA ONLINE ===");
            System.out.println("======================");
            System.out.println("Para encerrar digite 0 para o numero.");
            System.out.println("Abaixo digite a número que deseja ver a tabuada!");
            System.out.print("Numero -->");
            n = input.nextInt();
            while (n < 0) {
                System.out.println("O numero de deve ser maior que zero!");
                System.out.print("Numero -->");
                n = input.nextInt();
             }
             while (n != 0) {
             System.out.println("================");
             for (int i=1; i <= 10; i++) {
                res = n*i;
                 System.out.println(n+" x "+i+ " = "+res);
             }
             System.out.println("================");
             System.out.print("\n[0] para encerrar \nNumero -->");
             n = input.nextInt();
            }
        System.out.println("\nFIM");
    }
}