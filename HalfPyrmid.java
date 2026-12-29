public class HalfPyrmid {
    public static void main(String[] args) {
        //Half Pyrmid
        /*
        *
        * *
        * * *
        * * * *
        * * * * *
         */
        int n = 5;

        for(int i = 1; i <= n; i++) {
            for(int j = 1; j <= i; j++) {
                System.out.print(" *");
            }
            System.out.print("/n");
        }
    }
}