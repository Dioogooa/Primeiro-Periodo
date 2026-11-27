import java.util.Scanner;

public class L03Ex06 {
    public static void main(String[] args) {
        Scanner d = new Scanner(System.in);
        int idade, pessoas=0, mulheres=0, somaIdade=0, homens=0;
        float idadeMedia=0, alturaMediaHomens=0, altura, somaAlturas=0;
        char sexo;
        //Inicio 
        System.out.println("Para encerrar o programa digite idade negativa");
        System.out.print("Digite sua idade --> ");
        idade = d.nextInt();
        if (idade <= 0) {
            System.out.println("Saindo..");
        } else {
             while (idade > 0) {
                System.out.print("Digite seu sexo [M] ou [F] -->");
                sexo = d.next().charAt(0);
                //validacao de sexo
                while (sexo != 'M' && sexo != 'F') {
                    System.out.println("ERRO, Sexo invalido <>");
                    System.out.print("Digite seu sexo [M] ou [F] -->");
                    sexo = d.next().charAt(0);
                }
                System.out.print("Digite sua altura --> ");
                altura = d.nextFloat();
                //verificacao de altura
                while (altura <= 0) {
                    System.out.print("Digite sua altura -->");
                    altura = d.nextFloat();
                }
                //processamento
                pessoas++;
                somaIdade = somaIdade + idade;
                if (sexo == 'M') {
                    homens++;
                    somaAlturas = somaAlturas + altura;
                }
                if (sexo == 'F' && (idade>=30 && idade <=45)) {
                    mulheres++;
                }
                System.out.println("Para parar o prgrama idade negativa..");
                System.out.print("Digite sua idade -->");   
                idade = d.nextInt();
                while (idade == 0) {
                    System.out.println("Idade deve ser positiva, ou negativa caso queira encerrar.");
                    System.out.print("Escolha --> ");
                    idade = d.nextInt();
                }
            }
            idadeMedia = (float) somaIdade / pessoas;
            if (homens > 0) {
                alturaMediaHomens = somaAlturas / homens;
            }
            System.out.println("\nIdade Media--> "+idadeMedia);
            System.out.println("Total de mulheres com idade entre 30 a 45 --> "+mulheres+" Mulher(s)");
            System.out.println("Media da altura masculina --> "+alturaMediaHomens+" m");
        }
        System.out.println("\nFIM");
        d.close();
    }
}