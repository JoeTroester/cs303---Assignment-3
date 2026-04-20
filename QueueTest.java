// Driver class to test the Queue implementation

public class QueueTest {
    public static void main(String[] args) {

        Queue<Integer> queue = new Queue<>();

        // Push 10 integers
        for (int i = 1; i <= 10; i++) {
            queue.offer(i);
        }

        // Display queue elements using queue functions
        System.out.println("Queue elements:");
        int count = queue.size();
        for (int i = 0; i < count; i++) {
            System.out.print(queue.peek() + " ");
            queue.moveToRear();
        }

        System.out.println("\n\nMove front element to rear:");
        queue.moveToRear();

        count = queue.size();
        for (int i = 0; i < count; i++) {
            System.out.print(queue.peek() + " ");
            queue.moveToRear();
        }
    }
}