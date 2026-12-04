package junit;
import org.junit.Test;
import static org.junit.Assert.*;

public class SumOfDigitsTest {
    public int sumOfDigits(int n) {
        n = Math.abs(n); int sum = 0;
        while (n > 0) { sum += n % 10; n /= 10; }
        return sum;
    }
    @Test public void testNormal() { assertEquals(6, sumOfDigits(123)); }
    @Test public void testZero() { assertEquals(0, sumOfDigits(0)); }
    @Test public void testNegative() { assertEquals(6, sumOfDigits(-123)); }
}
