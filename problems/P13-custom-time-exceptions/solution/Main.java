import java.util.Scanner;

class InvalidHourException extends Exception {
    InvalidHourException(String msg) { super(msg); }
}

class InvalidMinuteException extends Exception {
    InvalidMinuteException(String msg) { super(msg); }
}

class InvalidSecondException extends Exception {
    InvalidSecondException(String msg) { super(msg); }
}

public class Main {
    static void validate(int h, int m, int s)
            throws InvalidHourException, InvalidMinuteException, InvalidSecondException {
        if (h < 0 || h > 23) throw new InvalidHourException("Invalid Hour");
        if (m < 0 || m > 59) throw new InvalidMinuteException("Invalid Minute");
        if (s < 0 || s > 59) throw new InvalidSecondException("Invalid Second");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int h = sc.nextInt(), m = sc.nextInt(), s = sc.nextInt();
        try {
            validate(h, m, s);
            System.out.println("Correct Time - " + h + ":" + m + ":" + s);
        } catch (InvalidHourException | InvalidMinuteException | InvalidSecondException e) {
            System.out.println(e.getMessage());
        }
    }
}
