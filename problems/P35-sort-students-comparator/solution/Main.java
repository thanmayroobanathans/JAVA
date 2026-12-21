import java.util.*;

class Student implements Comparable<Student> {
    final String name;
    final double cgpa;
    final int age;

    Student(String name, double cgpa, int age) { this.name = name; this.cgpa = cgpa; this.age = age; }

    public int compareTo(Student o) { return name.compareTo(o.name); }

    @Override
    public String toString() { return String.format("%s %.2f %d", name, cgpa, age); }
}

public class Main {
    static void print(String title, List<Student> list) {
        System.out.println(title);
        for (Student s : list) System.out.println(s);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        List<Student> list = new ArrayList<Student>();
        for (int i = 0; i < n; i++) list.add(new Student(sc.next(), sc.nextDouble(), sc.nextInt()));

        Collections.sort(list);
        print("By name:", list);

        Collections.sort(list, new Comparator<Student>() {
            public int compare(Student a, Student b) {
                int c = Double.compare(b.cgpa, a.cgpa);
                return c != 0 ? c : a.name.compareTo(b.name);
            }
        });
        print("By CGPA:", list);

        Collections.sort(list, (a, b) -> a.age != b.age ? Integer.compare(a.age, b.age) : a.name.compareTo(b.name));
        print("By age:", list);
    }
}
