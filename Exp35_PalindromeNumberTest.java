package junit;
import org.junit.Test;
import static org.junit.Assert.*;

public class PalindromeNumberTest {
    public boolean isPalindrome(int n) {
        if (n < 0) return false;
        int original = n, rev = 0, temp = n;
        while (temp != 0) {
            int digit = temp % 10;
            rev = rev * 10 + digit;
            temp /= 10;
        }
        return rev == original;
    }
    @Test public void testPalindromeTrue() { assertTrue(isPalindrome(121)); }
    @Test public void testPalindromeFalse() { assertFalse(isPalindrome(123)); }
    @Test public void testSingleDigit() { assertTrue(isPalindrome(7)); }
}
