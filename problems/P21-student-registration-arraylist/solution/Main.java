import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine().trim());
        List<String> students = new ArrayList<String>();
        for (int i = 0; i < n; i++) students.add(sc.nextLine().trim());

        int q = Integer.parseInt(sc.nextLine().trim());
        for (int k = 0; k < q; k++) {
            int i = Integer.parseInt(sc.nextLine().trim());
            if (i >= 0 && i < students.size())
                System.out.println("Student at index " + i + ": " + students.get(i));
            else
                System.out.println("Invalid index: " + i);
        }
    }
}
