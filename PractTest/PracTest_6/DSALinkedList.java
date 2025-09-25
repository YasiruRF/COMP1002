public class DSALinkedList {
    private DSAListNode head;
    private DSAListNode tail;
    private int count;

    public DSALinkedList() {
        head = null;
        tail = null;
        count = 0;
    }

    public boolean isEmpty() {
        return head == null;
    }

    public void insertFirst(Object newValue) {
        DSAListNode newNode = new DSAListNode(newValue);

        if (isEmpty()) {
            head = newNode;
            tail = newNode;
        } else {
            newNode.setNext(head);
            head.setPrev(newNode);
            head = newNode;
        }
        count++;
    }

    public void insertLast(Object newValue) {
        DSAListNode newNode = new DSAListNode(newValue);

        if (isEmpty()) {
            head = newNode;
            tail = newNode;
        } else {
            tail.setNext(newNode);
            newNode.setPrev(tail);
            tail = newNode;
        }
        count++;
    }

    public Object peekFirst() {
        if (isEmpty()) {
            throw new RuntimeException("List is empty - cannot peek first");
        }
        return head.getValue();
    }

    public Object peekLast() {
        if (isEmpty()) {
            throw new RuntimeException("List is empty - cannot peek last");
        }
        return tail.getValue();
    }

    public Object removeFirst() {
        if (isEmpty()) {
            throw new RuntimeException("List is empty - cannot remove first");
        }

        Object value = head.getValue();

        if (head == tail) { // Only one element
            head = null;
            tail = null;
        } else {
            head = head.getNext();
            head.setPrev(null);
        }
        count--;
        return value;
    }

    public Object removeLast() {
        if (isEmpty()) {
            throw new RuntimeException("List is empty - cannot remove last");
        }

        Object value = tail.getValue();

        if (head == tail) { // Only one element
            head = null;
            tail = null;
        } else {
            tail = tail.getPrev();
            tail.setNext(null);
        }
        count--;
        return value;
    }

    public int getCount() {
        return count;
    }

    public void displayList() {
        DSAListNode current = head;
        System.out.print("List: [");
        while (current != null) {
            System.out.print(current.getValue());
            if (current.getNext() != null) {
                System.out.print(", ");
            }
            current = current.getNext();
        }
        System.out.println("]");
    }

    // NEW METHODS FOR GRAPH OPERATIONS

    /**
     * Get element at specific index without removing it
     */
    public Object getAt(int index) {
        if (index < 0 || index >= count) {
            throw new IndexOutOfBoundsException("Index " + index + " out of bounds for list of size " + count);
        }

        DSAListNode current = head;
        for (int i = 0; i < index; i++) {
            current = current.getNext();
        }
        return current.getValue();
    }

    /**
     * Check if list contains a specific value
     */
    public boolean contains(Object value) {
        DSAListNode current = head;
        while (current != null) {
            if (current.getValue().equals(value)) {
                return true;
            }
            current = current.getNext();
        }
        return false;
    }

    /**
     * Remove specific value from list (first occurrence)
     */
    public boolean remove(Object value) {
        DSAListNode current = head;

        while (current != null) {
            if (current.getValue().equals(value)) {
                // Found the node to remove
                if (current == head && current == tail) {
                    // Only one element
                    head = null;
                    tail = null;
                } else if (current == head) {
                    // Remove first element
                    head = current.getNext();
                    head.setPrev(null);
                } else if (current == tail) {
                    // Remove last element
                    tail = current.getPrev();
                    tail.setNext(null);
                } else {
                    // Remove middle element
                    current.getPrev().setNext(current.getNext());
                    current.getNext().setPrev(current.getPrev());
                }
                count--;
                return true;
            }
            current = current.getNext();
        }
        return false; // Value not found
    }

    /**
     * Create a copy of this list (shallow copy)
     */
    public DSALinkedList copy() {
        DSALinkedList newList = new DSALinkedList();
        DSAListNode current = head;

        while (current != null) {
            newList.insertLast(current.getValue());
            current = current.getNext();
        }
        return newList;
    }

    /**
     * Convert list to array for easy iteration
     */
    public Object[] toArray() {
        Object[] array = new Object[count];
        DSAListNode current = head;
        int index = 0;

        while (current != null) {
            array[index] = current.getValue();
            current = current.getNext();
            index++;
        }
        return array;
    }

    /**
     * Insert element at specific position
     */
    public void insertAt(int index, Object value) {
        if (index < 0 || index > count) {
            throw new IndexOutOfBoundsException("Index " + index + " out of bounds for list of size " + count);
        }

        if (index == 0) {
            insertFirst(value);
        } else if (index == count) {
            insertLast(value);
        } else {
            DSAListNode newNode = new DSAListNode(value);
            DSAListNode current = head;

            for (int i = 0; i < index; i++) {
                current = current.getNext();
            }

            // Insert before current
            newNode.setNext(current);
            newNode.setPrev(current.getPrev());
            current.getPrev().setNext(newNode);
            current.setPrev(newNode);
            count++;
        }
    }
}