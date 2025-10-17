import java.util.Scanner;

public class FixedDeposit {
    String accountHolder;
    int accountNumber;
    double principal;
    double interestRate;
    int tenure; // in years

    public FixedDeposit(int accNum, String name, double principal, double rate, int tenure) {
        accountNumber = accNum;
        accountHolder = name;
        this.principal = principal;
        interestRate = rate;
        this.tenure = tenure;
    }

    public double calculateMaturityAmount() {
        return principal * Math.pow(1 + interestRate / 100, tenure);
    }

    public void displayDetails() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Principal: " + principal);
        System.out.println("Interest Rate: " + interestRate + "%");
        System.out.println("Tenure: " + tenure + " years");
        System.out.println("Maturity Amount: " + calculateMaturityAmount());
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Account Number: ");
        int accNum = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Account Holder Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Principal Amount: ");
        double principal = sc.nextDouble();
        System.out.print("Enter Interest Rate (%): ");
        double rate = sc.nextDouble();
        System.out.print("Enter Tenure (years): ");
        int tenure = sc.nextInt();

        FixedDeposit fd = new FixedDeposit(accNum, name, principal, rate, tenure);
        fd.displayDetails();

        sc.close();
    }
}
