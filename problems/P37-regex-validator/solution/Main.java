import java.util.*;
import java.util.regex.*;

public class Main {
    static final Pattern REG = Pattern.compile("\\d{2}[A-Z]{3}\\d{4}");
    static final Pattern PHONE = Pattern.compile("[6-9]\\d{9}");
    static final Pattern EMAIL = Pattern.compile("[A-Za-z0-9._-]+@[A-Za-z0-9-]+(\\.[A-Za-z]{2,})+");

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine().trim());
        for (int i = 0; i < n; i++) {
            String s = sc.nextLine().trim();
            String type;
            if (REG.matcher(s).matches()) type = "VIT reg no";
            else if (PHONE.matcher(s).matches()) type = "phone";
            else if (EMAIL.matcher(s).matches()) type = "email";
            else type = "invalid";
            System.out.println(s + " -> " + type);
        }
    }
}
