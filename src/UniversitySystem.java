public class UniversitySystem {
    private final StudentList students = new StudentList();
    private final RegistrationQueue requests = new RegistrationQueue();
    private final DropStack drops = new DropStack();

    public void addStudent(Student student) {
        students.addStudent(student);
    }
    //Kuyruk FIFO olduğu için ilk gelen istek ilk işlenir.

    public void addRegistrationRequest(RegistrationRequest request) {
        requests.enqueue(request);
    }

    public void addDropRecord(DropRecord record) {
        if (record == null || students.findStudent(record.getStudentId()) == null) {
            throw new IllegalArgumentException("Drop record must reference an existing student.");
        }
        drops.push(record);
    }
//Kuyruk boşsa dequeue() sonucu null olur
//sıradaki isteğin nasıl alındığını ve öğrenci numarasının neden kontrol edildiğini belli eden kısım 
    public void processRegistrationRequest() {
        RegistrationRequest request = requests.dequeue();
        if (request == null) {
            System.out.println("No registration requests to process.");
            return;
        }

        Student student = students.findStudent(request.getStudentId());
        if (student == null) {
            System.out.println("Rejected request for unknown student " + request.getStudentId());
            return;
        }
        System.out.println("Processed: " + student.getName() + " / " + request.getCourseCode());
    }

    public void printState() {
        System.out.println("Students (" + students.size() + ")");
        students.printList();
        System.out.println("Waiting requests (" + requests.size() + ")");
        requests.printQueue();
        System.out.println("Drop history (latest first)");
        drops.printStack();
    }

    public void printStudentsByGpa() {
        System.out.println("Students by GPA (highest first)");
        for (Student student : GpaSorter.sortDescending(students.toArray())) {
            System.out.println(student);
        }
    }
}
