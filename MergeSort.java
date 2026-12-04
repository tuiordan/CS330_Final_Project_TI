/**
 * Sorts integer arrays using the merge sort algorithm.
 */
public class MergeSort implements SortingAlgorithm {

    private long comparisons;

    /**
     * Sorts the supplied array in ascending order in place.
     *
     * @param A the array to sort
     * @return the number of element comparisons performed
     */
    @Override
    public long sort(int[] A) {
        comparisons = 0;

        mergeSort(A, 0, A.length - 1);

        return comparisons;
    }

    /**
     * Recursively divides and sorts the supplied array.
     *
     * @param A the array to sort
     * @param left the starting index
     * @param right the ending index
     */
    private void mergeSort(int[] A, int left, int right) {
        if (left < right) {
            int mid = left + (right - left) / 2;

            // Recursively sort both halves of the array.
            mergeSort(A, left, mid);
            mergeSort(A, mid + 1, right);

            // Merge the two sorted halves.
            merge(A, left, mid, right);
        }
    }

    /**
     * Merges two sorted subarrays into one sorted array.
     *
     * @param A the original array
     * @param left the starting index
     * @param mid the midpoint index
     * @param right the ending index
     */
    private void merge(int[] A, int left, int mid, int right) {
        int[] L = new int[mid - left + 1];
        int[] R = new int[right - mid];

        // Copy elements into the temporary arrays.
        for (int i = 0; i < L.length; i++) {
            L[i] = A[left + i];
        }

        for (int j = 0; j < R.length; j++) {
            R[j] = A[mid + 1 + j];
        }

        int i = 0;
        int j = 0;
        int k = left;

        // Compare elements and merge them into the original array.
        while (i < L.length && j < R.length) {
            comparisons++;

            if (L[i] <= R[j]) {
                A[k] = L[i];
                i++;
            } else {
                A[k] = R[j];
                j++;
            }

            k++;
        }

        // Copy remaining elements from the left subarray.
        while (i < L.length) {
            A[k] = L[i];
            i++;
            k++;
        }

        // Copy remaining elements from the right subarray.
        while (j < R.length) {
            A[k] = R[j];
            j++;
            k++;
        }
    }
}