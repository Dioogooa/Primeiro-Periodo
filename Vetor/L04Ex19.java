//Faça um algoritmo que gere os dez primeiros números primos acima de 100 e
//armazene-os em um vetor, escrevendo ao final o vetor resultante.
// numero primo tem 2 div apenas, 1 e ele mesmo, para chegar nesse resultado preciso dividir o numero por todos
// os numeros ate ele

public class L04Ex19 {
    public static void main(String[] args) {
        int[] primos = new int[10];
        int qtdPrimos=0, qtdDiv;
        for (int n=101; qtdPrimos < 10; n++) { //loop para aumentar o N
            qtdDiv=0;
            for (int div=2; div < n; div++) { //loop para testar quantidade de divisores (desconsiderando o 1 e o propio n)
                if (n % div == 0) {
                    qtdDiv++;
                }
            }
            if (qtdDiv==0) { // if para aumentar 1 na qtd de primos, e alocar o n sem divisores ao vetor primos!
                primos[qtdPrimos] = n;
                qtdPrimos++;
            }
        }
        for (int i=0; i < 10; i++) { //for para lista o vetor primos
            System.out.println((i+1)+"º primo apos o 100 -->"+primos[i]);
        }
    }
}