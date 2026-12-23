public class RegistrationQueue {
    private static class Node {
        private final RegistrationRequest request;
        private Node next;

        private Node(RegistrationRequest request) {
            this.request = request;
        }
    }
//FIFO algosu
    private Node front;
    private Node rear;
    private int size;
//enqueue
//front ve rear : front sıradaki ilk isteği, rear ise son eklenen isteği gösteriyor 
    public void enqueue(RegistrationRequest request) {
        if (request == null) {
            throw new IllegalArgumentException("Request cannot be null.");
        }
        Node node = new Node(request);
        if (rear == null) {
            front = node;
        } else {
            rear.next = node;
        }
        rear = node;
        size++;
    }
//dequeue
    public RegistrationRequest dequeue() {
        if (front == null) {
            return null;
        }
        RegistrationRequest request = front.request;
        front = front.next;
        if (front == null) {
            rear = null;
        }
        size--;
        return request;
    }

    public int size() {
        return size;
    }

    public void printQueue() {
        if (front == null) {
            System.out.println("(empty registration queue)");
        }
        for (Node current = front; current != null; current = current.next) {
            System.out.println(current.request);
        }
    }
}
