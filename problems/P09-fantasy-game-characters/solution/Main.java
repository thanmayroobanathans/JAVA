import java.util.Scanner;

abstract class GameCharacter {
    protected final int power;
    GameCharacter(int power) { this.power = power; }

    abstract String name();
    abstract int attack();
    abstract int defend();

    void play() {
        System.out.println(name() + " attacks with power " + attack());
        System.out.println(name() + " defends with power " + defend());
    }
}

class Warrior extends GameCharacter {
    Warrior(int strength) { super(strength); }
    String name() { return "Warrior"; }
    int attack() { return power * 3; }
    int defend() { return power * 2; }
}

class Wizard extends GameCharacter {
    Wizard(int magic) { super(magic); }
    String name() { return "Wizard"; }
    int attack() { return power * 2; }
    int defend() { return power; }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice = sc.nextInt();
        GameCharacter c;
        if (choice == 1) c = new Warrior(sc.nextInt());
        else if (choice == 2) c = new Wizard(sc.nextInt());
        else {
            System.out.println("Invalid choice");
            return;
        }
        c.play();
    }
}
