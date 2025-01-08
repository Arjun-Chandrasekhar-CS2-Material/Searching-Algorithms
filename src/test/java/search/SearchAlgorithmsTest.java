package search;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

/**
 * Unit test suite for the SearchAlgorithms class.
 */
public class SearchAlgorithmsTest {

    /**
     * Tests for the linearSearch method (int array).
     */
    @Test
    public void testLinearSearchInt_found() {
        int[] array = {10, 20, 30, 40, 50};
        int target = 30;
        assertEquals(2, SearchAlgorithms.linearSearch(array, target), "Target should be found at index 2");
    }

    @Test
    public void testLinearSearchInt_notFound() {
        int[] array = {10, 20, 30, 40, 50};
        int target = 60;
        assertEquals(-1, SearchAlgorithms.linearSearch(array, target), "Target should not be found");
    }

    @Test
    public void testLinearSearchInt_emptyArray() {
        int[] array = {};
        int target = 10;
        assertEquals(-1, SearchAlgorithms.linearSearch(array, target), "Empty array should always return -1");
    }

    /**
     * Tests for the linearSearch method (String array).
     */
    @Test
    public void testLinearSearchString_found() {
        String[] array = {"apple", "banana", "cherry", "date", "elderberry"};
        String target = "cherry";
        assertEquals(2, SearchAlgorithms.linearSearch(array, target), "Target should be found at index 2");
    }

    @Test
    public void testLinearSearchString_notFound() {
        String[] array = {"apple", "banana", "cherry", "date", "elderberry"};
        String target = "fig";
        assertEquals(-1, SearchAlgorithms.linearSearch(array, target), "Target should not be found");
    }

    @Test
    public void testLinearSearchString_emptyArray() {
        String[] array = {};
        String target = "apple";
        assertEquals(-1, SearchAlgorithms.linearSearch(array, target), "Empty array should always return -1");
    }

    /**
     * Tests for the binarySearch method (int array).
     */
    @Test
    public void testBinarySearchInt_found() {
        int[] array = {10, 20, 30, 40, 50};
        int target = 40;
        assertEquals(3, SearchAlgorithms.binarySearch(array, target), "Target should be found at index 3");
    }

    @Test
    public void testBinarySearchInt_notFound() {
        int[] array = {10, 20, 30, 40, 50};
        int target = 25;
        assertEquals(-1, SearchAlgorithms.binarySearch(array, target), "Target should not be found");
    }

    @Test
    public void testBinarySearchInt_emptyArray() {
        int[] array = {};
        int target = 10;
        assertEquals(-1, SearchAlgorithms.binarySearch(array, target), "Empty array should always return -1");
    }

    @Test
    public void testBinarySearchInt_unsortedArray() {
        int[] array = {50, 10, 20, 30, 40};
        int target = 30;
        assertThrows(ArrayNotSortedException.class, () -> SearchAlgorithms.binarySearch(array, target), "Unsorted array should throw ArrayNotSortedException");
    }

    /**
     * Tests for the binarySearch method (String array).
     */
    @Test
    public void testBinarySearchString_found() {
        String[] array = {"apple", "banana", "cherry", "date", "elderberry"};
        String target = "banana";
        assertEquals(1, SearchAlgorithms.binarySearch(array, target), "Target should be found at index 1");
    }

    @Test
    public void testBinarySearchString_notFound() {
        String[] array = {"apple", "banana", "cherry", "date", "elderberry"};
        String target = "fig";
        assertEquals(-1, SearchAlgorithms.binarySearch(array, target), "Target should not be found");
    }

    @Test
    public void testBinarySearchString_emptyArray() {
        String[] array = {};
        String target = "apple";
        assertEquals(-1, SearchAlgorithms.binarySearch(array, target), "Empty array should always return -1");
    }

    @Test
    public void testBinarySearchString_unsortedArray() {
        String[] array = {"date", "banana", "cherry", "apple", "elderberry"};
        String target = "cherry";
        assertThrows(ArrayNotSortedException.class, () -> SearchAlgorithms.binarySearch(array, target), "Unsorted array should throw ArrayNotSortedException");
    }
}
