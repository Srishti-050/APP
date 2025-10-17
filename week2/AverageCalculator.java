import java.util.Scanner;

class AverageCalculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int count = 0;
        double sum = 0;

        System.out.println("Enter numbers to calculate average (enter 0 to stop):");

        double number = input.nextDouble();

        while (number != 0) {
            sum += number;
            count++;
            number = input.nextDouble();
        }

        if (count > 0) {
            double average = sum / count;
            System.out.println("Average = " + average);
        } else {
            System.out.println("No numbers entered.");
        }

        input.close();
    }
}
