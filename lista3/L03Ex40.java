public class L03Ex40 {
    public static void main(String[] args) {
        int deno, num=1;
        float soma=0;
        for (deno = 1; deno <= 50; deno++) {
            soma = soma + (num / deno);
            num = num + 2;
        }
        System.out.printf("O valor da soma S --> %,.2f\n", soma);
    }
}
