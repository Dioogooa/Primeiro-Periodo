import java.util.Scanner;

public class L03Ex19 {
    public static void main(String [] args){
        Scanner input = new Scanner(System.in);
        int n=0, qtdNumeros=0, multiplo=0, somaNumeros=0;
        float restoDiv=0, mediaNumeros;
        System.out.println("Digite numero positivo ou -1 para finalizar!");
        for ( ; n != -1; ){
            System.out.print("Numero --> ");
            n = input.nextInt();
            qtdNumeros++;
            if(n == -1){
                qtdNumeros--;
            }
            while (n<-1) {
                System.out.println("EU DISSE POSITIVO!!!!!!!!");
                System.out.print("Numero --> ");
                n = input.nextInt();
            }
            somaNumeros += n;
            restoDiv = n % 8;
            if (restoDiv == 0) {
                multiplo++;
            }
        }
        mediaNumeros = somaNumeros / qtdNumeros;
        System.out.println("Dado a quantidade de numeros digitados: "+qtdNumeros);
        System.out.println("Media dos numeros --> "+mediaNumeros);
        System.out.println("Quantidade de multiplos de 8 --> "+multiplo);
    }
}