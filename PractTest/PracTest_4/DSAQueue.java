//taken from the DSAQueue class from practest 3

public class DSAQueue {
    private DSALinkedList list;

    public DSAQueue() {
        list = new DSALinkedList();
    }

    public boolean isEmpty() {
        return list.isEmpty();
    }

    public void enqueue(Object value) {
        list.insertLast(value); // Add to rear of queue
    }

    public Object dequeue() {
        if (isEmpty()) {
            throw new RuntimeException("Queue is empty - cannot dequeue");
        }
        return list.removeFirst(); // Remove from front of queue
    }

    public Object peek() {
        if (isEmpty()) {
            throw new RuntimeException("Queue is empty - cannot peek");
        }
        return list.peekFirst(); // Look at front of queue
    }

    public int getCount() {
        return list.getCount();
    }

    public void displayQueue() {
        System.out.print("Queue: ");
        list.displayList();
    }
}