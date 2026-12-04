package junit;
import org.junit.Test;
import static org.junit.Assert.*;

public class VowelsConsonantsTest {
    public int[] count(String s) {
        int vowels = 0, consonants = 0;
        for (char ch : s.toLowerCase().toCharArray()) {
            if (ch >= 'a' && ch <= 'z') {
                if ("aeiou".indexOf(ch) >= 0) vowels++;
                else consonants++;
            }
        }
        return new int[]{vowels, consonants};
    }
    @Test public void testHello() { assertArrayEquals(new int[]{2, 3}, count("Hello")); }
    @Test public void testAllVowels() { assertArrayEquals(new int[]{5, 0}, count("aeiou")); }
    @Test public void testEmpty() { assertArrayEquals(new int[]{0, 0}, count("")); }
}
