// Base class
class Employee {
    protected double baseSalary;

    public Employee(double baseSalary) {
        this.baseSalary = baseSalary;
    }

    public double calculateSalary() {
        return baseSalary;
    }
}

// Manager class overrides calculateSalary()
class Manager extends Employee {
    private double bonus;

    public Manager(double baseSalary, double bonus) {
        super(baseSalary);
        this.bonus = bonus;
    }

    @Override
    public double calculateSalary() {
        return baseSalary + bonus;
    }
}

// Developer class overrides calculateSalary()
class Developer extends Employee {
    private double overtimePay;

    public Developer(double baseSalary, double overtimePay) {
        super(baseSalary);
        this.overtimePay = overtimePay;
    }

    @Override
    public double calculateSalary() {
        return baseSalary + overtimePay;
    }
}

// Main class
public class EmployeeSalaryCalculation {
    public static void main(String[] args) {
        Employee manager = new Manager(50000, 10000);
        Employee developer = new Developer(40000, 5000);

        System.out.println("Manager's Total Salary: " + manager.calculateSalary());
        System.out.println("Developer's Total Salary: " + developer.calculateSalary());
    }
}
