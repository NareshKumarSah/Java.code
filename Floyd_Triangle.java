public class Floyd_Triangle {
    public static void main(String[] args) {
        // Floyd's Triangle.
        /*
        1
        2 3
        4 5 6
        7 8 9 10
        11 12 13 14 15
         */

        int num = 1; // starting number
        int n = 5;  

        // outer(1 to n)
        for(int i = 1; i <= n; i++) {
            //inner(1 to i)
             for(int j = 1; j <= i; j++) {
                System.out.print( " "+num);
                num++; // increse by 1
            }
            System.out.print("\n");
        }
    }
}
