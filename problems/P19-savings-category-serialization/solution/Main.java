import java.io.*;
import java.util.Scanner;

class SavingsData implements Serializable {
    private static final long serialVersionUID = 1L;
    private final double salary;
    private final double savings;

    SavingsData(double salary, double savings) {
        this.salary = salary;
        this.savings = savings;
    }

    String category() {
        if (salary <= 0) return "Invalid input";
        double pct = savings / salary * 100;
        if (pct >= 20) return "High savings";
        if (pct >= 10) return "Good savings";
        if (pct >= 1) return "Poor savings";
        return "Invalid input";
    }
}

public class Main {
    public static void main(String[] args) throws IOException, ClassNotFoundException {
        Scanner sc = new Scanner(System.in);
        SavingsData data = new SavingsData(sc.nextDouble(), sc.nextDouble());
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream("savings.ser"))) {
            out.writeObject(data);
        }
        SavingsData loaded;
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream("savings.ser"))) {
            loaded = (SavingsData) in.readObject();
        }
        System.out.println(loaded.category());
    }
}
