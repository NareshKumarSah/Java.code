public class Number_Pyrmid {
    public static void main(String[] args) {
        //Number Pyrmid
        /*
                1
              2  2
            3  3  3
          4  4  4  4
        5  5  5  5  5
         */

        int n = 5;

        // outer loop
        for(int i = 1; i <= n; i++){
            //Space  
            for(int j  =1; j <= n-i; j++){
                System.out.print(" ");
            }  
            //Star
            for(int j = 1; j <= i; j++){
                System.out.print(i + " ");
            }   
            System.out.print("\n");
            }

    }
    
}
