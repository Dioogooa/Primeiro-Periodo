import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Formatter;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class Cambio {
    private static Scanner arqEntCambio;
    private static Scanner arqEntHistorico;
    public static void main(String[] args) throws IOException ,InterruptedException {
        Scanner input = new Scanner(System.in);
        int op;
        do {
            System.out.println(" ====== VISION-CÂMBIO ======");
            System.out.println("== [1] Exibir cotações    ==");
            System.out.println("== [2] Adquirir moedas    ==");
            System.out.println("== [3] Historico compras  ==");
            System.out.println("== [0] Voltar ao mainMenu ==");
            System.out.println("============================");
            System.out.print("--->");
            op = input.nextInt();
            new ProcessBuilder("cmd", "/c","cls").inheritIO().start().waitFor();

            switch (op) {
                case 1:
                    abreArqLeitura();
                    exibirCotacoes();
                    fechaArqLeitura();
                    break;
                case 2:
                    adquirirMoedas();
                    break;
                case 3:
                    abreArqHistorico();
                    lerHistorico();
                    teste de foco, da pra enxergar bem ou com o tempo isso ira fazer mal para minha vista?
                    fechaArqHistorico();
            }
         } while (op != 0);
        input.close();
    }

    //CASE 01
    public static void abreArqLeitura() { //agora abro o arquivo txt para leitura!!
        try {
            arqEntCambio = new Scanner(new File("cotacoes.txt")); //abre o txt para leitura (criacao dessa classe MT UTIL)
        }
        catch (FileNotFoundException fileNotFoundException) { //catch para puxar a biblioteca que procura o arquivo txt
            System.err.println("Erro ao abrir txt cotacoes");
            System.exit(1);
        }
    }

    public static void exibirCotacoes() { //ler registros do txt cotacoes e exibe CASE 1
        System.out.printf("%n%-5s %-20s %15s%n", "Código", "Moeda", "Valor em BRL");

        try {
            while (arqEntCambio.hasNext()) {
                String codigo = arqEntCambio.next();
                String moeda = arqEntCambio.next().replace("_", " ");
                Double valor = arqEntCambio.nextDouble();
                System.out.printf("%-5s %-20s R$ %12.2f%n", codigo, moeda, valor);
            }
        } catch (NoSuchElementException e) {
            System.err.println("Arquivo corrompido!");
        }
    }

    public static void fechaArqLeitura () {
        if (arqEntCambio != null) {
            arqEntCambio.close();
        }
    }
    //FIM CASE 01
    //CASE 02
    public static void adquirirMoedas () throws IOException, InterruptedException{ 
        Scanner input = new Scanner(System.in);
        int flag;
        String codMoeda;
        double qtd, valorTotal, cotacao;
        char op;

        do {
            System.out.println("\n====================");
            System.out.print("Digite o codigo da moeda (ex:USD, EUR): "); //le codigo da moeda
            codMoeda = input.next().toUpperCase();
            cotacao = buscarCotacao(codMoeda);
            while (cotacao == -1) { // implementar o while com exibicao da tabela, alem de uma flag para encerrar.
                System.out.println("Moeda nao encontrada");
                System.out.println("Para verificar a lista novamente digite 'LISTA' ");
                System.out.print("Digite o codigo da moeda (ex:USD, EUR) ou: "); //le codigo da moeda
                codMoeda = input.next().toUpperCase();
                cotacao = buscarCotacao(codMoeda);
                if (codMoeda.equals("LISTA")) { // caso usario tenha esquicido o codigo, puxa a lista novamente!
                    abreArqLeitura();
                    exibirCotacoes();
                    fechaArqLeitura();
                    System.out.print("Digite o codigo da moeda (ex:USD, EUR) ou: "); //le codigo da moeda
                    codMoeda = input.next().toUpperCase();
                    cotacao = buscarCotacao(codMoeda);
                }
            }

            System.out.printf("Cotação atual: 1 %s = R$%.2f%n", codMoeda, cotacao); //exibe valor em realação ao real da moeda escolhida
            System.out.print("Valor em "+codMoeda+" --> "); //le valor em moeda estrangeira
            qtd = input.nextDouble();
            while (qtd <= 0) {
                System.out.println("Valor precisa ser positivo!");
                System.out.println("Valor em "+codMoeda+" --> ");
                qtd = input.nextDouble();
            }
            valorTotal = qtd * cotacao;

            System.out.printf("%nTotal: R$%.2f%n",valorTotal);
            System.out.print("Confirmar compra? (S/N)-->");
            op = input.next().toUpperCase().charAt(0);//confirma compra
            while (op != 'S' && op != 'N' ) { 
                System.out.println("Escolha invalida [S] ou [N]!");
                System.out.print("Confirmar compra? (S/N)-->");
                op = input.next().toUpperCase().charAt(0);
            }

            if (op == 'S') {
                salvarHistorico(codMoeda, qtd, valorTotal); 
                System.out.println("Compra realizada com sucesso!");
            } 
            else {
                System.out.println("Compra cancelada!");
            }
            new ProcessBuilder("cmd", "/c","cls").inheritIO().start().waitFor();
            System.out.println("[1] continuar comprando!\n[0] Voltar ao menu Cambio");//ler flag
            System.out.print("Escolha -->");
            flag = input.nextInt();
            new ProcessBuilder("cmd", "/c","cls").inheritIO().start().waitFor();

            while (flag != 1 && flag != 0) {
                System.out.println("Escolha invalida!");
                System.out.println("[1] continuar comprando!\n[0] Voltar ao menu Cambio");//ler flag
                System.out.print("Escolha -->");
                flag = input.nextInt();
                new ProcessBuilder("cmd", "/c","cls").inheritIO().start().waitFor();
            }
        } while (flag != 0);
    }
    //FIM CASE 02
    
    //INICIO CASE 03
    public static double buscarCotacao(String codMoeda) { //Metodo para funcionar o adquirirMoedas()
        Scanner localBuscar = null;
        try {
                localBuscar = new Scanner(new File("cotacoes.txt")); //abre o txt para leitura (criacao dessa classe MT UTIL)
            }
            catch (FileNotFoundException fileNotFoundException) { //catch para puxar a biblioteca que procura o arquivo txt
                System.err.println("Erro ao abrir txt cotacoes");
                System.exit(1);
            }
            try {
                while (localBuscar.hasNext()) { //percorre a lista de cotacoes
                    String codigo = localBuscar.next();
                    String moeda = localBuscar.next(); //le mais n usa
                    Double valor = localBuscar.nextDouble();
                    if (codigo.equalsIgnoreCase(codMoeda)) { //aqui verifica se o codigo bate com o cod digitado e ignora diferencas de maisculo/minusculo
                        localBuscar.close();
                        return valor; //caso if true retorna o valor da moeda
                    }
                }
                localBuscar.close();
            } catch (NoSuchElementException e) {
                System.err.println("Erro ao abrir arquivo de cotações");
            }
            return -1; // assim so retorna dps que verificar todas as possibilidades! (com else da erro na primeira errada)
        }

    public static void salvarHistorico (String codMoeda, double qtd, double valorTotal) {
        try {
            Formatter arqSaidaHistorico = new Formatter(new FileOutputStream("historico.txt",true)); 
            arqSaidaHistorico.format("%s %.2f %.2f%n", codMoeda, qtd,valorTotal);
            arqSaidaHistorico.close();
        } catch(FileNotFoundException e) {
            System.err.println("Erro ao salvar histórico.");
        }
    }


    public static void abreArqHistorico() { //agora abro o arquivo txt para leitura!!
        try {
            arqEntHistorico = new Scanner(new File("historico.txt")); //abre o txt para leitura (criacao dessa classe MT UTIL)
        }
        catch (FileNotFoundException fileNotFoundException) { //catch para puxar a biblioteca que procura o arquivo txt
            System.err.println("Erro ao abrir txt historico.txt");
            System.exit(1);
        }
    }

    public static void lerHistorico () {
        System.out.printf("%-10s %-15s %s\n", "Cod", "Valor", "Preço em BRL");

        try {
            while (arqEntHistorico.hasNext()) {
                String codMoeda = arqEntHistorico.next();
                double qtd = arqEntHistorico.nextDouble();
                double valorTotal = arqEntHistorico.nextDouble();
                System.out.printf("%-10s %-15.2f %-15.2f%n", codMoeda, qtd, valorTotal);
            }
        } catch (NoSuchElementException e) {
            System.err.println("Arquivo corrompido!");
        }
    }

     public static void fechaArqHistorico () {
        if (arqEntHistorico != null) {
            arqEntHistorico.close();
        }
    }

    public static void limparTela () {
         try {
        // Cria e executa o comando cls do Windows
        ProcessBuilder pb = new ProcessBuilder("cmd", "/c", "cls");
        Process process = pb.inheritIO().start();
        process.waitFor();
    } catch (IOException e) {
        System.out.println("Erro ao executar comando de limpeza: " + e.getMessage());
    } catch (InterruptedException e) {
        Thread.currentThread().interrupt(); // Restaura o estado de interrupção
        System.out.println("Limpeza interrompida: " + e.getMessage());
    }
    }
}