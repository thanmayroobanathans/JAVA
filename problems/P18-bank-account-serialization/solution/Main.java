import java.io.*;
import java.util.Scanner;

class BankAccount implements Serializable {
    private static final long serialVersionUID = 1L;
    private double balance;

    BankAccount(double balance) { this.balance = balance; }

    void deposit(double amount) { balance += amount; }

    boolean withdraw(double amount) {
        if (amount > balance) return false;
        balance -= amount;
        return true;
    }

    double getBalance() { return balance; }
}

public class Main {
    public static void main(String[] args) throws IOException, ClassNotFoundException {
        Scanner sc = new Scanner(System.in);
        BankAccount acc = new BankAccount(sc.nextDouble());
        acc.deposit(sc.nextDouble());
        if (!acc.withdraw(sc.nextDouble())) System.out.println("Insufficient funds");

        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream("bankAccount.ser"))) {
            out.writeObject(acc);
        }

        BankAccount loaded;
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream("bankAccount.ser"))) {
            loaded = (BankAccount) in.readObject();
        }
        System.out.printf("Final Balance: %.2f%n", loaded.getBalance());
    }
}
