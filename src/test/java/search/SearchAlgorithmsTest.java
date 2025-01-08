package search;

/**
 * JUnit test suite for the SearchAlgorithms class.
 *
 * This suite tests the linearSearch and binarySearch methods
 * to ensure correct functionality.
 */
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class SearchAlgorithmsTest {

    /**
     * Tests for the linearSearch method.
     */
    @Test
    public void testLinearSearch_found() {
        int[] array = {10, 20, 30, 40, 50};
        int target = 30;
        assertEquals(2, SearchAlgorithms.linearSearch(array, target), "Target should be found at index 2");
    }

    @Test
    public void testLinearSearch_notFound() {
        int[] array = {10, 20, 30, 40, 50};
        int target = 60;
        assertEquals(-1, SearchAlgorithms.linearSearch(array, target), "Target should not be found");
    }

    @Test
    public void testLinearSearch_emptyArray() {
        int[] array = {};
        int target = 10;
        assertEquals(-1, SearchAlgorithms.linearSearch(array, target), "Empty array should always return -1");
    }

    /**
     * Tests for the binarySearch method.
     */
    @Test
    public void testBinarySearch_found() {
        String[] array = {"apple", "banana", "cherry", "date", "elderberry"};
        String target = "cherry";
        assertEquals(2, SearchAlgorithms.binarySearch(array, target), "Target should be found at index 2");
    }

    @Test
    public void testBinarySearch_notFound() {
        String[] array = {"apple", "banana", "cherry", "date", "elderberry"};
        String target = "fig";
        assertEquals(-1, SearchAlgorithms.binarySearch(array, target), "Target should not be found");
    }

    @Test
    public void testBinarySearch_emptyArray() {
        String[] array = {};
        String target = "apple";
        assertEquals(-1, SearchAlgorithms.binarySearch(array, target), "Empty array should always return -1");
    }

    @Test
    public void testBinarySearch_unsortedArray() {
        String[] array = {"banana", "apple", "date", "cherry", "elderberry"};
        String target = "cherry";
        assertEquals(-1, SearchAlgorithms.binarySearch(array, target), "Unsorted array should not yield correct results");
    }
}