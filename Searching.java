import java.util.Scanner;

public class Searching {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        /*  Take an Array as input from thr user Search for
        a given number X and print the index number.
        */

        // input Searching nubmer
        System.out.print("Enter your Target number: ");
        int Target = sc.nextInt();

        // input Size of Arrays
        System.out.print("Enter your size of arrays: ");
        int size = sc.nextInt();

        int marks[] = new int[size];
        // input array
        for(int i = 0; i <size; i++) {
            marks[i] = sc.nextInt();
        }
           // Check Condition
        for(int i = 0; i <size; i++) {
            if(marks[i] == Target) {
                System.out.println("X founded index: " +i);

                sc.close();
            } 
        }
    }   
}
