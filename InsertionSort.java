
/**
 * Sorts integer arrays using the insertion sort algorithm.
 */
public class InsertionSort implements SortingAlgorithm {

    /**
     * Sorts the supplied array in ascending order in place.
     *
     * <p>The comparison count includes each comparison made while locating the
     * insertion position for an element, including the comparison that stops
     * the search when the correct position is found.</p>
     *
     * @param A the array to sort
     * @return the number of element comparisons performed
     */
    @Override
    public long sort(int[] A) {
        long comparisons = 0;

        // Grow the sorted prefix by inserting one element at a time.
        for (int i = 1; i < A.length; i++) {
            int key = A[i];
            int j = i - 1;

            // Shift larger elements right until the key can be inserted.
            while (j >= 0) {
                comparisons++;

                if (A[j] <= key) {
                    break;
                }

                A[j + 1] = A[j];
                j--;
            }

            A[j + 1] = key;
        }

        return comparisons;
    }
}
