import java.util.Scanner;

public class L03Ex17 {
    public static void main(String[] args) {
        Scanner d = new Scanner(System.in);
        int idade, somaIdades=0, pessoas=0;
        float maiorAltura = Integer.MAX_VALUE;
        Float altura, mediaIdades=0f, peso, maiorPeso=0f;
        String nome, maisPesada=" ", maiorPessoa=" ";
        char sexo;
        System.out.println("Bem vindo! Para encerrar o programa digite idade negativa!");
        System.out.print("Digite sua idade -->");
        idade = d.nextInt();
        d.nextLine();
        //validacao de idade, nao pode ser negativa, zero ou positivo!
        while (idade < 0) {
            System.out.print("Idade deve ser postiva -->");
            idade = d.nextInt();
            d.nextLine();
        }
        do {
            System.out.print("Digite seu nome --> ");
            nome = d.nextLine();

            System.out.print("Digite seu sexo [M] ou [F] -->");
            sexo = d.next().charAt(0);
            //Validacao de sexo
            while (sexo != 'M' && sexo != 'F') {
                System.out.print("\nSexo invalido, [M] ou [F] -->");
                sexo = d.next().charAt(0);
            }
            System.out.print("Digite sua altura -->");
            altura = d.nextFloat();
            //Validacao de altura
            while (altura <= 0) {
                System.out.print("Altura deve ser positiva --> ");
                altura = d.nextFloat();
            }
            System.out.print("Digite seu peso --> ");
            peso = d.nextFloat();
            //verificacao de peso
            while (peso <= 0) {
                System.out.print("Peso deve ser positivo --> ");
                peso = d.nextFloat();
            }
            //Processamento
            pessoas++;
            somaIdades += idade;
            //Verificador de mulher mais pesasda
            if (sexo == 'F') {
                if (maiorPeso < peso){
                    maiorPeso = peso;
                    maisPesada = nome;
                }
            }
            //Verificador de homem mais alto
            if (sexo == 'M') {
                if (maiorAltura > altura){
                    maiorAltura = altura;
                    maiorPessoa = nome;
                }
            }

            System.out.println("Para continuar digite idade, para encerrar 0");
            System.out.print("Digite sua idade -->");
            idade = d.nextInt();
            d.nextLine();
        } while (idade != 0);
        mediaIdades = (float) somaIdades / pessoas;
        System.out.println("\nO homem mais alto --> "+maiorPessoa);
        System.out.println("Com altura de --> "+maiorAltura+ " m");
        System.out.println("A atleta mais pesada --> "+maisPesada);
        System.out.println("Com peso de --> "+maiorPeso+" kgs");
        System.out.println("A media das idades dos atletas --> "+mediaIdades);
        System.out.println("\nFIM");
        d.close();
    }
}