/**
 * DSAHeap - Max heap implementation using array representation
 * Higher priority values are considered higher priority
 */
public class DSAHeap {
    private DSAHeapEntry[] heap;
    private int count;
    private static final int DEFAULT_SIZE = 100;

    /**
     * Default constructor
     */
    public DSAHeap() {
        this(DEFAULT_SIZE);
    }

    /**
     * Constructor with specified capacity
     * 
     * @param size Maximum capacity of the heap
     */
    public DSAHeap(int size) {
        heap = new DSAHeapEntry[size];
        count = 0;
    }

    /**
     * Add a new entry to the heap
     * 
     * @param priority The priority value
     * @param value    The value/data to store
     */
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

    /**
     * Remove and return the highest priority entry (root)
     * 
     * @return The entry with highest priority
     */
    public DSAHeapEntry remove() {
        if (count == 0) {
            throw new IllegalStateException("Heap is empty");
        }

        // Store root to return
        DSAHeapEntry root = heap[0];

        // Move last element to root
        count--;
        heap[0] = heap[count];
        heap[count] = null; // Clear the last position

        // Trickle down to maintain heap property
        if (count > 0) {
            trickleDown(0);
        }

        return root;
    }

    /**
     * Display the heap contents
     */
    public void display() {
        System.out.println("\n=== Heap Contents ===");
        System.out.println("Count: " + count);
        for (int i = 0; i < count; i++) {
            System.out.println("Index " + i + ": " + heap[i]);
        }
        System.out.println("====================\n");
    }

    /**
     * Get the current count of elements in heap
     * 
     * @return Number of elements
     */
    public int getCount() {
        return count;
    }

    /**
     * Check if heap is empty
     * 
     * @return true if empty, false otherwise
     */
    public boolean isEmpty() {
        return count == 0;
    }

    /**
     * Trickle up operation - used after adding element at end
     * Follows iterative approach from lecture slides
     * 
     * @param curIdx Current index to trickle up from
     */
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

    /**
     * Trickle down operation - used after removing root
     * Follows iterative approach from lecture slides
     * 
     * @param curIdx Current index to trickle down from
     */
    private void trickleDown(int curIdx) {
        int lChildIdx = curIdx * 2 + 1;
        int rChildIdx = lChildIdx + 1;
        boolean keepGoing = true;

        // While has children AND need to keep going
        while (keepGoing && lChildIdx < count) {
            keepGoing = false;
            int largeIdx = lChildIdx; // Assume left child is larger

            // Check if right child exists and is larger than left
            if (rChildIdx < count) {
                if (heap[lChildIdx].getPriority() < heap[rChildIdx].getPriority()) {
                    largeIdx = rChildIdx;
                }
            }

            // If larger child has higher priority than current, swap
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

    /**
     * Get the heap array (for heapSort)
     * 
     * @return The internal heap array
     */
    protected DSAHeapEntry[] getHeapArray() {
        return heap;
    }

    /**
     * Set the count (for heapSort)
     * 
     * @param newCount The new count value
     */
    protected void setCount(int newCount) {
        this.count = newCount;
    }
}