public class DropStack {
    private static class Node {
        private final DropRecord record;
        private Node next;

        private Node(DropRecord record) {
            this.record = record;
        }
    }
//top methodu
    private Node top;
//push methodu 
    public void push(DropRecord record) {
        if (record == null) {
            throw new IllegalArgumentException("Drop record cannot be null.");
        }
        Node node = new Node(record);
        //“Bu bağlantıyı kurmazsam, yeni kaydı tepeye koyduğumda önceki kayıtlara nasıl ulaşırım?”
        node.next = top;
        top = node;
    }
//pop methodu 
    public DropRecord pop() {
        if (top == null) {
            return null;
        }
        DropRecord record = top.record;
        top = top.next;
        return record;
    }
//peek methodu 
    public DropRecord peek() {
        if (top == null) {
            return null;
        }
        return top.record;
    }

    public void printStack() {
        if (top == null) {
            System.out.println("(empty drop stack)");
        }
        for (Node current = top; current != null; current = current.next) {
            System.out.println(current.record);
        }
    }
}
