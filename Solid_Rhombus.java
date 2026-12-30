public class Solid_Rhombus {
    public static void main(String[] args) {
        // Solid Rhombus
        /*
                * * * *
              * * * *
            * * * *
          * * * *
        * * * *
         */

        int n = 5;

         //outer
         for(int i = 1; i <= 5; i++) {
            // space
            for(int j = 1; j <= n-i; j++) {
                System.out.print(" ");
            }
            // Stars
            for(int j = 1; j <= 4; j++) {
                System.out.print(" *");
            }
            System.out.print("\n");
         }
    } 
}
