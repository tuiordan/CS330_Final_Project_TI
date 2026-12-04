
import java.util.Random;
import java.util.Scanner;

/**
 * Generates arrays containing unique random integers.
 *
 * <p>Each generated value is in the range from {@code 1} through
 * {@code 4 * n}, inclusive.</p>
 */
public class UniqueRandomGenerator {

    private final int n;
    private final Random random = new Random();

    /**
     * Creates a generator after reading the array size from standard input.
     */
    public UniqueRandomGenerator() {
        this(readN());
    }

    /**
     * Creates a generator for arrays of the specified size.
     *
     * @param n the number of unique random integers to generate
     * @throws IllegalArgumentException if {@code n} is not positive or if
     *                                  {@code 4 * n} would overflow
     */
    public UniqueRandomGenerator(int n) {
        if (n <= 0 || n > Integer.MAX_VALUE / 4) {
            throw new IllegalArgumentException("Invalid n");
        }

        this.n = n;
    }

    /**
     * Reads a positive array size from standard input.
     *
     * @return the array size entered by the user
     */
    private static int readN() {
        Scanner scnr = new Scanner(System.in);

        System.out.print("Input a positive integer: ");
        return scnr.nextInt();
    }

    /**
     * Generates a new array of unique random integers.
     *
     * @return an array containing {@code n} unique values from {@code 1} through
     *         {@code 4 * n}, inclusive
     */
    public int[] generate() {
        int[] A = new int[n];
        int count = 0;

        // Continue generating values until the array contains n unique values.
        while (count < n) {
            int num = random.nextInt(4 * n) + 1;
            int j = 0;

            // Search the values already stored to reject duplicate candidates.
            while (j < count && A[j] != num) {
                j++;
            }

            // Store the candidate only when it was not found in the array.
            if (j == count) {
                A[count] = num;
                count++;
            }
        }

        return A;
    }
}
