package junit;
import org.junit.Test;
import static org.junit.Assert.*;

public class CelsiusToFahrenheitTest {
    public double toFahrenheit(double c) { return (c * 9.0 / 5.0) + 32; }
    @Test public void testWaterFreezing() { assertEquals(32.0, toFahrenheit(0), 0.001); }
    @Test public void testWaterBoiling() { assertEquals(212.0, toFahrenheit(100), 0.001); }
    @Test public void testNegative() { assertEquals(-40.0, toFahrenheit(-40), 0.001); }
}
