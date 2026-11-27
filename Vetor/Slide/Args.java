public class Args {
    public static void main(String[] args) {
        if (args.length != 3) {
            System.out.println("Erro, Digite novamente o comando: ");
            System.out.println("< Args <tamanho do vetor> <valor inicial> <incremento>");
        } else {
            int dimensao = Integer.parseInt(args[0]);
            int [] vetor = new int[dimensao];
            int inicio = Integer.parseInt(args[1]);
            int incremento = Integer.parseInt(args [2]);
            for (int i = 0; i < dimensao; i++) {
                vetor [i] = inicio + (incremento * i);
            }
            System.out.printf("%s%8s%n","Indice","Valor");
            for (int i = 0; i < vetor.length; i++) {
                System.out.printf("%5d%8d%n", i, vetor[i]);
            }
        }
    }
}