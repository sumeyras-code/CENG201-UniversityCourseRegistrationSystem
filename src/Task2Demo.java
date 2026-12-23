public class Task2Demo {
    private static final long TEST_TIME = 1_800_000_000_000L;

    public static void main(String[] args) {
        System.out.println("Task 2 - Registration queue");
        RegistrationQueue queue = new RegistrationQueue();
        for (int i = 0; i < 8; i++) {
            queue.enqueue(new RegistrationRequest(1001 + i, "CENG201", TEST_TIME + i * 1_000));
        }
        System.out.println("Queued " + queue.size() + " requests.");
        for (int i = 0; i < 3; i++) {
            System.out.println("Dequeued: " + queue.dequeue());
        }
        System.out.println("Remaining queue (" + queue.size() + ")");
        queue.printQueue();
    }
}

//// Kuyruğa sekiz kayıt isteği ekler, ilk üçünü işliyor
// ve kalan beş isteği geliş sırasına göre gösteriyor 
