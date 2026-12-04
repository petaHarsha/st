package junit;
import org.junit.Test;
import static org.junit.Assert.*;

public class LeapYearTest {
    public boolean isLeapYear(int year) {
        return year % 400 == 0 || (year % 4 == 0 && year % 100 != 0);
    }
    @Test public void testLeapYear() { assertTrue(isLeapYear(2024)); }
    @Test public void testNonLeapYear() { assertFalse(isLeapYear(2023)); }
    @Test public void testCenturyLeapYear() { assertTrue(isLeapYear(2000)); }
    @Test public void testCenturyNonLeapYear() { assertFalse(isLeapYear(1900)); }
}
