package search;

/**
 * Starter code for implementing linear and binary search algorithms.
 *
 * Students need to implement the following methods:
 * 1. linearSearch(int[] arr, int target)
 * 2. binarySearch(String[] arr, String target)
 *
 * The main method includes examples of how to test your implementations.
 */
public class SearchAlgorithms {

    /**
     * Performs a linear search on an integer array to find a target value.
     *
     * @param arr    the array of integers to search through
     * @param target the value to search for
     * @return the index of the target value if found, or -1 if not found
     */
    public static int linearSearch(int[] arr, int target) {
        // TODO: Implement the linear search algorithm
        return -1; // Placeholder return statement
    }

    /**
     * Performs a binary search on a sorted array of Strings to find a target value.
     *
     * @param arr    the sorted array of Strings to search through
     * @param target the String value to search for
     * @return the index of the target value if found, or -1 if not found
     */
    public static int binarySearch(String[] arr, String target) {
        // TODO: Implement the binary search algorithm
        return -1; // Placeholder return statement
    }

    /**
     * Main method to test the search algorithms.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
        // Example test for linear search
        int[] intArray = {1, 2, 3, 4, 5};
        int targetInt = 3;
        System.out.println("Linear Search: Target found at index " + linearSearch(intArray, targetInt));

        // Example test for binary search
        String[] stringArray = {"apple", "banana", "cherry", "date", "elderberry"};
        String targetString = "cherry";
        System.out.println("Binary Search: Target found at index " + binarySearch(stringArray, targetString));
    }
}
