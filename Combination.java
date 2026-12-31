import java.util.Scanner;

public class Combination {
        // Combination Formula
        /*
        n            n!
         C  =      -------
           r      r!(n - r)!   
        
        */
    public static int Factorial(int n , int r) {
        int fact1 = 1;
        for(int i = 1; i <= n; i++) { // Factorial of n!
            fact1 *= i;
        }

        int fact2 = 1;
        for(int i = 1; i <= r; i++) {  // Fctorial of r!
            fact2 *= i;
        }

        int fact3 = 1;
        for(int i = 1; i <= n-r; i++) { // Factorial of (n-r)!
            fact3 *= i;
        }

        int Combination = fact1 / (fact2 * fact3);
        return Combination;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your Total number of object: ");
        int n = sc.nextInt();

        System.out.print("Enter a Number of object to be selected: ");
        int r = sc.nextInt();

        // Function call
        System.out.println("Answer = "+Factorial(n,r));
        
        sc.close();
    }
}
    


