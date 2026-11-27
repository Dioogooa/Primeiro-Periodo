import java.util.Scanner;

public class L03Ex44 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n, res;
        System.out.println("===================");
        System.out.print("Digite um numero -->");
        n = input.nextInt();
        while (n < 0) {
            System.out.println("Numero deve ser positivo!");
            System.out.print("Digite um numero -->");
            n = input.nextInt();
        }
        while (n != 0) {
            for (int i=1; i <= 10; i++) {
                res = n * i;
                System.out.println(n+" x "+i+" = "+res);
            }
            System.out.print("Digite um numero ou 0 p/ sair -->");
            n = input.nextInt();
            while (n < 0) {
                System.out.println("Numero deve ser positivo!");
                System.out.print("Digite um numero -->");
                n = input.nextInt();
            }
        }
        System.out.println("\nFIM!");
    }
}
