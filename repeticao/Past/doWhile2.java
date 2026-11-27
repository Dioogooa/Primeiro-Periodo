import java.util.Scanner;

public class doWhile2 {
    public static void main(String[] args) {
        Scanner d = new Scanner(System.in);
        
        char sexo;
        int idade, pessoas, homens=0, mulheres=0;
        int obesos=0, idosos=0, somaIdades=0;
        float peso, mediaIdades;

        do {
            System.out.print("Digite a idade ou zero para finalizar: ");
            idade = d.nextInt();
            if (idade != 0){
                System.out.print("Digite o peso:");
                peso = d.nextFloat();
                System.out.print("Digite o sexo (F) ou (M):");
                sexo = d.next().charAt(0);
                while ((sexo != 'F') && (sexo != 'M')){
                    System.out.print("Digite o sexo (F) ou (M):");
                    sexo = d.next().charAt(0);
                }
                somaIdades += idade;
                if (idade>=60){
                    idosos++;
                }
                if (sexo == 'F') {
                    mulheres++;
                } else {
                    homens++;
                    if (peso>=80){
                        obesos++;
                    }
                }
            }
        } while (idade != 0);
        pessoas = homens+mulheres;
        mediaIdades = (float) somaIdades / pessoas;
        System.out.println("Numero de pessoas:"+pessoas);
        System.out.println("A media das idades:"+mediaIdades);
        System.out.println("Quantidade de mulheres:"+mulheres);
        System.out.println("Quantidade de homens:"+homens);
        System.out.println("Quantidade de idosos:"+idosos);
        System.out.println("Quantidade de homens obesos:"+obesos);
        System.out.println("\nFIM");
    }
}