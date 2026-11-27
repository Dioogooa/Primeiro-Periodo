import java.util.Scanner;
//Faça um programa que receba e armazene em um vetor os lucros obtidos durante os 30 dias
//calcule e imprima o total ganho pela empresa ao final do mês
//Além disso, mostre quantos dias o lucro foi menor que 500,00 e quais dias
//os lucros superaram a média mensal.

public class L04Ex29 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        float[] lucro = new float[30];
        int lucroMenor500=0, maiorQueMedia=0;
        float mediaLucro=0, somaLucro=0;

        System.out.println("============================");
        System.out.println("Bem vindo ao gestor de lucro");
        System.out.println(" ");
        for (int dia=0; dia < lucro.length ; dia++) {
            System.out.println("Qual foi o lucro no dia "+(dia+1));
            System.err.print("--> ");
            lucro[dia] = input.nextFloat();
            somaLucro += lucro[dia];
        }
        System.out.println(" ");
        mediaLucro = somaLucro / lucro.length;
        System.out.println("Resultado mensal !");
        System.out.printf("Lucro total -->R$%.2f %n",somaLucro);
        System.out.printf("Media de lucro diaria -->R$%.2f %n",mediaLucro);
        System.out.println("\nDias que o lucro foi maior que a media:");
        for (int dia=0; dia < lucro.length; dia++) {
            if (lucro[dia] < 500) {
                lucroMenor500++;
            }
            if (lucro[dia] > mediaLucro) {
                maiorQueMedia++;
                System.out.println("Dia "+(dia+1)+" , lucro -->"+lucro[dia]);
            }
        }
        System.out.println("\nDias que o lucro foi menor que 500 -->"+lucroMenor500);
    }
}
