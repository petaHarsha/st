package junit;
import org.junit.Test;
import static org.junit.Assert.*;

public class StringIgnoreCaseTest {
    public boolean compareStrings(String s1, String s2) {
        return s1 != null && s2 != null && s1.equalsIgnoreCase(s2);
    }
    @Test public void testEqual() { assertTrue(compareStrings("Java", "JAVA")); }
    @Test public void testNotEqual() { assertFalse(compareStrings("Java", "Python")); }
    @Test public void testNull() { assertFalse(compareStrings(null, "Java")); }
}
