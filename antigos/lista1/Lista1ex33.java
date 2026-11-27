import java.util.Scanner;

public class Lista1ex33 {
	public static void main(String[] args) {
		Scanner d = new Scanner(System.in);
		int x, x1, x2;
		System.out.println("---------------------------------------------------------------");
		System.out.print("\nDigite um numero para descobrir seu antecessor e seu sucessor!\nSEU NUMERO: ");
		x = d.nextInt();
		x1 = x-1;
		x2 = x+1;
		System.out.println("\nSeu antecessor é: "+x1+"\nSeu sucessor é: "+x2);
	}
}