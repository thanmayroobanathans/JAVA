import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        try (PrintWriter pw = new PrintWriter(new FileWriter("prices.txt"))) {
            for (int i = 0; i < n; i++) pw.println(sc.nextDouble());
        }

        List<Double> taxed = new ArrayList<Double>();
        try (BufferedReader br = new BufferedReader(new FileReader("prices.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (!line.trim().isEmpty()) taxed.add(Double.parseDouble(line.trim()) * 1.10);
            }
        }

        StringBuilder sb = new StringBuilder();
        try (PrintWriter pw = new PrintWriter(new FileWriter("tax.txt"))) {
            for (int i = 0; i < taxed.size(); i++) {
                String s = String.format("%.2f", taxed.get(i));
                pw.println(s);
                if (i > 0) sb.append(' ');
                sb.append(s);
            }
        }
        System.out.println(sb);
    }
}
