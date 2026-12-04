/**
 * Defines the common operation for sorting algorithms.
 *
 * @author Tudor
 */
public interface SortingAlgorithm {

    /**
     * Sorts the supplied array in ascending order.
     *
     * @param A the array to sort
     * @return the number of element comparisons performed
     */
    public long sort(int[] A);
}