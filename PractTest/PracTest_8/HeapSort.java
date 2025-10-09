public class HeapSort {

    public static void heapSort(DSAHeapEntry[] array, int numItems) {

        heapify(array, numItems);
        for (int ii = numItems - 1; ii >= 1; ii--) {
            swap(array, 0, ii);
            trickleDown(array, 0, ii);
        }
    }

    private static void heapify(DSAHeapEntry[] array, int numItems) {
        for (int ii = (numItems / 2) - 1; ii >= 0; ii--) {
            // Put iith element in correct place in heap
            trickleDown(array, ii, numItems);
        }
    }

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

    private static void swap(DSAHeapEntry[] array, int idx1, int idx2) {
        DSAHeapEntry temp = array[idx1];
        array[idx1] = array[idx2];
        array[idx2] = temp;
    }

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