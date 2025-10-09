/**
 * HeapSort - Implements heap sort algorithm
 * Follows the pseudocode from lecture slides
 */
public class HeapSort {

    /**
     * In-place heapSort implementation
     * @param array Array of DSAHeapEntry objects to sort
     * @param numItems Number of items in the array
     */
    public static void heapSort(DSAHeapEntry[] array, int numItems) {
        // First, heapify the array
        heapify(array, numItems);
        
        // Extract elements one by one from heap
        for (int ii = numItems - 1; ii >= 1; ii--) {
            // Move current root to end (sorted portion)
            swap(array, 0, ii);
            
            // Trickle down the new root in reduced heap
            trickleDown(array, 0, ii);
        }
    }

    /**
     * Heapify - Convert array into a max heap
     * @param array Array to heapify
     * @param numItems Number of items in array
     */
    private static void heapify(DSAHeapEntry[] array, int numItems) {
        // Start at last non-leaf node and go backwards
        // Last non-leaf is at (numItems/2) - 1
        for (int ii = (numItems / 2) - 1; ii >= 0; ii--) {
            // Put iith element in correct place in heap
            trickleDown(array, ii, numItems);
        }
    }

    /**
     * Trickle down for heap sort (adapted from DSAHeap)
     * @param array The array being sorted
     * @param curIdx Current index to trickle down from
     * @param numItems Number of items in current heap portion
     */
    private static void trickleDown(DSAHeapEntry[] array, int curIdx, int numItems) {
        int lChildIdx = curIdx * 2 + 1;
        int rChildIdx = lChildIdx + 1;
        boolean keepGoing = true;
        
        while (keepGoing && lChildIdx < numItems) {
            keepGoing = false;
            int largeIdx = lChildIdx;
            
            // Find largest child
            if (rChildIdx < numItems) {
                if (array[lChildIdx].getPriority() < array[rChildIdx].getPriority()) {
                    largeIdx = rChildIdx;
                }
            }
            
            // Swap if child is larger than parent
            if (array[largeIdx].getPriority() > array[curIdx].getPriority()) {
                swap(array, largeIdx, curIdx);
                keepGoing = true;
                curIdx = largeIdx;
                lChildIdx = curIdx * 2 + 1;
                rChildIdx = lChildIdx + 1;
            }
        }
    }

    /**
     * Swap two elements in array
     * @param array The array
     * @param idx1 First index
     * @param idx2 Second index
     */
    private static void swap(DSAHeapEntry[] array, int idx1, int idx2) {
        DSAHeapEntry temp = array[idx1];
        array[idx1] = array[idx2];
        array[idx2] = temp;
    }

    /**
     * Simple heap sort using DSAHeap class (not in-place)
     * Useful for understanding the concept
     * @param array Array to sort
     * @param numItems Number of items
     * @return New sorted array
     */
    public static DSAHeapEntry[] simpleHeapSort(DSAHeapEntry[] array, int numItems) {
        DSAHeap heap = new DSAHeap(numItems);
        
        // Add all elements to heap - O(N log N)
        for (int i = 0; i < numItems; i++) {
            heap.add(array[i].getPriority(), array[i].getValue());
        }
        
        // Remove all elements from heap in reverse order - O(N log N)
        DSAHeapEntry[] sorted = new DSAHeapEntry[numItems];
        for (int i = numItems - 1; i >= 0; i--) {
            sorted[i] = heap.remove();
        }
        
        return sorted;
    }
}