import java.util.Scanner;

public class Lista1ex13 {
	public static void main(String[] args){
		Scanner digo = new Scanner(System.in);
		float m, metro, dc, cm, mm;
		System.out.print("Digete a sua altura: ");	
		m = digo.nextFloat();
		metro = m;
		dc = m * 10;
		cm = m * 100;
		mm = m * 1000;
		System.out.println("A altura: " + metro + "m convetida para outros metragens fica: ");
		System.out.println(+dc+ "dc ");
		System.out.println(+cm+ "cm ");
		System.out.println(+mm+ "mm ");
	}
}
		