package fixture;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class GradeCalculatorTest {
    @Test
    void honorsGrade() {
        assertEquals("A (honors)", new GradeCalculator().gradeStudent(95, false, true, 0.95));
    }

    @Test
    void probationGrade() {
        assertEquals("F (probation)", new GradeCalculator().gradeStudent(50, false, true, 0.3));
    }
}
