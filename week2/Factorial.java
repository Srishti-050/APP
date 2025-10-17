import java.util.Scanner;

class Factorial {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        // Ask the user for a number
        System.out.print("Enter a non-negative integer: ");
        int number = input.nextInt();
        
        long factorial = 1; // Use long to handle large results

        // Check if number is 0 or positive
        if (number >= 0) {
            // Loop to multiply numbers from 1 to number
            for (int i = 1; i <= number; i++) {
                factorial = factorial * i;
            }
            
            System.out.println("Factorial of " + number + " = " + factorial);
        } else {
            System.out.println("Please enter a non-negative number!");
        }
        
        input.close();
    }
}
