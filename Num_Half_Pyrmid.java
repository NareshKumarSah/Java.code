public class Num_Half_Pyrmid {
    public static void main(String[] args) {
        // Half Pyrmid with Number

        /*
        1
        1 2
        1 2 3
        1 2 3 4
        1 2 3 4 5
         */

        int n = 5;

        //outer
        for(int i = 1; i <= n; i++) {
            //inner
            for(int j = 1; j <= i; j++) {
                System.out.print(j);
            }
            System.out.print("\n");
        }
    } 
}
