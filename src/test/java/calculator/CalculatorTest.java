package calculator;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Калькулятор — базовые тесты")
class CalculatorTest {

    private Calculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new Calculator();
    }

    @Test
    @DisplayName("2 + 3 = 5")
    void testAddition() {
        assertEquals(5.0, calculator.add(2.0, 3.0));
    }

    @Test
    @DisplayName("10 - 4 = 6")
    void testSubtraction() {
        assertEquals(6.0, calculator.subtract(10.0, 4.0));
    }

    @Test
    @DisplayName("3 * 7 = 21")
    void testMultiplication() {
        assertEquals(21.0, calculator.multiply(3.0, 7.0));
    }

    @Test
    @DisplayName("20 / 5 = 4")
    void testDivision() {
        assertEquals(4.0, calculator.divide(20.0, 5.0));
    }
}
