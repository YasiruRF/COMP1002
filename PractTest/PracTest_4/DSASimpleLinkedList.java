public class DSASimpleLinkedList {
    private DSAListNode head;

    public DSASimpleLinkedList() {
        head = null;
    }

    public void insertFirst(Object newValue) {
        DSAListNode newND = new DSAListNode(newValue);
        if (isEmpty()) {
            head = newND;
        } else {
            newND.setNext(head);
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
        } else {
            Object nodeValue = head.getValue();
            head = head.getNext();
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
            DSAListNode prevND = null;
            DSAListNode currND = head;
            while (currND.getNext() != null) {
                prevND = currND;
                currND = currND.getNext();
            }
            prevND.setNext(null);
            Object nodeValue = currND.getValue();
            return nodeValue;
        }
    }

}
