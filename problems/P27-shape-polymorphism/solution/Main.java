import java.util.*;

abstract class Shape {
    abstract double area();
    abstract String name();
}

class Circle extends Shape {
    private final double r;
    Circle(double r) { this.r = r; }
    double area() { return Math.PI * r * r; }
    String name() { return "Circle"; }
}

class Rectangle extends Shape {
    private final double w, h;
    Rectangle(double w, double h) { this.w = w; this.h = h; }
    double area() { return w * h; }
    String name() { return "Rectangle"; }
}

class Triangle extends Shape {
    private final double a, b, c;
    Triangle(double a, double b, double c) { this.a = a; this.b = b; this.c = c; }
    double area() {
        double s = (a + b + c) / 2;
        return Math.sqrt(s * (s - a) * (s - b) * (s - c));
    }
    String name() { return "Triangle"; }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        List<Shape> shapes = new ArrayList<Shape>();
        for (int i = 0; i < n; i++) {
            String kind = sc.next();
            if (kind.equals("circle")) shapes.add(new Circle(sc.nextDouble()));
            else if (kind.equals("rectangle")) shapes.add(new Rectangle(sc.nextDouble(), sc.nextDouble()));
            else shapes.add(new Triangle(sc.nextDouble(), sc.nextDouble(), sc.nextDouble()));
        }
        double total = 0;
        Shape largest = null;
        for (Shape s : shapes) {
            System.out.printf("%s area: %.2f%n", s.name(), s.area());
            total += s.area();
            if (largest == null || s.area() > largest.area()) largest = s;
        }
        System.out.printf("Total area: %.2f%n", total);
        System.out.println("Largest: " + largest.name());
    }
}
