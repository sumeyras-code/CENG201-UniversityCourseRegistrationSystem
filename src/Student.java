import java.util.Locale;

public class Student {
    private final int studentId;
    private final String name;
    private final String department;
    private final double gpa;
    private final int completedCredits;

    public Student(int studentId, String name, String department,
                   double gpa, int completedCredits) {
        if (studentId <= 0) {
            throw new IllegalArgumentException("Student ID must be positive.");
        }
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Student name cannot be blank.");
        }
        if (department == null || department.isBlank()) {
            throw new IllegalArgumentException("Department cannot be blank.");
        }
        if (!Double.isFinite(gpa) || gpa < 0.0 || gpa > 4.0) {
            throw new IllegalArgumentException("GPA must be between 0.0 and 4.0.");
        }
        if (completedCredits < 0) {
            throw new IllegalArgumentException("Completed credits cannot be negative.");
        }

        this.studentId = studentId;
        this.name = name;
        this.department = department;
        this.gpa = gpa;
        this.completedCredits = completedCredits;
    }

    public int getStudentId() {
        return studentId;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public double getGpa() {
        return gpa;
    }

    public int getCompletedCredits() {
        return completedCredits;
    }

    @Override
    public String toString() {
        return String.format(Locale.ROOT,
                "ID: %d, Name: %s, Department: %s, GPA: %.2f, Credits: %d",
                studentId, name, department, gpa, completedCredits);
    }
}

