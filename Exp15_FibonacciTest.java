package junit;
import org.junit.Test;
import static org.junit.Assert.*;

public class FibonacciSeriesTest {
    public int fibonacci(int n) {
        if (n < 0) throw new IllegalArgumentException("n must be non-negative");
        int a = 0, b = 1;
        if (n == 0) return a;
        for (int i = 2; i <= n; i++) { int c = a + b; a = b; b = c; }
        return b;
    }
    @Test public void testFibonacci5() { assertEquals(5, fibonacci(5)); }
    @Test public void testFibonacci7() { assertEquals(13, fibonacci(7)); }
    @Test public void testFibonacci0() { assertEquals(0, fibonacci(0)); }
}
