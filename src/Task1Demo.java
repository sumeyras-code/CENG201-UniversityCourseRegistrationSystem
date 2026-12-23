public class Task1Demo {
    public static void main(String[] args) {
        System.out.println("Task 1 - Student list");
        StudentList list = new StudentList();
        list.addStudent(new Student(1001, "Sümeyra Şanlı", "Computer Engineering", 3.25, 48));
        list.addStudent(new Student(1002, "Ece Saklıbahçe", "Computer Engineering", 3.85, 96));
        list.addStudent(new Student(1003, "Can Deren", "Mathematics", 2.95, 52));
        list.addStudent(new Student(1004, "Elif Yilar", "Physics", 3.60, 78));
        list.addStudent(new Student(1005, "Arda Kaplan", "Computer Engineering", 3.10, 60));

        System.out.println("Added " + list.size() + " students.");
        System.out.println("Remove 1003: " + list.removeStudent(1003));
        System.out.println("Find 1004: " + list.findStudent(1004));
        System.out.println("Final list (" + list.size() + ")");
        list.printList();
    }
}
//// Öğrenci listesini beş örnek kayıtla test ediyorum
// Bir öğrenciyi siler, başka bir öğrenciyi arar ve kalan listeyi yazdırmak için 

