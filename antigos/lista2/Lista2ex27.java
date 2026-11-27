import java.util.Scanner;
public class Lista2ex27 {
	public static void main(String[] args) {
		Scanner d = new Scanner(System.in);
		float salarioMin = 1420, valorhrsT, valorDp, horasExtra, valorHrExtra = 0, salarioBruto, salarioLiquido, salarioFinal;
		float salarioMes, imposto = 0;
		int horasT, horasE, dp, grat;
		System.out.println("======================");
		System.out.println("CALCULADORA DE SALARIO");
		System.out.print("Informe a quantidade de horas trabalhadas: ");
		horasT = d.nextInt();
		System.out.print("Infome a quantidade de dependes: ");
		dp = d.nextInt();
		System.out.print("Informe a quantidade de horas extras: ");
		horasE = d.nextInt();
		valorhrsT = salarioMin / 5;
		salarioMes = horasT * valorhrsT;
		valorDp = dp * 32;
		valorHrExtra =  valorhrsT + (valorhrsT * 50/100);
		horasExtra = valorHrExtra * horasE;
		salarioBruto = salarioMes + valorDp + horasExtra;
		if (salarioBruto >= 5000) {
			imposto = salarioBruto * 20/100;
		} else
			if (salarioBruto >= 2000 && salarioBruto < 5000) {
				imposto = salarioBruto * 10/100;
			}
		salarioLiquido = salarioBruto - imposto;
		if (salarioLiquido <= 3500) {
			grat = 100;
		} else {
			grat = 50;
		}
		salarioFinal = salarioLiquido + grat;
		System.out.printf("\nSalario:R$ %.2f ",salarioFinal);
	}
}