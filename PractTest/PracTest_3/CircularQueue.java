public class CircularQueue extends DSAQueue {

    // Default constructor
    public CircularQueue() {
        super();
    }

    // Alternative constructor
    public CircularQueue(int size) {
        super(size);
    }

    // Enqueue for circular behavior
    @Override
    public void enqueue(Object value) {
        if (count == maxSize) {
            throw new RuntimeException("Queue is full - cannot enqueue");
        }
        rear = (rear + 1) % maxSize; // Wrap around using modulo
        queue[rear] = value;
        count++;
    }

    // Dequeue for circular behavior
    @Override
    public Object dequeue() {
        if (count == 0) {
            throw new RuntimeException("Queue is empty - cannot dequeue");
        }

        Object frontValue = queue[front];
        queue[front] = null;
        front = (front + 1) % maxSize;
        count--;

        return frontValue;
    }

    // Peek for circular behavior
    @Override
    public Object peek() {
        if (count == 0) {
            throw new RuntimeException("Queue is empty - cannot peek");
        }
        return queue[front];
    }

    // DisplayQueue to handle circular nature
    @Override
    public void displayQueue() {
        System.out.print("Circular Queue: [");
        if (count != 0) {
            int current = front;
            for (int i = 0; i < count; i++) {
                System.out.print(queue[current]);
                if (i < count - 1) {
                    System.out.print(", ");
                }
                current = (current + 1) % maxSize;
            }
        }
        System.out.println("]");
    }

    @Override
    public String toString() {
        return "CircularQueue with " + count + " elements";
    }
}