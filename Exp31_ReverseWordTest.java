package junit;
import org.junit.Test;
import static org.junit.Assert.*;

public class ReverseWordTest {
    public String reverseWord(String word) {
        String rev = "";
        for (int i = word.length() - 1; i >= 0; i--) rev += word.charAt(i);
        return rev;
    }
    @Test public void testNormal() { assertEquals("olleH", reverseWord("Hello")); }
    @Test public void testSingleChar() { assertEquals("A", reverseWord("A")); }
    @Test public void testSpaces() { assertEquals("dlroW olleH", reverseWord("Hello World")); }
}
