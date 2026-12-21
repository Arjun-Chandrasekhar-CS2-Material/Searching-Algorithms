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
        assertAll(
                () -> assertEquals(0, SearchAlgorithms.linearSearch(array, 10)),
                () -> assertEquals(1, SearchAlgorithms.linearSearch(array, 20)),
                () -> assertEquals(2, SearchAlgorithms.linearSearch(array, 30)),
                () -> assertEquals(3, SearchAlgorithms.linearSearch(array, 40)),
                () -> assertEquals(4, SearchAlgorithms.linearSearch(array, 50))
        );
    }

    @Test
    public void testLinearSearchInt_notFound() {
        int[] array = {10, 20, 30, 40, 50};
        assertAll(
                () -> assertEquals(-1, SearchAlgorithms.linearSearch(array, 5), "Value below the array should not be found"),
                () -> assertEquals(-1, SearchAlgorithms.linearSearch(array, 25), "Value between elements should not be found"),
                () -> assertEquals(-1, SearchAlgorithms.linearSearch(array, 60), "Value above the array should not be found")
        );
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
        assertAll(
                () -> assertEquals(0, SearchAlgorithms.linearSearch(array, "apple")),
                () -> assertEquals(1, SearchAlgorithms.linearSearch(array, "banana")),
                () -> assertEquals(2, SearchAlgorithms.linearSearch(array, "cherry")),
                () -> assertEquals(3, SearchAlgorithms.linearSearch(array, "date")),
                () -> assertEquals(4, SearchAlgorithms.linearSearch(array, "elderberry"))
        );
    }

    @Test
    public void testLinearSearchString_notFound() {
        String[] array = {"apple", "banana", "cherry", "date", "elderberry"};
        assertAll(
                () -> assertEquals(-1, SearchAlgorithms.linearSearch(array, "aardvark"), "Value before the array should not be found"),
                () -> assertEquals(-1, SearchAlgorithms.linearSearch(array, "coconut"), "Value between elements should not be found"),
                () -> assertEquals(-1, SearchAlgorithms.linearSearch(array, "fig"), "Value after the array should not be found"),
                () -> assertEquals(-1, SearchAlgorithms.linearSearch(array, "Apple"), "String search should be case-sensitive")
        );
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
        assertAll(
                () -> assertEquals(0, SearchAlgorithms.binarySearch(array, 10)),
                () -> assertEquals(1, SearchAlgorithms.binarySearch(array, 20)),
                () -> assertEquals(2, SearchAlgorithms.binarySearch(array, 30)),
                () -> assertEquals(3, SearchAlgorithms.binarySearch(array, 40)),
                () -> assertEquals(4, SearchAlgorithms.binarySearch(array, 50))
        );
    }

    @Test
    public void testBinarySearchInt_notFound() {
        int[] array = {10, 20, 30, 40, 50};
        assertAll(
                () -> assertEquals(-1, SearchAlgorithms.binarySearch(array, 5), "Value below the array should not be found"),
                () -> assertEquals(-1, SearchAlgorithms.binarySearch(array, 25), "Value between elements should not be found"),
                () -> assertEquals(-1, SearchAlgorithms.binarySearch(array, 35), "Second gap value should not be found"),
                () -> assertEquals(-1, SearchAlgorithms.binarySearch(array, 60), "Value above the array should not be found")
        );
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
        assertAll(
                () -> assertEquals(0, SearchAlgorithms.binarySearch(array, "apple")),
                () -> assertEquals(1, SearchAlgorithms.binarySearch(array, "banana")),
                () -> assertEquals(2, SearchAlgorithms.binarySearch(array, "cherry")),
                () -> assertEquals(3, SearchAlgorithms.binarySearch(array, "date")),
                () -> assertEquals(4, SearchAlgorithms.binarySearch(array, "elderberry"))
        );
    }

    @Test
    public void testBinarySearchString_notFound() {
        String[] array = {"apple", "banana", "cherry", "date", "elderberry"};
        assertAll(
                () -> assertEquals(-1, SearchAlgorithms.binarySearch(array, "aardvark"), "Value before the array should not be found"),
                () -> assertEquals(-1, SearchAlgorithms.binarySearch(array, "coconut"), "Value between elements should not be found"),
                () -> assertEquals(-1, SearchAlgorithms.binarySearch(array, "fig"), "Value after the array should not be found"),
                () -> assertEquals(-1, SearchAlgorithms.binarySearch(array, "Apple"), "String search should be case-sensitive")
        );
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

    @Test
    public void testLinearSearchInt_firstDuplicate() {
        int[] array = {10, 20, 20, 30};

        assertEquals(1, SearchAlgorithms.linearSearch(array, 20),
                "Linear search should return the first matching index");
    }

    @Test
    public void testLinearSearchInt_boundariesAndNegativeValues() {
        int[] array = {-50, -10, 0, 10, 50};

        assertAll(
                () -> assertEquals(0, SearchAlgorithms.linearSearch(array, -50)),
                () -> assertEquals(4, SearchAlgorithms.linearSearch(array, 50)),
                () -> assertEquals(-1, SearchAlgorithms.linearSearch(array, 51))
        );
    }

    @Test
    public void testLinearSearchInt_singleElementArray() {
        assertAll(
                () -> assertEquals(0, SearchAlgorithms.linearSearch(new int[]{42}, 42)),
                () -> assertEquals(-1, SearchAlgorithms.linearSearch(new int[]{42}, 7))
        );
    }

    @Test
    public void testLinearSearchString_firstDuplicateAndCaseSensitivity() {
        String[] array = {"apple", "banana", "banana", "cherry"};

        assertAll(
                () -> assertEquals(1, SearchAlgorithms.linearSearch(array, "banana"),
                        "Linear search should return the first matching index"),
                () -> assertEquals(-1, SearchAlgorithms.linearSearch(array, "Banana"),
                        "String searches should be case-sensitive")
        );
    }

    @Test
    public void testLinearSearchString_boundariesAndSingleElement() {
        String[] array = {"aardvark", "cat", "zebra"};

        assertAll(
                () -> assertEquals(0, SearchAlgorithms.linearSearch(array, "aardvark")),
                () -> assertEquals(2, SearchAlgorithms.linearSearch(array, "zebra")),
                () -> assertEquals(-1, SearchAlgorithms.linearSearch(array, "yak")),
                () -> assertEquals(0, SearchAlgorithms.linearSearch(new String[]{"only"}, "only"))
        );
    }

    @Test
    public void testBinarySearchInt_boundariesAndOutOfRangeValues() {
        int[] array = {-30, -10, 0, 10, 30};

        assertAll(
                () -> assertEquals(0, SearchAlgorithms.binarySearch(array, -30)),
                () -> assertEquals(4, SearchAlgorithms.binarySearch(array, 30)),
                () -> assertEquals(-1, SearchAlgorithms.binarySearch(array, -31)),
                () -> assertEquals(-1, SearchAlgorithms.binarySearch(array, 31))
        );
    }

    @Test
    public void testBinarySearchInt_singleElementAndEvenLengthArray() {
        assertAll(
                () -> assertEquals(0, SearchAlgorithms.binarySearch(new int[]{7}, 7)),
                () -> assertEquals(-1, SearchAlgorithms.binarySearch(new int[]{7}, 6)),
                () -> assertEquals(3, SearchAlgorithms.binarySearch(new int[]{1, 3, 5, 7, 9, 11}, 7))
        );
    }

    @Test
    public void testBinarySearchInt_duplicateValueReturnsMatchingIndex() {
        int[] array = {1, 2, 2, 2, 3};
        int index = SearchAlgorithms.binarySearch(array, 2);

        assertTrue(index >= 1 && index <= 3,
                "Binary search should return an index containing the target");
        assertEquals(2, array[index]);
    }

    @Test
    public void testBinarySearchInt_descendingArrayIsUnsorted() {
        int[] array = {50, 40, 30, 20, 10};

        assertThrows(ArrayNotSortedException.class,
                () -> SearchAlgorithms.binarySearch(array, 30));
    }

    @Test
    public void testBinarySearchString_boundariesAndOutOfRangeValues() {
        String[] array = {"apple", "banana", "cherry", "date", "elderberry"};

        assertAll(
                () -> assertEquals(0, SearchAlgorithms.binarySearch(array, "apple")),
                () -> assertEquals(4, SearchAlgorithms.binarySearch(array, "elderberry")),
                () -> assertEquals(-1, SearchAlgorithms.binarySearch(array, "aardvark")),
                () -> assertEquals(-1, SearchAlgorithms.binarySearch(array, "fig"))
        );
    }

    @Test
    public void testBinarySearchString_singleElementAndCaseSensitivity() {
        assertAll(
                () -> assertEquals(0, SearchAlgorithms.binarySearch(new String[]{"apple"}, "apple")),
                () -> assertEquals(-1, SearchAlgorithms.binarySearch(new String[]{"apple"}, "Apple")),
                () -> assertEquals(-1, SearchAlgorithms.binarySearch(new String[]{"apple"}, "banana"))
        );
    }

    @Test
    public void testBinarySearchString_duplicateValueReturnsMatchingIndex() {
        String[] array = {"ant", "bee", "bee", "bee", "cat"};
        int index = SearchAlgorithms.binarySearch(array, "bee");

        assertTrue(index >= 1 && index <= 3,
                "Binary search should return an index containing the target");
        assertEquals("bee", array[index]);
    }
}
