import java.util.Scanner;

public class ex04Slide {
    public static void main(String [] args) {
        Scanner input = new Scanner(System.in);
        int atleta, peso50menos=0;
        float peso, pesoMedio, somaPeso=0;
        System.out.println("===========================");
        System.out.println("Sistema de pesagem GOIAS FC");
        System.out.println("Para encerrar digite 0 para atletas!");
        System.out.print("Quantos atletas tem o time -->");
        atleta = input.nextInt();
        while (atleta < 0) {
            System.out.println("Numero de atletas deve ser positivo!");
            System.out.print("Numero de atletas -->");
            atleta = input.nextInt();
        }
        System.out.println(" ");
        for (int i=0 ; i < atleta; i++) {
            System.out.print("Qual o peso do atleta -->");
            peso = input.nextFloat();
            somaPeso += peso;
            while (peso <= 0) {
                System.out.println("Peso deve ser maior que zero!");
                System.out.print("Peso -->");
                peso = input.nextFloat();
                somaPeso = somaPeso + peso;
            }
            if (peso < 50) {
                peso50menos++;
            }
        }
        pesoMedio = somaPeso / atleta;
        System.out.println("\n==========================");
        System.out.printf("\nO peso medio dos atletas é -->%.1f kg", pesoMedio);
        System.out.println("\nQuantidade de atletas com menos de 50kgs -->"+peso50menos+ " atletas!");
        System.out.println("");
    }
}

