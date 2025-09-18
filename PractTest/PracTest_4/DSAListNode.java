public class DSAListNode {
    private Object value;
    private DSAListNode next;
    private DSAListNode prev;

    public DSAListNode(Object value) {
        this.value = value;
        this.next = null;
        this.prev = null;
    }

    public Object getValue() {
        return value;
    }

    public void setValue(Object inValue) {
        this.value = inValue;
    }

    public DSAListNode getNext() {
        return next;
    }

    public void setNext(DSAListNode newNext) {
        this.next = newNext;
    }

    public DSAListNode getPrev() {
        return prev;
    }

    public void setPrev(DSAListNode newPrev) {
        this.prev = newPrev;
    }
}