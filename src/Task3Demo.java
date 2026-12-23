public class Task3Demo {
    private static final long TEST_TIME = 1_800_000_000_000L;

    public static void main(String[] args) {
        System.out.println("Task 3 - Course drop stack");
        DropStack stack = new DropStack();
        for (int i = 0; i < 5; i++) {
            stack.push(new DropRecord(1001 + i, "MATH201", TEST_TIME + i * 1_000));
        }
        System.out.println("Pushed 5 drop records.");
        System.out.println("Peek: " + stack.peek());
        for (int i = 0; i < 2; i++) {
            System.out.println("Popped: " + stack.pop());
        }
        System.out.println("Remaining stack (latest first)");
        stack.printStack();
    }
}
//// Yığına beş ders bırakma kaydı eklemek için 
// Son kaydı silmeden gösterir, ardından en yeni iki kaydı çıkarmak için 

