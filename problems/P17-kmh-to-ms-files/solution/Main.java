import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);
        double kmh = sc.nextDouble();
        Path data = Paths.get("data.txt");
        Files.write(data, String.valueOf(kmh).getBytes(StandardCharsets.UTF_8));

        double read = Double.parseDouble(new String(Files.readAllBytes(data), StandardCharsets.UTF_8).trim());
        double ms = read * 1000 / 3600;
        String out = String.format("%.2f", ms);
        Files.write(Paths.get("converted.txt"), out.getBytes(StandardCharsets.UTF_8));
        System.out.println("Converted speed: " + out + " m/s");
    }
}
