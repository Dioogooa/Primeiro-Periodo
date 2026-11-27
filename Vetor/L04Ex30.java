import java.util.Scanner;
//Faça um programa que leia a quantidade de pessoas n (n > 0 – faça a validação)
//Crie dois vetores peso e altura onde serão armazenados o peso e a altura
//Calcule e armazene em um terceiro vetor, o IMC dessas pessoas
//IMC = peso / (altura * altura)
//Armazenar no vetor IMC < 15 - Abaixo do peso!

public class L04Ex30 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int nPessoas, qtdAbaixodopeso=0;

        System.out.println("=========================");
        System.out.println("Bem vindo ao Teste de IMC");
        System.out.println("\nQuantas pessoas ira avaliar?");
        System.out.print("Quantidade --> ");
        nPessoas = input.nextInt();
        while (nPessoas <= 0) {
            System.out.println("\nQuantidade de pessoas precisa ser positiva!");
            System.out.println("\nQuantas pessoas ira avaliar?");
            System.out.print("Quantidade --> ");
            nPessoas = input.nextInt();
        }

        float [] peso = new float[nPessoas];
        float [] altura = new float[nPessoas];
        float [] imc = new float[nPessoas];
        float [] imcAbaixopeso = new float[nPessoas];

        System.out.println(" ");
        for (int i=0; i < nPessoas; i++) {
            System.out.println("Digite o peso e altura da pessoa "+(i+1));
            System.out.print("--> ");
            peso[i] = input.nextFloat();
            while (peso[i] <= 0) {
                System.out.println("\nPeso deve ser positivo!");
                System.out.print("--> ");
                peso[i] = input.nextFloat();
            }
            System.out.print("--> ");
            altura[i] = input.nextFloat();
            while (altura[i] <= 0) {
                System.out.println("\nAltura deve ser positivo!");
                System.out.print("--> ");
                altura[i] = input.nextFloat();
            }
            imc[i] = peso[i] / (altura[i]*altura[i]);
        }

        System.out.println(" ");
        System.out.println("Resultado dos indices!");
        for (int i=0; i < nPessoas; i++) {
            System.out.printf("Pessoa %d IMC -->%.2f %n",(i+1),imc[i]);
            if (imc[i]<15) {
                System.out.println("Abaixo do peso!");
                imcAbaixopeso[i] = imc[i];
                qtdAbaixodopeso++;
            }
        }
        
        if (qtdAbaixodopeso > 0) {
            System.out.println(" ");
            System.out.println("\nPessoas abaixo do peso:"+qtdAbaixodopeso);
            for (int i=0; i < qtdAbaixodopeso; i++) {
                System.out.printf("IMC -->%.2f %n",imcAbaixopeso[i]);
            }
        }
    }
}
