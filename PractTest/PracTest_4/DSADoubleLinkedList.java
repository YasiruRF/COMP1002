public class DSADoubleLinkedList {
    private DSAListNode head;
    private DSAListNode tail;

    public DSADoubleLinkedList() {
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
            DSAListNode currND = head;
            while (currND.getNext() != tail) {
                currND = currND.getNext();
            }
            Object nodeValue = tail.getValue();
            currND.setNext(null);
            tail = currND;
            return nodeValue;
        }
    }
}