import java.util.Scanner;
//Faça um programa que leia as 20 respostas (validar de 1 a 5)
//coloque-as em um vetor de inteiros e determine a frequência de cada classificação
//Mostre um relatório com o valor numérico das frequências e através de um histograma

public class L04Ex43 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[] notas = new int[20];
        int n1=0,n2=0,n3=0,n4=0,n5=0;
        for (int i=0 ; i < notas.length ; i++) {
            System.out.println("Qual a nota voce da para a comida da universidade?");
            System.out.println("[1] Horrivel\n[2] Ruim\n[3] Media\n[4] Boa\n[5] Excelente");
            System.out.print("Sua escolha --> ");
            notas[i] = input.nextInt();
            while (notas[i] < 1 || notas[i] > 5) {
                System.out.println("escolha invalida 1 a 5!");
                System.out.println("Qual a nota voce da para a comida da universidade?");
                System.out.println("[1] Horrivel\n[2] Ruim\n[3] Media\n[4] Boa\n[5] Excelente");
                System.out.print("Sua escolha --> ");
                notas[i] = input.nextInt();
            }
            if (notas[i] == 1) {
                n1++;
            } else {
                if (notas [i] == 2) {
                    n2++;
                } else {
                    if (notas[i] == 3) {
                        n3++;
                    } else {
                        if (notas[i] == 4) {
                            n4++;
                        } else {
                            n5++;
                        }
                    }
                }
            }
        }
        System.out.println("\nHistograma");
        System.out.println("Nota 1: "+n1+" votos");
        System.out.println("Nota 2: "+n2+" votos");
        System.out.println("Nota 3: "+n3+" votos");
        System.out.println("Nota 4: "+n4+" votos");
        System.out.println("Nota 5: "+n5+" votos");
        input.close();
    }
}