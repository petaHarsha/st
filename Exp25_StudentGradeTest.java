package junit;
import org.junit.Test;
import static org.junit.Assert.*;

public class StudentGradeTest {
    public String calculateGrade(int marks) {
        if (marks < 0 || marks > 100) throw new IllegalArgumentException("Marks must be 0 to 100");
        if (marks >= 90) return "A";
        if (marks >= 80) return "B";
        if (marks >= 70) return "C";
        if (marks >= 60) return "D";
        if (marks >= 50) return "E";
        return "F";
    }
    @Test public void testGradeA() { assertEquals("A", calculateGrade(95)); }
    @Test public void testGradeC() { assertEquals("C", calculateGrade(75)); }
    @Test public void testFail() { assertEquals("F", calculateGrade(35)); }
}
