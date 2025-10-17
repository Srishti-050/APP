import java.util.Scanner;
public class Divisibilityby3 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number you want to check: ");
        int Number = sc.nextInt();
        if (Number%3 == 0)
            System.out.println("The number is divisible by 3");
        else
            System.out.println("The number is not divisible by 3");
        sc.close();
    }
}
