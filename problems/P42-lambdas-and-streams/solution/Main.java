import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        List<Integer> nums = new ArrayList<Integer>();
        for (int i = 0; i < n; i++) nums.add(sc.nextInt());

        String evenSquares = nums.stream()
                .filter(x -> x % 2 == 0)
                .map(x -> String.valueOf((long) x * x))
                .collect(Collectors.joining(" "));
        long oddSum = nums.stream().filter(x -> x % 2 != 0).mapToLong(Integer::longValue).sum();
        int max = nums.stream().mapToInt(Integer::intValue).max().getAsInt();
        String desc = nums.stream().sorted(Comparator.reverseOrder()).map(String::valueOf).collect(Collectors.joining(" "));
        double avg = nums.stream().mapToInt(Integer::intValue).average().getAsDouble();
        long above = nums.stream().filter(x -> x > avg).count();

        System.out.println("Even squares: " + (evenSquares.isEmpty() ? "none" : evenSquares));
        System.out.println("Sum of odds: " + oddSum);
        System.out.println("Max: " + max);
        System.out.println("Sorted descending: " + desc);
        System.out.println("Count > average: " + above);
    }
}
