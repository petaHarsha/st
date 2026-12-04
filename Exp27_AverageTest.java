package junit;
import org.junit.Test;
import static org.junit.Assert.*;

public class AverageTest {
    public double average(int[] numbers) {
        if (numbers == null || numbers.length == 0) throw new IllegalArgumentException("At least one number required");
        double sum = 0;
        for (int n : numbers) sum += n;
        return sum / numbers.length;
    }
    @Test public void testAverage() { assertEquals(3.0, average(new int[]{1, 2, 3, 6}), 0.001); }
    @Test public void testNegativeNumbers() { assertEquals(-3.0, average(new int[]{-2, -4}), 0.001); }
    @Test public void testSingleNumber() { assertEquals(5.0, average(new int[]{5}), 0.001); }
}
