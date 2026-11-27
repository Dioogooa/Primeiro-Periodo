import java.util.Scanner;

public class L03Ex09 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int t, qA, aprovados=0, qtdTurmas=0;
        float n, mediaGeral=0;
        System.out.print("Turmas -->");
        t = input.nextInt();
        for (int i=1; i <= t; i++) {
            float somaN=0, mediaTurma=0;
            qtdTurmas++;
            System.out.print("Alunos -->");
            qA = input.nextInt();
            for (int c=1; c <= qA; c++) {
                System.out.print("nota -->");
                n = input.nextFloat();
                somaN += n;
                if (n>=6){
                    aprovados++;
                }
            }
            mediaTurma = somaN / qA;
            mediaGeral += mediaTurma;
            System.out.println("Alunos aprovados nessa turma = "+aprovados);
            System.out.println("Media dessa turma = "+mediaTurma);
        }
        mediaGeral = mediaGeral / qtdTurmas;
        System.out.println("Media geral = "+mediaGeral);
        input.close();
    }
}
