import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class CalculatorTest {

    @Test
    void additionWorks() {
        Calculator calculator = new Calculator();

        int result = calculator.add(2, 3);

        assertEquals(5, result);
    }

    @Test
    void subtractionWorks() {
        Calculator calculator = new Calculator();

        int result = calculator.subtract(10, 4);

        assertEquals(6, result);
    }
    @Test
    void multiplicationWorks() {
    Calculator calculator = new Calculator();

    int result = calculator.multiply(3, 4);

    assertEquals(12, result);
}
}