import java.util.Scanner;

public class Ex8 {
	public static void main(String[] args) {
			Scanner d = new Scanner(System.in);
			//Variavel
			int c,d1,r,d2,d3,inv, s;
			int s2, dv;
			//Dados
			System.out.print("Qual o número da conta? ");
			c = d.nextInt();
			d1 = c/100;
			r = c%100;
			d2 = r/10;
			d3 = r%10;
			inv = d3*100 +d2*10 + d1;
			s = c + inv;
			d1 = s/100;
			r = s%100;
			d2 = r/10;
			d3 = r%10;
			s2 = d1*1 + d2*2 + d3*3;
			dv = s2%10;
			//Saida
			System.out.print(c + "-" + dv);
	}
}
			