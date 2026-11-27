import java.util.Scanner;
//Cada prova tem 10 questões, cada questão valendo um ponto
//O primeiro conjunto de dados a ser lido será o gabarito para a correção da prova
//Os outros dados serão os números dos alunos e suas respectivas respostas
// para cada aluno, o seu número e sua nota;
// a porcentagem de aprovação, sabendo-se que a nota mínima é 6;

public class L04Ex09 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        char [] gabarito = new char[5];
        int alunos, qtdAprovados=0;
        float porcAprovados;
        System.out.println("====================");
        System.out.println("Bem vindo professor!");
        System.out.println("Primeiro vamos ao gabarito..\n");
        for (int i=0 ; i < gabarito.length ; i++) { //leitura de gabarito
            System.out.print("Qual a resposta da pergunta "+(i+1)+" -->");
            gabarito[i] = input.next().charAt(0);
            while (gabarito[i] != 'a' && gabarito[i] != 'b' && gabarito[i] != 'c' && gabarito[i] != 'd' && gabarito[i] != 'e') {
                System.err.println("\nResposta invalida! (a-b-c-d-e)");
                System.out.print("Qual a resposta da pergunta "+(i+1)+" -->");
                gabarito[i] = input.next().charAt(0);
            }
        }
        System.out.println("\nQuantos alunos fizeram essa prova?");
        System.out.print("-->");
        alunos = input.nextInt();
        char [] respostas = new char[5];
        int [] notas = new int[alunos];
        for (int i=0; i < notas.length; i++) {
            int nota=0;
            System.out.println(" ");
            for (int r=0; r < gabarito.length ; r++) {
                System.out.print("Aluno "+(i+1)+", digite a resposta "+(r+1)+" -->");
                respostas[r] = input.next().charAt(0);
                while (respostas[r] != 'a' && respostas[r] != 'b' && respostas[r] != 'c' && respostas[r] != 'd' && respostas[r] != 'e') {
                    System.err.println("\nResposta invalida! (a-b-c-d-e)");
                    System.out.println("Qual a resposta da pergunta "+(r+1)+" -->");
                    respostas[r] = input.next().charAt(0);
                }
                if (respostas[r] == gabarito[r]) {
                    notas[i] = notas[i] + 2;
                }
            }
        }
        System.out.println("\nResultado!");
        for (int i=0; i < alunos ; i++) {
            System.out.println("Aluno "+(i+1)+" nota--> "+notas[i]);
            if (notas[i] > 6) {
                qtdAprovados++;
            }
        }
        porcAprovados = (float) qtdAprovados / alunos * 100;
        System.out.println("\nPorcentagem de pessoas que foram aprovadas -->"+porcAprovados+"%");
    }
}
