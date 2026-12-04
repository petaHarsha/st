package junit;
import org.junit.Test;
import static org.junit.Assert.*;
import java.util.Arrays;

public class AnagramTest {
    public boolean isAnagram(String s1, String s2) {
        if (s1 == null || s2 == null) return false;
        char[] a = s1.replaceAll("\\s", "").toLowerCase().toCharArray();
        char[] b = s2.replaceAll("\\s", "").toLowerCase().toCharArray();
        Arrays.sort(a); Arrays.sort(b);
        return Arrays.equals(a, b);
    }
    @Test public void testAnagram() { assertTrue(isAnagram("listen", "silent")); }
    @Test public void testNotAnagram() { assertFalse(isAnagram("hello", "world")); }
    @Test public void testIgnoreSpacesAndCase() { assertTrue(isAnagram("Dormitory", "Dirty room")); }
}
