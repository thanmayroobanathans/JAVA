import java.util.Scanner;

interface AcademicRecord {
    void displayRecordInfo();
}

class RecordHolder<T extends AcademicRecord> {
    private final T record;

    RecordHolder(T record) { this.record = record; }

    T getRecord() { return record; }

    void displayRecordInfo() { record.displayRecordInfo(); }
}

class GradeRecord implements AcademicRecord {
    private final String studentName;
    private final Double grade;

    GradeRecord(String studentName, Double grade) {
        this.studentName = studentName;
        this.grade = grade;
    }

    String getStudentName() { return studentName; }

    public void displayRecordInfo() {
        System.out.println("Grade for " + studentName + ": " + grade);
    }
}

class EnrollmentRecord implements AcademicRecord {
    private final String courseName;
    private final Integer studentId;

    EnrollmentRecord(String courseName, Integer studentId) {
        this.courseName = courseName;
        this.studentId = studentId;
    }

    public void displayRecordInfo() {
        System.out.println("Student " + studentId + " is enrolled in " + courseName);
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String name = sc.nextLine().trim();
        double grade = Double.parseDouble(sc.nextLine().trim());
        String course = sc.nextLine().trim();
        int id = Integer.parseInt(sc.nextLine().trim());

        RecordHolder<GradeRecord> gradeHolder = new RecordHolder<GradeRecord>(new GradeRecord(name, grade));
        RecordHolder<EnrollmentRecord> enrollHolder =
                new RecordHolder<EnrollmentRecord>(new EnrollmentRecord(course, id));

        gradeHolder.displayRecordInfo();
        enrollHolder.displayRecordInfo();

        GradeRecord g = gradeHolder.getRecord();   // no cast needed
        System.out.println("Holder returned a GradeRecord for " + g.getStudentName());
    }
}
