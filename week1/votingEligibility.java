import java.util.Scanner;
public class votingEligibility {
    public static void main(String [] args){
        Scanner sc = new Scanner (System.in);
        System.out.println("Enter Your Legal age");
        int Age = sc.nextInt();
        if (Age >= 18)
            System.out.println("You are eligible to vote");
        else
            System.out.println("No,You are not eligible to vote");
        sc.close();
    }
}


