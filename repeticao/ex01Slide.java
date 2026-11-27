import java.util.Scanner;

public class ex01Slide {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int aluno, aprovado=0;
        float n1, n2, media;
        String nome;
        System.out.println("==========================");
        System.out.print("Quantos alunos tem a turma: ");
        aluno = input.nextInt();
        input.nextLine();
        while (aluno <= 0) {
            System.out.println("A quantidade de alunos deve ser positiva!");
            System.out.print("Alunos -->");
            aluno = input.nextInt();
            input.nextLine();
        }
        for (int i=0; i < aluno; i++) {
            System.out.print("\nDigite seu nome: ");
            nome = input.nextLine();
            System.out.print("Qual sua nota 1 -->");
            n1 = input.nextFloat();
            while (n1 < 0) {
                System.out.println("A nota deve ser positiva!");
                System.out.print("N1 --> ");
                n1 = input.nextFloat();
            }
            System.out.print("Qual sua nota 2 -->");
            n2 = input.nextFloat();
            input.nextLine();
            while (n2 < 0) {
                System.out.println("A nota deve ser positiva!");
                System.out.print("N2 --> ");
                n2 = input.nextFloat();
                input.nextLine();
            }
            media = (n1 + n2) / 2;
            if (media>=6) {
                aprovado++;
                System.out.println("");
                System.out.println(nome+" , Parabéns! Você foi aprovado.");
                System.out.println("Sua media -->"+media);
            } else {
                System.out.println("");
                System.out.println(nome+",infelizmente, você foi reprovado.");
                System.out.println("Sua media -->"+media);
            }
        }
        if (aprovado > 0) {
            System.out.println("\nA quantidade de alunos aprovados é: "+aprovado);
        }
        System.out.println("\nFIM");
    }
}