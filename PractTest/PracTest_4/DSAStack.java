public class DSAStack {
    private DSALinkedList list;

    public DSAStack() {
        list = new DSALinkedList();
    }

    public boolean isEmpty() {
        return list.isEmpty();
    }

    public void push(Object value) {
        list.insertFirst(value); // Add to top of stack
    }

    public Object pop() {
        if (isEmpty()) {
            throw new RuntimeException("Stack is empty - cannot pop");
        }
        return list.removeFirst(); // Remove from top of stack
    }

    public Object top() {
        if (isEmpty()) {
            throw new RuntimeException("Stack is empty - cannot peek");
        }
        return list.peekFirst(); // Look at top of stack
    }

    public int getCount() {
        return list.getCount();
    }

    public void displayStack() {
        System.out.print("Stack: ");
        list.displayList();
    }
}