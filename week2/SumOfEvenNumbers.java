import java.util.Scanner;

class SumOfEvenNumbers {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = input.nextInt();

        int i = 1;
        int sum = 0;

        do {
            if (i % 2 == 0) {
                sum += i;
            }
            i++;
        } while (i <= number);

        System.out.println("Sum of even numbers from 1 to " + number + " = " + sum);

        input.close();
    }
}
