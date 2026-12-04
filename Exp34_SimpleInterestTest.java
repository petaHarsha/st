package junit;
import org.junit.Test;
import static org.junit.Assert.*;

public class SimpleInterestTest {
    public double calculateSimpleInterest(double principal, int time, boolean isSeniorCitizen) {
        double rate = isSeniorCitizen ? 12.0 : 10.0;
        return principal * rate * time / 100.0;
    }
    @Test public void testSeniorCitizen() { assertEquals(1200.0, calculateSimpleInterest(10000, 1, true), 0.01); }
    @Test public void testNormalCustomer() { assertEquals(1000.0, calculateSimpleInterest(10000, 1, false), 0.01); }
    @Test public void testSeniorTwoYears() { assertEquals(2400.0, calculateSimpleInterest(10000, 2, true), 0.01); }
}
