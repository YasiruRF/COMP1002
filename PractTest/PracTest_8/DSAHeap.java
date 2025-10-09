public class DSAHeap {
    private DSAHeapEntry[] heap;
    private int count;
    private static final int DEFAULT_SIZE = 100;


    public DSAHeap() {
        this(DEFAULT_SIZE);
    }

    public DSAHeap(int size) {
        heap = new DSAHeapEntry[size];
        count = 0;
    }

    public void add(int priority, Object value) {
        if (count >= heap.length) {
            throw new IllegalStateException("Heap is full");
        }

        // Add new entry at the end
        DSAHeapEntry newEntry = new DSAHeapEntry(priority, value);
        heap[count] = newEntry;

        // Trickle up to maintain heap property
        trickleUp(count);
        count++;
    }

    public DSAHeapEntry remove() {
        if (count == 0) {
            throw new IllegalStateException("Heap is empty");
        }

        // Store root to return
        DSAHeapEntry root = heap[0];

        // Move last element to root
        count--;
        heap[0] = heap[count];
        heap[count] = null; 

        if (count > 0) {
            trickleDown(0);
        }

        return root;
    }

    public void display() {
        System.out.println("Heap Contents:");
        System.out.println("Count: " + count);
        for (int i = 0; i < count; i++) {
            System.out.println("Index " + i + ": " + heap[i]);
        }
    }

    public int getCount() {
        return count;
    }

    public boolean isEmpty() {
        return count == 0;
    }

    private void trickleUp(int curIdx) {
        int parentIdx = (curIdx - 1) / 2;

        // While not at root AND current > parent
        while (curIdx > 0 && heap[curIdx].getPriority() > heap[parentIdx].getPriority()) {
            // Swap current with parent
            DSAHeapEntry temp = heap[parentIdx];
            heap[parentIdx] = heap[curIdx];
            heap[curIdx] = temp;

            // Move up to parent's position
            curIdx = parentIdx;
            parentIdx = (curIdx - 1) / 2;
        }
    }


    private void trickleDown(int curIdx) {
        int lChildIdx = curIdx * 2 + 1;
        int rChildIdx = lChildIdx + 1;
        boolean keepGoing = true;

        while (keepGoing && lChildIdx < count) {
            keepGoing = false;
            int largeIdx = lChildIdx; // Assume left child is larger

            if (rChildIdx < count) {
                if (heap[lChildIdx].getPriority() < heap[rChildIdx].getPriority()) {
                    largeIdx = rChildIdx;
                }
            }

            if (heap[largeIdx].getPriority() > heap[curIdx].getPriority()) {
                DSAHeapEntry temp = heap[largeIdx];
                heap[largeIdx] = heap[curIdx];
                heap[curIdx] = temp;

                keepGoing = true;
                curIdx = largeIdx;
                lChildIdx = curIdx * 2 + 1;
                rChildIdx = lChildIdx + 1;
            }
        }
    }


    protected DSAHeapEntry[] getHeapArray() {
        return heap;
    }


    protected void setCount(int newCount) {
        this.count = newCount;
    }
}