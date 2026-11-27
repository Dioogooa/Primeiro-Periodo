import java.util.Scanner;

public class Lista1ex9 {
	public static void main(String[] args) {
		Scanner digo = new Scanner(System.in);
		int s, seg, d, hr, min, sbt;
		System.out.println("++++++++++++++++++");
		System.out.println("CONTADOR DE SEGUNDOS");
		System.out.print("\nDigete os segundos: ");
		s = digo.nextInt();
		seg = s;
		d = s / 86400;
		sbt = d % 86400;
		hr = (s / 3600) + sbt;
		sbt = hr % 3600;
		min = (s / 60) + sbt;
		sbt = min % 60;
		s = min % 60;
		System.out.println("Em " +seg+ " segundos voce tera: "+sbt );
		System.out.println(+d+ " Dias");
		System.out.println(+hr+ " Horas ");
		System.out.println(+min+ " Minutos ");
		System.out.println(+s+ " Segundos ");
	}
}