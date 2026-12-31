 import java.util.Scanner;

 public class Permutation {
    // Permutation Formula
    /*
    n         n!
     P  =   -------
      r     (n - r)!
    
    */
      //Function defination

    public static int Factorial(int n , int r) { 

        int fact1 = 1;
        for(int i = 1; i <= n; i++) { // Factorial of n!
            fact1 *= i;
        }

        int fact2 = 1;
        for(int i = 1; i <= n-r; i++) { // Factorial of (n - r)! 
            fact2 *= i;
        }
        
        // Apply formula
        int Permutation = fact1 / fact2;
        return Permutation;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your Total number of objects: ");
        int n = sc.nextInt();

        System.out.print("Enter Number of object to be arranged: ");
        int r = sc.nextInt();

        System.out.println("Answer = "+Factorial(n,r));

        sc.close();
    }  
}
