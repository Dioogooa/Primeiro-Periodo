import java.util.Scanner;

public class L03Ex35 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int ni, nf, escolha;
        do {
            System.out.println("===================");
            System.out.println("Contador eletronico");
            System.out.print("Digite o valor inicial da contagem -->");
            ni = input.nextInt();
            System.out.print("Digite o valor final da contagem -->");
            nf = input.nextInt();
            System.out.println(" ");
            while (ni >= nf){
                System.out.println("\nErro - Numero inicial maior ou igual ao final.");
                System.out.println("Contagem deve ser crescente");
                System.out.print("Digite o valor inicial da contagem -->");
                ni = input.nextInt();
                System.out.print("Digite o valor final da contagem -->");
                nf = input.nextInt();
            }
            for (int i=ni; ni <= nf; ni++){
                System.out.println(ni);
            }
            System.out.println("\nDeseja continuar?");
            System.out.println("Para sim digite 1");
            System.out.println("Para não, digite outro numero!");
            System.out.print("Escolha -->");
            escolha = input.nextInt();
        } while (escolha == 1);
        System.out.println("\nFIM..");
        input.close();
    }
}