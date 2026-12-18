package mn.edu.must.sqat;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class CalculatorTest {

    private final Calculator calc = new Calculator();

    @Test
    @DisplayName("add: эерэг тоонууд")
    void addPositive() {
        assertEquals(5, calc.add(2, 3));
    }

    @Test
    @DisplayName("add: сөрөг тоо")
    void addNegative() {
        assertEquals(-1, calc.add(2, -3));
    }

    @Test
    @DisplayName("subtract: энгийн тохиолдол")
    void subtractBasic() {
        assertEquals(4, calc.subtract(7, 3));
    }

    @Test
    @DisplayName("subtract: үр дүн сөрөг")
    void subtractNegativeResult() {
        assertEquals(-4, calc.subtract(3, 7));
    }

    @Test
    @DisplayName("multiply: эерэг тоонууд")
    void multiplyPositive() {
        assertEquals(12, calc.multiply(3, 4));
    }

    @Test
    @DisplayName("multiply: тэгээр үржүүлэх")
    void multiplyByZero() {
        assertEquals(0, calc.multiply(5, 0));
    }

    @Test
    @DisplayName("multiply: сөрөг тоо")
    void multiplyNegative() {
        assertEquals(-12, calc.multiply(-3, 4));
    }

    @Test
    @DisplayName("multiply: хоёр сөрөг тооны үржвэр эерэг")
    void multiplyTwoNegatives() {
        assertEquals(12, calc.multiply(-3, -4));
    }

    @Test
    @DisplayName("divide: энгийн хуваалт")
    void divideBasic() {
        assertEquals(5, calc.divide(10, 2));
    }

    @Test
    @DisplayName("divide: хуваагдагч тэг")
    void divideZeroDividend() {
        assertEquals(0, calc.divide(0, 5));
    }

    @Test
    @DisplayName("divide: таслагдах хуваалт")
    void divideTruncated() {
        assertEquals(-3, calc.divide(-7, 2));
    }

    @Test
    @DisplayName("divide: тэгээр хуваах")
    void divideByZeroThrows() {
        assertThrows(IllegalArgumentException.class,
                () -> calc.divide(10, 0));
    }

    @Test
    @DisplayName("divide: нэгээр хуваах")
    void divideByOne() {
        assertEquals(10, calc.divide(10, 1));
    }

    @Test
    @DisplayName("divide: хасах нэгээр хуваах")
    void divideByNegativeOne() {
        assertEquals(-10, calc.divide(10, -1));
    }

    @Test
    @DisplayName("percentOf: энгийн хувь тооцоолох")
    void percentOfBasic() {
        assertEquals(50.0, calc.percentOf(25, 50), 0.001);
    }

    @Test
    @DisplayName("percentOf: хуваагч тэг")
    void percentOfZeroDenominator() {
        assertEquals(0.0, calc.percentOf(10, 0), 0.001);
    }

    @Test
    @DisplayName("percentOf: бутархай хувь")
    void percentOfFraction() {
        assertEquals(12.5, calc.percentOf(1, 8), 0.001);
    }
}
