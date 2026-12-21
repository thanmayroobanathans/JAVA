import java.util.Scanner;

class Customer {
    private static int count = 0;
    private final int id;
    private final String name, city;
    private final double balance;

    Customer(String name) { this(name, "Unknown"); }
    Customer(String name, String city) { this(name, city, 0); }
    Customer(String name, String city, double balance) {
        this.id = ++count;
        this.name = name;
        this.city = city;
        this.balance = balance;
    }

    static int getCount() { return count; }

    @Override
    public String toString() {
        return String.format("#%d %s from %s balance %.2f", id, name, city, balance);
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine().trim());
        for (int i = 0; i < n; i++) {
            String[] f = sc.nextLine().split(",");
            Customer c;
            if (f.length == 1) c = new Customer(f[0].trim());
            else if (f.length == 2) c = new Customer(f[0].trim(), f[1].trim());
            else c = new Customer(f[0].trim(), f[1].trim(), Double.parseDouble(f[2].trim()));
            System.out.println(c);
        }
        System.out.println("Total customers: " + Customer.getCount());
    }
}
