import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);
        try (PrintWriter pw = new PrintWriter(new FileWriter("notes.txt"))) {
            while (sc.hasNextLine()) pw.println(sc.nextLine());
        }

        int lines = 0, words = 0, longestNo = 0, longestLen = 0;
        long chars = 0;
        try (BufferedReader br = new BufferedReader(new FileReader("notes.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                lines++;
                chars += line.length();
                String t = line.trim();
                if (!t.isEmpty()) words += t.split("\\s+").length;
                if (line.length() > longestLen) {
                    longestLen = line.length();
                    longestNo = lines;
                }
            }
        }
        if (lines > 0 && longestNo == 0) longestNo = 1;
        System.out.println("Lines: " + lines);
        System.out.println("Words: " + words);
        System.out.println("Characters: " + chars);
        System.out.println("Longest line: " + longestNo + " (" + longestLen + ")");
    }
}
