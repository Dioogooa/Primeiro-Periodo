public class L03Ex27 {
    public static void main(String [] args) {
        int d1, d2, d3 ,d4, sobra, palindromo;
        for (int i=1000; i <= 9999; i++) {
            d1 = i / 1000;
            sobra = i % 1000;
            d2 = sobra / 100;
            sobra = sobra % 100;
            d3 = sobra / 10;
            d4 = sobra % 10;
            if (d1 == d4 && d2 == d3){
                palindromo = i;
                System.out.print(palindromo+ " -- ");
            }
        }
    }    
}
