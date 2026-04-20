public class Queue<T> {
    // Node class
    private static class Node<T> {
        T data;
        Node<T> next;

        Node(T data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node<T> front;
    private Node<T> rear;
    private int size;

    public Queue() {
        front = rear = null;
        size = 0;
    }

    // Adds element to rear
    public void offer(T value) {
        Node<T> newNode = new Node<>(value);
        if (empty()) {
            front = rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }
        size++;
    }

    // Removes element from front
    public T poll() {
        if (empty()) {
            return null;
        }
        T value = front.data;
        front = front.next;
        size--;
        if (front == null) {
            rear = null;
        }
        return value;
    }

    // Returns front element
    public T peek() {
        return empty() ? null : front.data;
    }

    public int size() {
        return size;
    }

    public boolean empty() {
        return size == 0;
    }

    // Moves front element to the rear using only queue operations
    public void moveToRear() {
        if (size <= 1) return;
        T frontValue = poll();
        offer(frontValue);
    }
}