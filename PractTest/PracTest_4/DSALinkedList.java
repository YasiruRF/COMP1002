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
}