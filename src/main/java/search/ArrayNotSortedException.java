package search;
/*
 * Exception that will be used in our implementation of binary search
 * @author Arjun Chandrasekhar
 */
@SuppressWarnings("serial")
public class ArrayNotSortedException extends RuntimeException 
{
    /*
	 * Indicates attempt to call binary search on an array that is not sorted
	 */
	public ArrayNotSortedException(String message) {
		super(message);
	}
}