import java.io.*;
import java.util.*;

public class Main {
    static final Set<String> POSITIVE = new HashSet<String>(Arrays.asList("happy", "good", "excellent", "positive"));
    static final Set<String> NEGATIVE = new HashSet<String>(Arrays.asList("sad", "bad", "terrible", "negative"));

    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);
        String sentence = sc.hasNextLine() ? sc.nextLine() : "";
        try (PrintWriter pw = new PrintWriter(new FileWriter("input.txt"))) {
            pw.println(sentence);
        }

        String text;
        try (BufferedReader br = new BufferedReader(new FileReader("input.txt"))) {
            text = br.readLine();
        }
        if (text == null) text = "";

        int pos = 0, neg = 0;
        for (String w : text.toLowerCase().split("[^a-z]+")) {
            if (POSITIVE.contains(w)) pos++;
            else if (NEGATIVE.contains(w)) neg++;
        }
        String result = pos > neg ? "Positive" : neg > pos ? "Negative" : "Neutral";

        try (PrintWriter pw = new PrintWriter(new FileWriter("output.txt"))) {
            pw.println(result);
        }
        System.out.println("Sentiment: " + result);
    }
}
