import java.util.Scanner;

abstract class Employee {
    protected double baseSalary;
    protected int workHours;

    Employee(double baseSalary, int workHours) {
        this.baseSalary = baseSalary;
        this.workHours = workHours;
    }

    abstract double bonusPercentage();
    abstract String role();

    double calculateIncome() {
        return baseSalary + (baseSalary * bonusPercentage() / 100) * (workHours / 40.0);
    }

    void display() {
        System.out.printf("%s's final income: %.2f%n", role(), calculateIncome());
    }
}

class Developer extends Employee {
    Developer(double baseSalary, int workHours) { super(baseSalary, workHours); }
    double bonusPercentage() { return 20; }
    String role() { return "Developer"; }
}

class Designer extends Employee {
    Designer(double baseSalary, int workHours) { super(baseSalary, workHours); }
    double bonusPercentage() { return 15; }
    String role() { return "Designer"; }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Employee dev = new Developer(sc.nextDouble(), sc.nextInt());
        Employee des = new Designer(sc.nextDouble(), sc.nextInt());
        dev.display();
        des.display();
    }
}
