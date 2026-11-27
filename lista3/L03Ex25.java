import java.util.Scanner;

public class L03Ex25 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int cpf, flag, pessoas=0, maisde500=0,cpfMaior=0;
        float valor, menorValor=0, maiorValor=0, somaValor=0, mediaValor=0;
        System.out.print("Digite cpf ou 0 para sair-->");
        cpf = input.nextInt();
        while (cpf < 0) {
            System.out.println("CPF invalido");
            System.out.print("Digite cpf ou 0 para sair!");
            cpf = input.nextInt();
        }
        if (cpf == 0) {
            System.out.println("Saindo...");
        }
        else {
            while(cpf != 0) {
                pessoas++;
                System.out.print("Valor da conta -->");
                valor = input.nextFloat();
                while (valor <= 0) {
                    System.out.println("Valor não pode ser negativo");
                    System.out.print("Valor da conta -->");
                    valor = input.nextFloat();  
                }
                somaValor += valor;
                if (valor > 500 ){
                    maisde500++;
                }
                if (pessoas == 1) {
                    maiorValor = valor;
                    menorValor = valor;
                    cpfMaior = cpf;
                }
                else {
                    if (maiorValor < valor) {
                        maiorValor = valor;
                        cpfMaior = cpf;
                    }
                    if (menorValor > valor) {
                        menorValor = valor;
                    }
                }
                System.out.print("\nDigite cpf ou 0 para sair-->");
                cpf = input.nextInt();
                while (cpf < 0) {
                    System.out.println("CPF invalido");
                    System.out.print("Digite cpf ou 0 para sair-->");
                    cpf = input.nextInt();
                }
            }
            mediaValor = somaValor/pessoas;
            System.out.println("\nQuantidade de contribuentes: "+pessoas);
            System.out.println("Media dos valores pagos: "+mediaValor);
            System.out.println("Cpf que paga maior conta --> "+cpfMaior);
            System.out.println("Quantidade de pessoas com o valor maior que 500 -->"+maisde500);
        }
    }
}
