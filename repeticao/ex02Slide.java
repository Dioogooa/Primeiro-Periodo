import java.util.Scanner;

public class ex02Slide {   
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int ni, nf, escolha;
        do {
            System.out.println("================");
            System.out.println("CONTADOR 5 + 5");
            System.out.print("\nDigite o numero inicial -->");
            ni = input.nextInt();
            System.out.print("Digite o numero final -->");
            nf = input.nextInt();
            while (ni == nf) {
                System.out.println("Numeros não podem ser iguais!!");
                System.out.print("\nDigite o numero inicial -->");
                ni = input.nextInt();
                System.out.print("Digite o numero final -->");
                nf = input.nextInt();
            }
            if (ni < nf){
                for (int i = ni; ni <= nf; ni = ni + 5) {
                    System.out.println(ni);
                }
            } else {
                for (int i = ni; nf <= ni ; ni = ni - 5) {
                    System.out.println(ni);
                }
            }
            System.out.println("Pressione 0 usar novamente! \nPara sair qualquer outra tecla.");
            System.out.print("Escolha -->");
            escolha = input.nextInt();
        } while (escolha == 0);
        System.out.println("\nFIM");
    }
}
