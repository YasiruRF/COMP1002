public class DSAListNode {
    private Object value;
    private DSAListNode next;
    private DSAListNode prev;

    public DSAListNode(Object inValue) {
        value = inValue;
        next = null;
        prev = null;
    }

    public Object getValue() {
        return value;
    }

    public DSAListNode getNext() {
        return next;
    }

    public DSAListNode getPrev() {
        return prev;
    }

    public void setNext(DSAListNode newNext) {
        next = newNext;
    }

    public void setPrev(DSAListNode newPrev) {
        prev = newPrev;
    }
}

