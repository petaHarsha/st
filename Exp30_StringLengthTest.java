package junit;
import org.junit.Test;
import static org.junit.Assert.*;

public class StringLengthTest {
    public int findLength(String s) {
        if (s == null) throw new IllegalArgumentException("String must not be null");
        int count = 0;
        for (char ch : s.toCharArray()) count++;
        return count;
    }
    @Test public void testNormal() { assertEquals(5, findLength("Hello")); }
    @Test public void testEmpty() { assertEquals(0, findLength("")); }
    @Test public void testSpaces() { assertEquals(3, findLength("A B")); }
}
