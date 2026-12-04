package junit;
import org.junit.Test;
import static org.junit.Assert.*;

public class FibonacciTest {
    public int fibonacci(int n) {
        if (n < 0) throw new IllegalArgumentException("n must be non-negative");
        if (n == 0) return 0;
        if (n == 1) return 1;
        int a = 0, b = 1;
        for (int i = 2; i <= n; i++) {
            int c = a + b; a = b; b = c;
        }
        return b;
    }
    @Test public void testZero() { assertEquals(0, fibonacci(0)); }
    @Test public void testOne() { assertEquals(1, fibonacci(1)); }
    @Test public void testPositive() { assertEquals(55, fibonacci(10)); }
}
