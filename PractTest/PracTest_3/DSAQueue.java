public class DSAQueue {
    protected Object[] queue;
    protected int count;
    protected int maxSize;
    protected int front;
    protected int rear;

    // Default constructor
    public DSAQueue() {
        maxSize = 100;
        queue = new Object[maxSize];
        count = 0;
        front = 0;
        rear = -1;
    }

    // Alternative constructor
    public DSAQueue(int size) {
        maxSize = size;
        queue = new Object[maxSize];
        count = 0;
        front = 0;
        rear = -1;
    }

    // Check if queue is empty
    public boolean isEmpty() {
        if (count == 0) {
            return true;
        } else {
            return false;
        }
    }

    // Check if queue is full
    public boolean isFull() {
        if (count == maxSize) {
            return true;
        } else {
            return false;
        }
    }

    // Add element to rear of queue
    public void enqueue(Object value) {
        if (count == maxSize) {
            throw new RuntimeException("Queue is full - cannot enqueue");
        }
        rear++;
        queue[rear] = value;
        count++;
    }

    // Remove element from front of queue
    public Object dequeue() {
        if (count == 0) {
            throw new RuntimeException("Queue is empty - cannot dequeue");
        }

        Object frontValue = queue[front];

        // Shift all elements up by one position
        for (int i = 0; i < count - 1; i++) {
            queue[i] = queue[i + 1];
        }

        rear--;
        count--;
        queue[rear + 1] = null;

        return frontValue;
    }

    // Peek at front element
    public Object peek() {
        if (count == 0) {
            throw new RuntimeException("Queue is empty - cannot peek");
        }
        return queue[front];
    }

    // Get current count of elements
    public int getCount() {
        return count;
    }

    // Display queue contents
    public void displayQueue() {
        System.out.print("Queue: [");
        for (int i = 0; i < count; i++) {
            System.out.print(queue[i]);
            if (i < count - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }
}