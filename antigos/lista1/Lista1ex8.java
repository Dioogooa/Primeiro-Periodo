import java.util.Scanner;

public class Lista1ex8 {
	public static void main(String[] args) {
		Scanner d = new Scanner(System.in);
		//var 
		int dv, d1, d2, d3, s1, s2, cc1, cc2;
		//entrada de dados
		System.out.print("Digite o numero da conta corrente(xxx): ");
		cc1 = d.nextInt();
		//processamento
		cc2 = cc1;
		d1 = cc2 / 100;
		cc2 = cc2 % 100;
		d2 = cc2 / 10;
		d3 = cc2 % 10;
		s1 = cc1 + d1 + (d2*10) + (d3*100);
		d1 = s1 / 100;
		s1 = s1 % 100;
		d2 = s1 / 10;
		d3 = s1 % 10;
		s2 = (d1*1) + (d2*2) + (d3*3);
		dv = s2 % 10;
		System.out.println(+cc1+ "-" +dv);
	}
}	