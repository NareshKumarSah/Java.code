public class zero_one_Trinagle {
    public static void main(String[] args) {
        // 0 - 1 Triangle
        /*
        1
        0 1
        1 0 1
        0 1 0 1
        1 0 1 0 1
         */

        int n = 5;

        // outer(1 to n)
        for(int i = 1; i <= n; i++) {
            //inner(1 to i)
            for(int j = 1; j <= i; j++) {
                // condition = index (i+j) == even equal , print '1' else '0'
                if((i+j) % 2 == 0) {
                    System.out.print(" 1");
                } else {
                    System.out.print(" 0");
                }
            }
            System.out.print("\n");
        }
    }   
}
