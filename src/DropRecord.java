public class DropRecord {
    private final int studentId;
    private final String courseCode;
    private final long dropTime;

    public DropRecord(int studentId, String courseCode, long dropTime) {
        if (studentId <= 0 || courseCode == null || courseCode.isBlank()) {
            throw new IllegalArgumentException("A positive ID and course code are required.");
        }
        this.studentId = studentId;
        this.courseCode = courseCode;
        this.dropTime = dropTime;
    }

    public int getStudentId() {
        return studentId;
    }

    public String getCourseCode() {
        return courseCode;
    }

    public long getDropTime() {
        return dropTime;
    }

    @Override
    public String toString() {
        return "Student " + studentId + ", course " + courseCode
                + ", dropped at " + dropTime;
    }
}
// bir öğrencinin dersi bırakmasına ait tek kaydı temsil edior 
//- studentId: Dersi bırakan öğrencinin numarası.
//- courseCode: Bırakılan dersin kodu.
//- dropTime: Dersin bırakıldığı zaman.
// bir öğrenci dersi bıraktığında hangi bilgiler saklanır 
