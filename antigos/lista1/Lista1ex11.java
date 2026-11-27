import java.util.Scanner;

public class Lista1ex11 {
	public static void main(String[] args) {
		Scanner d = new Scanner(System.in);
		int s1, s2, s3, s4 ,s5 ,s6, s7,t, moeda, saque;
		System.out.print("Digite o valor do saque: ");
		saque = d.nextInt();
		s1 = saque / 200;
		t = saque % 200;
		s2 = t / 100;
		t = saque % 100;
		s3 = t / 50;
		t = saque % 50;
		s4 = t / 20;
		t = saque % 20;
		s5 = t / 10;
		t = saque % 10;
		s6 = t / 5 ;
		t = saque % 5;
		s7 = t / 2;
		t = saque % 2;
		moeda = saque / 2;
		System.out.println("------Saque--------");
		System.out.println("Notas de 200: " +s1);
		System.out.println("Notas de 100: " +s2);
		System.out.println("Notas de 50: " +s3);
		System.out.println("Notas de 20: " +s4);
		System.out.println("Notas de 10: " +s5);
		System.out.println("Notas de 5: " +s6);
		System.out.println("Notas de 2: " +s7);
		System.out.println("Troco em moedas: " +t);	
	}
}