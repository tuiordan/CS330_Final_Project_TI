import java.util.Arrays;

/**
 * Runs the program that generates and sorts random arrays.
 *
 * @author Tudor
 */
public class Main {

    /**
     * Generates a random array, sorts it using both sorting algorithms,
     * displays the results and runs the performance benchmarks.
     *
     * @param args command-line arguments, which are not used
     */
    public static void main(String[] args) {

        // Create the generator and both sorting algorithms.
        UniqueRandomGenerator generator = new UniqueRandomGenerator();
        InsertionSort insertionSorter = new InsertionSort();
        MergeSort mergeSorter = new MergeSort();

        // Generate the original array.
        int[] A = generator.generate();

        System.out.println("Original array:");
        System.out.println(Arrays.toString(A));

        // Create copies of the original array for both algorithms.
        int[] insertionArray = Arrays.copyOf(A, A.length);
        int[] mergeArray = Arrays.copyOf(A, A.length);

        // Sort the first array using insertion sort.
        long insertionComparisons = insertionSorter.sort(insertionArray);

        System.out.println("\nInsertion Sort:");
        System.out.println(Arrays.toString(insertionArray));
        System.out.println("Number of comparisons: " + insertionComparisons);

        // Sort the second array using merge sort.
        long mergeComparisons = mergeSorter.sort(mergeArray);

        System.out.println("\nMerge Sort:");
        System.out.println(Arrays.toString(mergeArray));
        System.out.println("Number of comparisons: " + mergeComparisons);

        // Array sizes to test.
        int[] sizes = {250, 500, 1000, 2000, 4000};

        // Run 15 trials for each array size using insertion sort.
        SortingBenchmark.run(
                "Insertion Sort",
                insertionSorter,
                sizes,
                15
        );

        // Run 15 trials for each array size using merge sort.
        SortingBenchmark.run(
                "Merge Sort",
                mergeSorter,
                sizes,
                15
        );
    }
}