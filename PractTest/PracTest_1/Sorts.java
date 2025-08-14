import java.lang.reflect.Array;

/** 
** Software Technology 152
** Class to hold various static sort methods.
*/
class Sorts
{
    // bubble sort
    public static void bubbleSort(int[] A)
    {
      int n = Array.getLength(A);

      for (int i = 0; i < n - 1; i++)
      {
        boolean swap = false;
        for (int j = 0; j < n - 1 - i; j++)
        {
          if (A[j] > A[j + 1])
         {
            int temp = A[j];
            A[j] = A[j + 1];
            A[j + 1] = temp;
            swap = true;
          }
        }

        if (!swap)
          i = n -1;
      }
    }
    //bubbleSort()

    // selection sort
    public static void selectionSort(int[] A)
    {
      int n = Array.getLength(A);
      for (int i = 0; i < n - 1; i++)
      {
        int minIdx = i;
        boolean swap = false;
        for (int j = i + 1; j < n; j++)
        {
          if (A[j] < A[minIdx])
          {
            minIdx = j;
          }
        }

        if (minIdx != i) 
        {
          int temp = A[minIdx];
          A[minIdx] = A[i];
          A[i] = temp;
          swap = true;
        }
        i++;
      }
    }// selectionSort()

    // insertion sort
    public static void insertionSort(int[] A) 
    {
      int n = Array.getLength(A); 
      for (int i = 1; i < n; i++) 
      {
        int j = i; 
        while ((j > 0) && (A[j - 1] > A[j])) 
        {
          int temp = A[j];
          A[j] = A[j - 1];
          A[j - 1] = temp;
          j = j - 1;
        }
      }
    } // insertionSort()


    // mergeSort - front-end for kick-starting the recursive algorithm
    public static void mergeSort(int[] A)
    {
    }//mergeSort()
    private static void mergeSortRecurse(int[] A, int leftIdx, int rightIdx)
    {
    }//mergeSortRecurse()
    private static void merge(int[] A, int leftIdx, int midIdx, int rightIdx)
    {
    }//merge()


    // quickSort - front-end for kick-starting the recursive algorithm
    public static void quickSort(int[] A)
    {
    }//quickSort()
    private static void quickSortRecurse(int[] A, int leftIdx, int rightIdx)
    {
    }//quickSortRecurse()
    private static int doPartitioning(int[] A, int leftIdx, int rightIdx, int pivotIdx)
    {
		return 0;	// TEMP - Replace this when you implement QuickSort
    }//doPartitioning


}//end Sorts calss
