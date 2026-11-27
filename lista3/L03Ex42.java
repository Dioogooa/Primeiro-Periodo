import java.util.Scanner;
public class L03Ex42 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
		int s;
		for(s = 1000; s >= 1; s = s - 3) {
			if (s == 1000) {
				System.out.println("Valor de S -->"+s);
			} 
			else {
				System.out.println("Valor de S -3 -->"+s);
			}
		}
	}
}