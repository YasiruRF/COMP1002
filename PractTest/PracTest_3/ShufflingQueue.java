public class ShufflingQueue extends DSAQueue {

    public ShufflingQueue() {
        super();
    }

    public ShufflingQueue(int size) {
        super(size);
    }

    // uses the inherited dequeue method from DSAQueue

    @Override
    public String toString() {
        return "ShufflingQueue with " + count + " elements";
    }
}