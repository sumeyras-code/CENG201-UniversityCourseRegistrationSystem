public class StudentList {
    private StudentNode head;
    private StudentNode tail;
    private int size;
//// Öğrencileri eklenme sırasına göre tutan tek yönlü bağlı liste.
//addStudent()

    public void addStudent(Student student) {
        if (student == null) {
            throw new IllegalArgumentException("Student cannot be null.");
        }
        if (findStudent(student.getStudentId()) != null) {
            throw new IllegalArgumentException("Student ID already exists.");
        }

        StudentNode node = new StudentNode(student);
        if (tail == null) {
            head = node;
        } else {
            tail.next = node;
        }
        tail = node;
        size++;
    }
//removeStudent() Ortadaki bir düğüm silinirse önceki düğüm, silinen düğümün sonrasına bağlanıyor
    public boolean removeStudent(int id) {
        StudentNode previous = null;
        StudentNode current = head;

        while (current != null && current.data.getStudentId() != id) {
            previous = current;
            current = current.next;
        }
        if (current == null) {
            return false;
        }

        if (previous == null) {
            head = current.next;
        } else {
            previous.next = current.next;
            //silinen öğrenciyi atlayarak listenin geri kalanına bağlantıyı koruyor
        }
        if (current == tail) {
            tail = previous;
        }
        size--;
        return true;
    }
//findStudent() Arama head’den başlayıp düğümleri sırayla geziyor
    public Student findStudent(int id) {
        for (StudentNode current = head; current != null; current = current.next) {
            if (current.data.getStudentId() == id) {
                return current.data;
            }
        }
        return null;
    }

    public void printList() {
        if (head == null) {
            System.out.println("(empty student list)");
        }
        for (StudentNode current = head; current != null; current = current.next) {
            System.out.println(current.data);
        }
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return head == null;
    }

    public Student[] toArray() {
        Student[] students = new Student[size];
        int index = 0;
        for (StudentNode current = head; current != null; current = current.next) {
            students[index++] = current.data;
        }
        return students;
    }
}
