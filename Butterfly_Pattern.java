public class Butterfly_Pattern {
    public static void main(String[] args) {
        //Butterfly Pattern
        /*
        *             *
        * *         * *
        * * *     * * *
        * * * * * * * *
        * * * * * * * * 
        * * *     * * *
        * *         * *
        *             *
         */

        // We break in Two Part

        // upper
       /* 

        *             *
        * *         * *
        * * *     * * *
        * * * * * * * *
       */

       // break in three part LHS(star) , Middle(space) and RHS(Star).
       
       //LHS(Star)
       int n = 4;
       for(int i = 1; i <= n; i++) {
        for(int j = 1; j <= i; j++) {
            System.out.print(" *");
        }

        // Middle(Space)
        for(int j = 1; j <= 2*(n-i); j++) {
            System.out.print("  ");
        }

        // RHS(Star)
        for(int j = 1; j <= i; j++) {
            System.out.print(" *");
           }
           System.out.print("\n");
       }
       // second part(opposit first part code)
       /*
        * * * * * * * * 
        * * *     * * *
        * *         * *
        *             *
        */
        // lower part

       //LHS(Star)
       for(int i = n; i >= 1; i--) {
        for(int j = i; j >= 1; j--) {
            System.out.print(" *");
        }

        // Middle(Space)
        for(int j = 2*(n-i); j >= 1; j--) {
            System.out.print("  ");
        }

        // RHS(Star)
        for(int j = i; j >= 1; j--) {
            System.out.print(" *");
           }
           System.out.print("\n");
       }
    }  
}
