import java.util.Scanner;

public class L03Ex03 {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        int n=0;
        System.out.println("Para finalizar qtd de pessoas igual a 0");
        System.out.print("Digite a quantidade de pessoas-->");
        n = input.nextInt();
        input.nextLine();
        while (n < 0){
            System.out.println("\nQuantidade deve ser positiva! 0 para sair.");
            System.out.print("Digite a quantidade de pessoas-->");
            n = input.nextInt();
            input.nextLine();
        }
        int [] idade = new int[n];
        float [] peso = new float[n];
        String [] nome = new String[n];
        while (n!=0) {
            for (int i=0;i<n;i++) {
            System.out.print("\nDigite o nome -->");      
            nome[i] = input.nextLine();  
            System.out.print("Digite a idade -->");
            idade[i] = input.nextInt();
            while (idade[i] <=0 ){
                System.out.println("Idade deve ser positiva!");
                System.out.print("Digite a idade -->");
                idade[i] = input.nextInt();
            }
            System.out.print("Digite o peso -->");
            peso[i] = input.nextFloat();
            input.nextLine();
            while (peso[i] <=0 ){
                System.out.println("Peso deve ser positivo!");
                System.out.print("Digite o peso -->");
                peso[i] = input.nextFloat();
                input.nextLine();
            }
            }
            for (int i=0;i<n;i++){
                if (peso[i] > 80) {
                    System.out.println(nome[i]+" , é obeso");
                }
            }
            for (int i=0;i<n;i++) {
                if (idade[i] < 18) {
                    System.out.println(nome[i]+ "Menor de idade -->"+idade[i]);
                }
            }
            System.out.println("Para finalizar qtd de pessoas igual a 0");
            System.out.print("Digite a quantidade de pessoas-->");
            n = input.nextInt();
            while (n < 0){
                System.out.println("\nQuantidade deve ser positiva! 0 para sair.");
                System.out.print("Digite a quantidade de pessoas-->");
                n = input.nextInt();
            }
        }
        System.out.println("\nFDP");
        input.close();
    }
}