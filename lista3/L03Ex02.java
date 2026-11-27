import java.util.Scanner;

public class L03Ex02 {
    public static void main(String[] args){
        Scanner d = new Scanner(System.in);
        int cc, saldo100200=0, cliente=0;
        float saldo, porcentagem=0;
        String nome;

        System.out.println("\nBANCO BB");
        System.out.println("PARA FINALIZAR, DIGITE NEGATIVO PARA CONTA!");
        System.out.print("Digite sua conta(XXXX): ");
        cc = d.nextInt();
        d.nextLine(); //limpa buffer
       
        //verificador de conta 
        while (cc >= 9999 ) {
            System.out.println("Erro, conta invalida!");
            System.out.print("Digite novamente: ");
            cc = d.nextInt();
            d.nextLine(); //limpa buffer
        }

        while (cc >= 0) {
            System.out.print("Digite seu nome: ");    
            nome = d.nextLine();     
            System.out.print("Digite seu saldo -->");
            saldo = d.nextFloat();
            d.nextLine(); //limpar buffer
            //verificar saldo!
            while (saldo <= 0) {
                System.out.println("\nO saldo deve ser positivo!");
                System.out.print("saldo -->");
                saldo = d.nextFloat();
                d.nextLine();
            }
            //processameto
            cliente++;
            if (saldo >= 100 && saldo <=200){
                saldo100200++; //qtd de pessoas que tem saldo entre 100 a 200!
            }
            if (saldo > 500) {
                System.out.println(nome+" Cliente VIP!"); //retorna vip caso saldo 500+
            }

            //teste de loop
            System.out.println("\nPARA FINALIZAR, DIGITE NEGATIVO PARA CONTA!");
            System.out.print("Digite sua conta(XXXX): ");
            cc = d.nextInt();
            d.nextLine();
            //verifica conta
            while (cc >= 9999) {
                System.out.println("Erro, conta invalida!");
                System.out.print("Digite novamente: ");
                cc = d.nextInt();
                d.nextLine(); //limpa buffer
            }
        }
        if (cliente > 0) {
            porcentagem = (float) saldo100200 / cliente  * 100;
        }
        System.out.printf("\nPorcetagem de pessoas com saldo entre 100 a 200 --> %.2f%%\n",porcentagem);
        System.out.println("\nFIM");
        d.close();
    }
}