package junit;
import org.junit.Test;
import static org.junit.Assert.*;

public class LargestArrayElementTest {
    public int largest(int[] a) {
        if (a == null || a.length == 0) throw new IllegalArgumentException("Array must not be empty");
        int max = a[0];
        for (int n : a) if (n > max) max = n;
        return max;
    }
    @Test public void testPositive() { assertEquals(9, largest(new int[]{2, 9, 4, 1})); }
    @Test public void testNegative() { assertEquals(-2, largest(new int[]{-8, -2, -5})); }
    @Test public void testSingleElement() { assertEquals(7, largest(new int[]{7})); }
}
