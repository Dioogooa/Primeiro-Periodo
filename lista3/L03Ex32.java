import java.util.Scanner;

public class L03Ex32 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n, res, nDiv;
        System.out.println("[0] para sair");
        System.out.print("Digite o numero -->");
        n = input.nextInt();
        while (n != 0) {
            for (int i=1; i < n; i++) {
              res = n % i;
              if (res == 0) {
                nDiv = n / i;
                System.out.println("Divisor ->" + nDiv);
              }
            }
            System.out.println("\n[0] para sair");
            System.out.print("Digite o numero -->");
            n = input.nextInt();
        }
        System.out.println("\nFIM!");
    }
}