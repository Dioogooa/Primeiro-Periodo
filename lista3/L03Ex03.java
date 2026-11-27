import java.util.Scanner;

public class L03Ex03 {
    public static void main(String[] args){
        Scanner d = new Scanner(System.in);
        int idade, peso, menorDe18=0;
        String nome=" ";
        System.out.println("Para encerrar digite idade negativa!");
        System.out.print("Digite sua idade -->:");
        idade = d.nextInt();
        while (idade==0) {
            System.out.print("Idade deve ser maior que zero -->");
            idade = d.nextInt();
        }
        while (idade>0) {
            System.out.print("Digite seu peso:");
            peso = d.nextInt();
            d.nextLine();
            System.out.print("Digite seu nome:");
            nome = d.nextLine();
            while (peso<=0){
                System.out.print("Peso deve ser positivo --> ");
                peso = d.nextInt();
            }
            if (peso>80) {
                System.out.print(nome);
                System.out.println(", Obeso.");
            }
            if (idade < 18) {
                menorDe18++;
            }
            System.out.print("\nDigite sua idade (para finalizar digite um numero negativo!):");
            idade = d.nextInt();
        }
        System.out.println("\nPessoas menores de 18 --> "+menorDe18);
        System.out.println("\nFIM");
        d.close();
        
    }
}