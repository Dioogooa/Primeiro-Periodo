import java.util.Scanner;
public class L03Ex37 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
		double  valor = 1;
		for(int i = 1; i <= 20; i++) {
			valor *= 3;
			System.out.println("O termo "+i+" com valor -->"+valor);
		}
	}
}