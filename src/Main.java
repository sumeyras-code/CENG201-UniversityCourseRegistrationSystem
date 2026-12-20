public class Main {
    public static void main(String[] args) {
        Student student = new Student(1001, "Deniz Kaya", "Computer Engineering", 3.25, 48);
        StudentNode firstNode = new StudentNode(student);

        System.out.println("CENG 201 University Course Registration System");
        System.out.println(firstNode.data);
        System.out.println("Next node: " + firstNode.next);
    }
}
