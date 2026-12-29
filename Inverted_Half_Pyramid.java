public class Inverted_Half_Pyramid {
    public static void main(String[] args) {
        // Inverted Half Pyramid
        /* 
        * * * * *
        * * * *
        * * * 
        * *
        * 
        */

        int n = 5;
        //outer
        for(int i = n; i >= 1; i--) {
            //inner
            for(int j = 1; j <= i; j++) {
                System.out.print(" *");
            }
            System.out.print("\n");
        }
    }    
}
