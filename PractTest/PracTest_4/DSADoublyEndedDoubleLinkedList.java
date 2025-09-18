public class DSADoublyEndedDoubleLinkedList {
    private DSAListNode head;
    private DSAListNode tail;

    public DSADoublyEndedDoubleLinkedList() {
        head = null;
        tail = null;
    }

    public void insertFirst(Object newValue) {
        DSAListNode newND = new DSAListNode(newValue);
        if (isEmpty()) {
            head = newND;
            tail = newND;
        } else {
            newND.setNext(head);
            head.setPrev(newND);
            head = newND;
        }
    }

    public void insertLast(Object value) {
        DSAListNode newND = new DSAListNode(value);
        if (isEmpty()) {
            head = newND;
            tail = newND;
        } else {
            tail.setNext(newND);
            newND.setPrev(tail);
            tail = newND;
        }
    }

    public boolean isEmpty() {
        return head == null;
    }

    public Object peekFirst() throws Exception {
        if (isEmpty()) {
            throw new Exception("List empty");
        } else {
            return head.getValue();
        }
    }

    public Object peekLast() throws Exception {
        if (isEmpty()) {
            throw new Exception("List empty");
        } else {
            return tail.getValue();
        }
    }

    public Object removeFirst() throws Exception {
        if (isEmpty()) {
            throw new Exception("List is empty");
        } else if (head == tail) {
            // Single node case
            Object nodeValue = head.getValue();
            head = null;
            tail = null;
            return nodeValue;
        } else {
            Object nodeValue = head.getValue();
            head = head.getNext();
            head.setPrev(null);
            return nodeValue;
        }
    }

    public Object removeLast() throws Exception {
        if (isEmpty()) {
            throw new Exception("List empty");
        } else if (head == tail) {
            // Single node case
            Object nodeValue = head.getValue();
            head = null;
            tail = null;
            return nodeValue;
        } else {
            Object nodeValue = tail.getValue();
            tail = tail.getPrev();
            tail.setNext(null);
            return nodeValue;
        }
    }
}