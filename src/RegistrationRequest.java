public class RegistrationRequest {
    private final int studentId;
    private final String courseCode;
    private final long requestTime;
//öğrencinin derse kayıt olma isteği 
    public RegistrationRequest(int studentId, String courseCode, long requestTime) {
        if (studentId <= 0 || courseCode == null || courseCode.isBlank()) {
            throw new IllegalArgumentException("A positive ID and course code are required.");
        }
        this.studentId = studentId;
        this.courseCode = courseCode;
        this.requestTime = requestTime;
    }
//, öğrenci numarası pozitif değilse veya ders kodu boşsa isteğin oluşturulamaz 
    public int getStudentId() {
        return studentId;
    }

    public String getCourseCode() {
        return courseCode;
    }

    public long getRequestTime() {
        return requestTime;
    }

    @Override
    public String toString() {
        return "Student " + studentId + ", course " + courseCode
                + ", requested at " + requestTime;
    }
}
//courseCode hangi derse başvurduğunu, requestTime ise isteğin ne zaman oluşturulduğunu saklıyor 

