package junit;
import org.junit.Test;
import static org.junit.Assert.*;

public class GCDTest {
    public int gcd(int a, int b) {
        a = Math.abs(a); b = Math.abs(b);
        while (b != 0) { int t = b; b = a % b; a = t; }
        return a;
    }
    @Test public void testNormal() { assertEquals(6, gcd(54, 24)); }
    @Test public void testCoprime() { assertEquals(1, gcd(17, 5)); }
    @Test public void testWithZero() { assertEquals(8, gcd(8, 0)); }
}
