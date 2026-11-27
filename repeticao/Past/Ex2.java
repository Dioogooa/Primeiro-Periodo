import java.util.Scanner;

public class Ex2 {
    public static void main(String[] args) {
        Scanner d = new Scanner(System.in);
        int idade, qtdPessoas=0,crianca=0,adl=0,jovem=0,adulto=0,idoso=0;
        System.out.print("Digite uma idade ou zero para finalizar: ");
        idade = d.nextInt();
        while (idade != 0) {
            while (idade < 0 ){
                System.out.print("Idade deve ser positiva.. --> ");
                idade = d.nextInt();
            }
            qtdPessoas++;
            if (idade<=11){
                crianca++;
            } else {
                if (idade<=15){
                    adl++;
                } else {
                    if (idade<=20){
                        jovem++;
                    } else {
                        if (idade<=59){
                            adulto++;
                        } else {
                            idoso++;
                        }
                    }
                }
            } 
                
            System.out.print("Digite um idade ou zero para finalizar: ");
            idade = d.nextInt();
        }
        System.out.println("\nQuantidade total de pessoas: "+qtdPessoas);
        System.out.println("Crianças:"+crianca);
        System.out.println("Adolecesntes:"+adl);
        System.out.println("Jovems:"+jovem);
        System.out.println("Adultos:"+adulto);
        System.out.println("Idosos:"+idoso);
    }
}