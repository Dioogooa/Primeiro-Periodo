import java.util.Scanner;

public class L03Ex04 {
    public static void main(String[] args){
        Scanner d = new Scanner(System.in);
        int pessoas=0,medValorConta=0,menos500=0,escolha,somaConta=0, valorConta;
        int menorValor = Integer.MAX_VALUE;
        String cpf, menorCpf=" ";

        System.out.println("-------------------------");
        System.out.println("BEM VINDO A OIE TELEFONIA");
        System.out.println("[1] Para iniciar!");
        System.out.println("[0] Para sair X");
        System.out.print("ESCOLHA -->");
        escolha = d.nextInt();
        d.nextLine();
        do {
            System.out.println("----------");
            System.out.print("\nCPF:");
            cpf = d.nextLine();
            //verifica se o cpf foi digitado corretamente!
            while (cpf.length() != 11){
                System.out.println("CPF INVALIDO!");
                System.out.print("CPF:");
                cpf = d.nextLine();
            }
            //Valida se o valor da conta e positivo!
            System.out.print("Digite o valor da conta:");
            valorConta = d.nextInt();
            while (valorConta<=0){
                System.out.print("Valor da conta deve ser positivo -->");
                valorConta= d.nextInt();
            }
            //processamento
            somaConta = somaConta + valorConta;
            pessoas++;
            //verifica menor valor, e adiciona o cpf do menor valor ao menor cpf!
            if (valorConta < menorValor) {
                menorValor = valorConta;
                menorCpf = cpf; 
            }
            if (valorConta<500){
                menos500++;
            }
            System.out.println("\n[1] Para Continuar!");
            System.out.println("[0] Para sair X");
            System.out.print("ESCOLHA -->");
            escolha = d.nextInt();
            d.nextLine();
            //limpa buffer
        } while (escolha!=0);

        if (pessoas > 0) {
            medValorConta = somaConta / pessoas;
        }
        System.out.println("\nQuantidade de contribuntes--> "+pessoas);
        System.out.println("Media dos valores das contas --> "+medValorConta);
        System.out.println("CPF do cliente com menor conta --> "+menorCpf);
        System.out.println("Quantos clientes pagam menos que 500 --> "+menos500);
        System.out.println("\nFim");
        d.close();
    }
}