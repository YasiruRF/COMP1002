public class DSADoublyLinkedList {
    private DSAListNode head;

    public DSADoublyLinkedList() {
        head = null;
    }

    public void insertFirst(Object newValue) {
        DSAListNode newND = new DSAListNode(newValue);
        if (isEmpty()) {
            head = newND;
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
        } else {
            DSAListNode currND = head;
            while (currND.getNext() != null) {
                currND = currND.getNext();
            }
            currND.setNext(newND);
            newND.setPrev(currND);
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
            DSAListNode currND = head;
            while (currND.getNext() != null) {
                currND = currND.getNext();
            }
            return currND.getValue();
        }
    }

    public Object removeFirst() throws Exception {
        if (isEmpty()) {
            throw new Exception("List is empty");
        } else if (head.getNext() == null) {
            // Single node case
            Object nodeValue = head.getValue();
            head = null;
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
        } else if (head.getNext() == null) {
            Object nodeValue = head.getValue();
            head = null;
            return nodeValue;
        } else {
            DSAListNode currND = head;
            while (currND.getNext() != null) {
                currND = currND.getNext();
            }
            Object nodeValue = currND.getValue();
            currND.getPrev().setNext(null);
            return nodeValue;
        }
    }
}
