public class Task4Demo {
    private static final long TEST_TIME = 1_800_000_000_000L;

    public static void main(String[] args) {
        System.out.println("Task 4 - Integrated registration system");
        UniversitySystem system = new UniversitySystem();
        for (Student student : sampleStudents()) {
            system.addStudent(student);
        }
        for (int i = 0; i < 5; i++) {
            system.addRegistrationRequest(
                    new RegistrationRequest(1001 + i, "CENG" + (201 + i), TEST_TIME + i * 1_000));
        }
        system.addDropRecord(new DropRecord(1009, "PHYS101", TEST_TIME + 5_000));
        system.addDropRecord(new DropRecord(1010, "MATH201", TEST_TIME + 6_000));
        System.out.println("Added 10 students, 5 requests, and 2 drop records.");
        for (int i = 0; i < 4; i++) {
            system.processRegistrationRequest();
        }
        System.out.println("Final system state");
        system.printState();
        system.printStudentsByGpa();
    }
//Birleşik sistemi 10 öğrenci, 5 kayıt isteği ve 2 ders bırakma kaydıyla test ediyoruz 
    private static Student[] sampleStudents() {
        return new Student[] {
            new Student(1001, "Deniz Kaya", "Computer Engineering", 3.25, 48),
            new Student(1002, "Ece Aydin", "Computer Engineering", 3.85, 96),
            new Student(1003, "Can Demir", "Mathematics", 2.95, 52),
            new Student(1004, "Elif Yilmaz", "Physics", 3.60, 78),
            new Student(1005, "Arda Aslan", "Computer Engineering", 3.10, 60),
            new Student(1006, "Selin Ak", "Mathematics", 3.85, 56),
            new Student(1007, "Bora Celik", "Physics", 2.70, 42),
            new Student(1008, "Leyla Kurt", "Computer Engineering", 3.45, 63),
            new Student(1009, "Mert Tas", "Mathematics", 3.95, 90),
            new Student(1010, "Ada Gunes", "Physics", 3.05, 72)
        };
    }
}
//Beş isteğin dördünü işliyoruz. Son durumda kuyrukta bir istek kalmalı
