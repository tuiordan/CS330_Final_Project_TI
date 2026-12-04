/**
 * Runs performance and comparison-count benchmarks for sorting algorithms.
 *
 * @author Tudor
 */
public class SortingBenchmark {

    /**
     * Runs the sorting benchmark for each requested array size.
     *
     * @param name the name of the sorting algorithm being benchmarked
     * @param sorter the sorting algorithm to execute
     * @param sizes the array sizes to test
     * @param trials the number of random trials for each array size
     */
    public static void run(String name, SortingAlgorithm sorter,
                           int[] sizes, int trials) {

        if (trials <= 0) {
            throw new IllegalArgumentException("Trials must be positive");
        }

        System.out.println("\nBenchmark: " + name);
        System.out.println("Basic operation: element comparisons");
        System.out.println("Time measured: wall-clock time (System.nanoTime)");

        System.out.printf(
                "%-7s %-12s %-14s %-12s %-17s %-12s %-12s %-13s%n",
                "n", "Sorted ops", "Random mean", "Reverse ops",
                "Interleaved ops", "Random min", "Random max",
                "Mean time ms");

        for (int n : sizes) {
            UniqueRandomGenerator generator =
                    new UniqueRandomGenerator(n);

            // Warm up the JVM before collecting timing measurements.
            for (int w = 0; w < 3; w++) {
                sorter.sort(generator.generate());
            }

            long totalComparisons = 0;
            long minComparisons = Long.MAX_VALUE;
            long maxComparisons = Long.MIN_VALUE;
            long totalNanoseconds = 0;

            // Run repeated tests on randomly generated arrays.
            for (int trial = 0; trial < trials; trial++) {
                int[] A = generator.generate();

                // Measure only the sorting operation, not array generation.
                long start = System.nanoTime();
                long comparisons = sorter.sort(A);
                long elapsed = System.nanoTime() - start;

                if (!isSorted(A)) {
                    throw new IllegalStateException(
                            "Sorting failed at n=" + n);
                }

                totalComparisons += comparisons;
                minComparisons = Math.min(minComparisons, comparisons);
                maxComparisons = Math.max(maxComparisons, comparisons);
                totalNanoseconds += elapsed;
            }

            // Create already sorted and reverse-sorted test arrays.
            int[] ascending = new int[n];
            int[] descending = new int[n];

            for (int i = 0; i < n; i++) {
                ascending[i] = i + 1;
                descending[i] = n - i;
            }

            long sortedComparisons = sorter.sort(ascending);
            long reverseComparisons = sorter.sort(descending);

            // Generate a worst-case input for merge sort.
            int[] interleaved = generateWorstCase(n);
            long interleavedComparisons = sorter.sort(interleaved);

            // Verify that all special test arrays are sorted.
            if (!isSorted(ascending) || !isSorted(descending)
                    || !isSorted(interleaved)) {
                throw new IllegalStateException(
                        "Sorting failed at n=" + n);
            }

            // Calculate the average comparison count and elapsed time.
            double meanComparisons =
                    (double) totalComparisons / trials;

            double meanTimeMs =
                    totalNanoseconds / (trials * 1_000_000.0);

            // Display the results for this array size.
            System.out.printf(
                    "%-7d %-12d %-14.2f %-12d %-17d %-12d %-12d %-13.3f%n",
                    n, sortedComparisons, meanComparisons,
                    reverseComparisons, interleavedComparisons,
                    minComparisons, maxComparisons, meanTimeMs);
        }
    }

    /**
     * Determines whether an array is sorted in ascending order.
     *
     * @param A the array to check
     * @return true if the array is sorted
     */
    private static boolean isSorted(int[] A) {
        for (int i = 1; i < A.length; i++) {
            if (A[i - 1] > A[i]) {
                return false;
            }
        }

        return true;
    }

    /**
     * Generates a worst-case input for merge sort.
     *
     * @param n the array size
     * @return the worst-case array
     */
    private static int[] generateWorstCase(int n) {
        int[] A = new int[n];

        generateWorstCase(A, 0, n - 1, 1, 1);

        return A;
    }

    /**
     * Recursively distributes alternating values between both halves.
     *
     * @param A the array to populate
     * @param left the starting index
     * @param right the ending index
     * @param start the starting value
     * @param step the difference between consecutive values
     */
    private static void generateWorstCase(int[] A, int left,
                                          int right, int start,
                                          int step) {
        if (left == right) {
            A[left] = start;
        } else if (left < right) {
            int mid = left + (right - left) / 2;

            // Distribute alternating values into both halves.
            generateWorstCase(A, left, mid, start, step * 2);

            generateWorstCase(A, mid + 1, right,
                    start + step, step * 2);
        }
    }
}