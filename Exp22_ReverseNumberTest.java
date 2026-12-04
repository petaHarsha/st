package junit;
import org.junit.Test;
import static org.junit.Assert.*;

public class ReverseNumberTest {
    public int reverse(int n) {
        int sign = n < 0 ? -1 : 1;
        long value = Math.abs((long)n), rev = 0;
        while (value > 0) { rev = rev * 10 + value % 10; value /= 10; }
        if (rev > Integer.MAX_VALUE) throw new ArithmeticException("Integer overflow");
        return (int)(sign * rev);
    }
    @Test public void testNormal() { assertEquals(321, reverse(123)); }
    @Test public void testTrailingZero() { assertEquals(21, reverse(120)); }
    @Test public void testNegative() { assertEquals(-54, reverse(-45)); }
}
