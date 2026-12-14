
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class simplecalculatortest {

    @Test
    void testAverageMarks() {

        simplecalculator calculator = new simplecalculator();

        double result = calculator.calculateAverage(80, 90, 70);

        assertEquals(80.0, result, 0.001);
    }

    @Test
    void testAverageWithZeroMarks() {

        simplecalculator calculator = new simplecalculator();

        double result = calculator.calculateAverage(0, 0, 0);

        assertEquals(0.0, result, 0.001);
    }

    @Test
    void testAverageWithFullMarks() {

        simplecalculator calculator = new simplecalculator();

        double result = calculator.calculateAverage(100, 100, 100);

        assertEquals(100.0, result, 0.001);
    }

    @Test
    void testInvalidMarks() {

        simplecalculator calculator = new simplecalculator();

        assertThrows(
            IllegalArgumentException.class,
            () -> calculator.calculateAverage(120, 80, 70)
        );
    }
}
