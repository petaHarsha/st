package junit;
import org.junit.Test;
import static org.junit.Assert.*;

public class ArmstrongNumberTest {
    public boolean isArmstrong(int n) {
        if (n < 0) return false;
        int original = n, digits = String.valueOf(n).length(), sum = 0, temp = n;
        do {
            int digit = temp % 10;
            sum += (int)Math.pow(digit, digits);
            temp /= 10;
        } while (temp > 0);
        return sum == original;
    }
    @Test public void testArmstrong() { assertTrue(isArmstrong(153)); }
    @Test public void testNotArmstrong() { assertFalse(isArmstrong(123)); }
    @Test public void testSingleDigit() { assertTrue(isArmstrong(7)); }
}
