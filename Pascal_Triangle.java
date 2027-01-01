public class Pascal_Triangle {
    // function Defination
    public static int Fact(int x) {
        int xFact = 1;

        for(int i = 1; i <= x; i++){
            xFact *= i; 
        }
        return xFact;
    }
    public static void main(String[] args) {
        // Pascal Triangle
        /*
            1
           1  1
         1  2  1
       1  3   3  1
     1   4   6   4  1
   1   5   10   10   5  1         
        
        */

   int n = 6;

   // outer 
   for(int i = 0; i <= n; i++) {
    //inner(Space)
    for(int j = 1; j<= n-i; j++) {
        System.out.print(" ");
    }
    // inner(Star)
    for(int j = 0; j <= i; j++) {
        int iCj = Fact(i) / (Fact(j) * Fact(i-j));//Formula of combination 

        System.out.print(iCj+" ");
    }
    System.out.println();
       }
    }
}