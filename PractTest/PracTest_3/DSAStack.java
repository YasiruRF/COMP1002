public class DSAStack {
    private Object[] stack;
    private int count;
    private int maxSize;

    // Default constructor
    public DSAStack() {
        maxSize = 100; // Default size
        stack = new Object[maxSize];
        count = 0;
    }

    // Alternative constructor
    public DSAStack(int size) {
        maxSize = size;
        stack = new Object[maxSize];
        count = 0;
    }

    // Check if stack is empty
    public boolean isEmpty() {
        if (count == 0) {
            return true;
        } else {
            return false;
        }
    }

    // Check if stack is full
    public boolean isFull() {
        if (count == maxSize) {
            return true;
        } else {
            return false;
        }
    }

    // Push element onto stack
    public void push(Object value) {
        if (isFull()) {
            throw new RuntimeException("Stack is full - cannot push");
        }
        stack[count] = value;
        count++;
    }

    // Pop element from stack
    public Object pop() {
        if (isEmpty()) {
            throw new RuntimeException("Stack is empty - cannot pop");
        }
        count--;
        Object topValue = stack[count];
        stack[count] = null; // Help garbage collection
        return topValue;
    }

    // Peek at top element
    public Object top() {
        if (isEmpty()) {
            throw new RuntimeException("Stack is empty - cannot peek");
        }
        return stack[count - 1];
    }

    // Get current count of elements
    public int getCount() {
        return count;
    }

    // Display stack contents
    public void displayStack() {
        System.out.print("Stack: [");
        for (int i = 0; i < count; i++) {
            System.out.print(stack[i]);
            if (i < count - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }
}